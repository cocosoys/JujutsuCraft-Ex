package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class ChimeraShadowGardenSetProcedure {
  public static void execute(Entity entity, Entity entityiterator) {
    // Byte code:
    //   0: aload_0
    //   1: ifnull -> 8
    //   4: aload_1
    //   5: ifnonnull -> 9
    //   8: return
    //   9: aload_1
    //   10: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   13: ldc 'OWNER_UUID'
    //   15: aload_0
    //   16: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   19: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   22: aload_1
    //   23: instanceof net/minecraft/world/entity/LivingEntity
    //   26: ifeq -> 186
    //   29: aload_1
    //   30: checkcast net/minecraft/world/entity/LivingEntity
    //   33: astore_2
    //   34: aload_2
    //   35: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   38: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   41: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   44: ifeq -> 186
    //   47: aload_2
    //   48: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   51: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   54: aload_1
    //   55: instanceof net/minecraft/world/entity/LivingEntity
    //   58: ifeq -> 92
    //   61: aload_1
    //   62: checkcast net/minecraft/world/entity/LivingEntity
    //   65: astore_3
    //   66: aload_3
    //   67: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   70: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   73: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   76: ifeq -> 92
    //   79: aload_3
    //   80: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   83: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   86: invokevirtual m_22115_ : ()D
    //   89: goto -> 93
    //   92: dconst_0
    //   93: aload_0
    //   94: instanceof net/minecraft/world/entity/LivingEntity
    //   97: ifeq -> 134
    //   100: aload_0
    //   101: checkcast net/minecraft/world/entity/LivingEntity
    //   104: astore #4
    //   106: aload #4
    //   108: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   111: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   114: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   117: ifeq -> 134
    //   120: aload #4
    //   122: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   125: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   128: invokevirtual m_22115_ : ()D
    //   131: goto -> 135
    //   134: dconst_0
    //   135: aload_0
    //   136: instanceof net/minecraft/world/entity/LivingEntity
    //   139: ifeq -> 173
    //   142: aload_0
    //   143: checkcast net/minecraft/world/entity/LivingEntity
    //   146: astore #5
    //   148: aload #5
    //   150: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   153: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   156: ifeq -> 173
    //   159: aload #5
    //   161: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   164: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   167: invokevirtual m_19564_ : ()I
    //   170: goto -> 174
    //   173: iconst_0
    //   174: iconst_3
    //   175: imul
    //   176: i2d
    //   177: dadd
    //   178: ldc2_w 0.5
    //   181: dmul
    //   182: dadd
    //   183: invokevirtual m_22100_ : (D)V
    //   186: aload_1
    //   187: instanceof net/minecraft/world/entity/LivingEntity
    //   190: ifeq -> 267
    //   193: aload_1
    //   194: checkcast net/minecraft/world/entity/LivingEntity
    //   197: astore_2
    //   198: aload_2
    //   199: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   202: invokevirtual m_5776_ : ()Z
    //   205: ifne -> 267
    //   208: aload_2
    //   209: new net/minecraft/world/effect/MobEffectInstance
    //   212: dup
    //   213: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   216: ldc 2147483647
    //   218: aload_0
    //   219: instanceof net/minecraft/world/entity/LivingEntity
    //   222: ifeq -> 253
    //   225: aload_0
    //   226: checkcast net/minecraft/world/entity/LivingEntity
    //   229: astore_3
    //   230: aload_3
    //   231: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   234: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   237: ifeq -> 253
    //   240: aload_3
    //   241: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   244: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   247: invokevirtual m_19564_ : ()I
    //   250: goto -> 254
    //   253: iconst_0
    //   254: iconst_0
    //   255: invokestatic max : (II)I
    //   258: iconst_0
    //   259: iconst_0
    //   260: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   263: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   266: pop
    //   267: aload_1
    //   268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   271: ldc 'friend_num'
    //   273: aload_0
    //   274: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   277: ldc 'friend_num'
    //   279: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   282: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   285: aload_1
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: ldc 'friend_num2'
    //   291: aload_0
    //   292: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   295: ldc 'friend_num'
    //   297: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   300: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   303: aload_1
    //   304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   307: ldc 'friend_num_worker'
    //   309: aload_0
    //   310: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   313: ldc 'friend_num'
    //   315: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   318: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   321: aload_1
    //   322: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   325: ldc 'Ambush'
    //   327: iconst_1
    //   328: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   331: aload_1
    //   332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   335: ldc 'domain_entity'
    //   337: iconst_1
    //   338: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   341: aload_1
    //   342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   345: ldc 'Player'
    //   347: aload_0
    //   348: instanceof net/minecraft/world/entity/player/Player
    //   351: ifne -> 366
    //   354: aload_0
    //   355: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   358: ldc 'Player'
    //   360: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   363: ifeq -> 370
    //   366: iconst_1
    //   367: goto -> 371
    //   370: iconst_0
    //   371: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   374: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 8
    //   #14	-> 9
    //   #15	-> 22
    //   #16	-> 47
    //   #17	-> 54
    //   #18	-> 93
    //   #19	-> 135
    //   #17	-> 183
    //   #20	-> 186
    //   #21	-> 208
    //   #22	-> 218
    //   #21	-> 263
    //   #23	-> 267
    //   #24	-> 285
    //   #25	-> 303
    //   #26	-> 321
    //   #27	-> 331
    //   #28	-> 341
    //   #29	-> 374
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   66	26	3	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   106	28	4	_livingEntity3	Lnet/minecraft/world/entity/LivingEntity;
    //   148	25	5	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   34	152	2	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
    //   230	23	3	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   198	69	2	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	375	0	entity	Lnet/minecraft/world/entity/Entity;
    //   0	375	1	entityiterator	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ChimeraShadowGardenSetProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */