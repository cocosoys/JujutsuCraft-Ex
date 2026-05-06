package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class PlayAnimationEntityGuardProcedure {
  public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 8
    //   4: aload_2
    //   5: ifnonnull -> 9
    //   8: return
    //   9: iconst_0
    //   10: istore_3
    //   11: ldc ''
    //   13: astore #4
    //   15: dconst_0
    //   16: dstore #5
    //   18: aload_2
    //   19: instanceof net/minecraft/world/entity/LivingEntity
    //   22: ifeq -> 48
    //   25: aload_2
    //   26: checkcast net/minecraft/world/entity/LivingEntity
    //   29: astore #7
    //   31: aload #7
    //   33: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   36: invokevirtual get : ()Ljava/lang/Object;
    //   39: checkcast net/minecraft/world/effect/MobEffect
    //   42: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   45: ifne -> 518
    //   48: aload_2
    //   49: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   52: ldc 'skill'
    //   54: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   57: dconst_0
    //   58: dcmpl
    //   59: ifne -> 518
    //   62: aload_2
    //   63: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   66: istore_3
    //   67: iload_3
    //   68: ifeq -> 155
    //   71: aload_1
    //   72: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   75: ldc 'skill'
    //   77: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   80: dconst_0
    //   81: dcmpl
    //   82: ifeq -> 155
    //   85: aload_1
    //   86: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   89: ldc 'attack'
    //   91: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   94: ifne -> 155
    //   97: aload_2
    //   98: instanceof net/minecraft/world/entity/LivingEntity
    //   101: ifeq -> 147
    //   104: aload_2
    //   105: checkcast net/minecraft/world/entity/LivingEntity
    //   108: astore #8
    //   110: aload #8
    //   112: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   115: invokevirtual get : ()Ljava/lang/Object;
    //   118: checkcast net/minecraft/world/effect/MobEffect
    //   121: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   124: ifeq -> 147
    //   127: aload #8
    //   129: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   132: invokevirtual get : ()Ljava/lang/Object;
    //   135: checkcast net/minecraft/world/effect/MobEffect
    //   138: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   141: invokevirtual m_19564_ : ()I
    //   144: goto -> 148
    //   147: iconst_0
    //   148: bipush #10
    //   150: if_icmple -> 155
    //   153: iconst_0
    //   154: istore_3
    //   155: aload_2
    //   156: instanceof net/minecraft/world/entity/player/Player
    //   159: ifne -> 169
    //   162: aload_2
    //   163: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   166: ifeq -> 496
    //   169: aload_2
    //   170: instanceof net/minecraft/world/entity/player/Player
    //   173: ifeq -> 198
    //   176: aload_2
    //   177: instanceof net/minecraft/world/entity/LivingEntity
    //   180: ifeq -> 198
    //   183: aload_2
    //   184: checkcast net/minecraft/world/entity/LivingEntity
    //   187: astore #8
    //   189: aload #8
    //   191: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   194: iconst_1
    //   195: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   198: iload_3
    //   199: ifeq -> 384
    //   202: aload_2
    //   203: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   206: ifeq -> 264
    //   209: aload_2
    //   210: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Ljava/lang/String;
    //   213: astore #4
    //   215: aload #4
    //   217: ldc '_right'
    //   219: invokevirtual contains : (Ljava/lang/CharSequence;)Z
    //   222: ifeq -> 233
    //   225: ldc2_w 4.0
    //   228: dstore #5
    //   230: goto -> 276
    //   233: aload #4
    //   235: ldc '_left'
    //   237: invokevirtual contains : (Ljava/lang/CharSequence;)Z
    //   240: ifeq -> 249
    //   243: dconst_1
    //   244: dstore #5
    //   246: goto -> 276
    //   249: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   252: iconst_1
    //   253: bipush #6
    //   255: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   258: i2d
    //   259: dstore #5
    //   261: goto -> 276
    //   264: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   267: iconst_1
    //   268: bipush #6
    //   270: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   273: i2d
    //   274: dstore #5
    //   276: aload_2
    //   277: instanceof net/minecraft/world/entity/LivingEntity
    //   280: ifeq -> 329
    //   283: aload_2
    //   284: checkcast net/minecraft/world/entity/LivingEntity
    //   287: astore #8
    //   289: aload #8
    //   291: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   294: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   297: invokevirtual get : ()Ljava/lang/Object;
    //   300: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   303: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   306: ifeq -> 329
    //   309: aload #8
    //   311: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   314: invokevirtual get : ()Ljava/lang/Object;
    //   317: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   320: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   323: ldc2_w 100.0
    //   326: invokevirtual m_22100_ : (D)V
    //   329: aload_2
    //   330: instanceof net/minecraft/world/entity/LivingEntity
    //   333: ifeq -> 381
    //   336: aload_2
    //   337: checkcast net/minecraft/world/entity/LivingEntity
    //   340: astore #8
    //   342: aload #8
    //   344: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   347: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   350: invokevirtual get : ()Ljava/lang/Object;
    //   353: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   356: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   359: ifeq -> 381
    //   362: aload #8
    //   364: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   367: invokevirtual get : ()Ljava/lang/Object;
    //   370: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   373: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   376: dload #5
    //   378: invokevirtual m_22100_ : (D)V
    //   381: goto -> 488
    //   384: aload_2
    //   385: instanceof net/minecraft/world/entity/LivingEntity
    //   388: ifeq -> 437
    //   391: aload_2
    //   392: checkcast net/minecraft/world/entity/LivingEntity
    //   395: astore #8
    //   397: aload #8
    //   399: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   402: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   405: invokevirtual get : ()Ljava/lang/Object;
    //   408: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   411: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   414: ifeq -> 437
    //   417: aload #8
    //   419: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   422: invokevirtual get : ()Ljava/lang/Object;
    //   425: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   428: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   431: ldc2_w -9.0
    //   434: invokevirtual m_22100_ : (D)V
    //   437: aload_2
    //   438: instanceof net/minecraft/world/entity/LivingEntity
    //   441: ifeq -> 488
    //   444: aload_2
    //   445: checkcast net/minecraft/world/entity/LivingEntity
    //   448: astore #8
    //   450: aload #8
    //   452: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   455: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   458: invokevirtual get : ()Ljava/lang/Object;
    //   461: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   464: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   467: ifeq -> 488
    //   470: aload #8
    //   472: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   475: invokevirtual get : ()Ljava/lang/Object;
    //   478: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   481: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   484: dconst_0
    //   485: invokevirtual m_22100_ : (D)V
    //   488: aload_0
    //   489: aload_2
    //   490: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   493: goto -> 518
    //   496: aload_2
    //   497: instanceof net/minecraft/world/entity/LivingEntity
    //   500: ifeq -> 518
    //   503: aload_2
    //   504: checkcast net/minecraft/world/entity/LivingEntity
    //   507: astore #8
    //   509: aload #8
    //   511: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   514: iconst_1
    //   515: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   518: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 8
    //   #20	-> 9
    //   #21	-> 11
    //   #22	-> 15
    //   #23	-> 18
    //   #24	-> 62
    //   #25	-> 67
    //   #26	-> 71
    //   #27	-> 97
    //   #28	-> 153
    //   #32	-> 155
    //   #33	-> 169
    //   #34	-> 176
    //   #35	-> 189
    //   #37	-> 198
    //   #38	-> 202
    //   #39	-> 209
    //   #40	-> 215
    //   #41	-> 225
    //   #42	-> 233
    //   #43	-> 243
    //   #45	-> 249
    //   #48	-> 264
    //   #50	-> 276
    //   #51	-> 309
    //   #52	-> 329
    //   #53	-> 362
    //   #55	-> 384
    //   #56	-> 417
    //   #57	-> 437
    //   #58	-> 470
    //   #60	-> 488
    //   #62	-> 496
    //   #63	-> 509
    //   #66	-> 518
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   31	17	7	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   110	37	8	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   189	9	8	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   289	40	8	_livingEntity12	Lnet/minecraft/world/entity/LivingEntity;
    //   342	39	8	_livingEntity13	Lnet/minecraft/world/entity/LivingEntity;
    //   397	40	8	_livingEntity14	Lnet/minecraft/world/entity/LivingEntity;
    //   450	38	8	_livingEntity15	Lnet/minecraft/world/entity/LivingEntity;
    //   509	9	8	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	519	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	519	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	519	2	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   11	508	3	sword	Z
    //   15	504	4	STR1	Ljava/lang/String;
    //   18	501	5	NUM1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PlayAnimationEntityGuardProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */