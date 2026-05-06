package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class DamageFixProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_1
    //   7: aload_0
    //   8: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   11: dconst_0
    //   12: dstore_1
    //   13: aload_0
    //   14: instanceof net/minecraft/world/entity/LivingEntity
    //   17: ifeq -> 87
    //   20: aload_0
    //   21: checkcast net/minecraft/world/entity/LivingEntity
    //   24: astore_3
    //   25: aload_3
    //   26: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   29: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   32: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   35: ifeq -> 87
    //   38: dload_1
    //   39: aload_0
    //   40: instanceof net/minecraft/world/entity/LivingEntity
    //   43: ifeq -> 80
    //   46: aload_0
    //   47: checkcast net/minecraft/world/entity/LivingEntity
    //   50: astore #4
    //   52: aload #4
    //   54: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   57: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   60: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   63: ifeq -> 80
    //   66: aload #4
    //   68: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   71: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   74: invokevirtual m_22115_ : ()D
    //   77: goto -> 81
    //   80: dconst_0
    //   81: ldc2_w 0.333
    //   84: dmul
    //   85: dadd
    //   86: dstore_1
    //   87: aload_0
    //   88: instanceof net/minecraft/world/entity/LivingEntity
    //   91: ifeq -> 154
    //   94: aload_0
    //   95: checkcast net/minecraft/world/entity/LivingEntity
    //   98: astore_3
    //   99: aload_3
    //   100: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   103: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   106: ifeq -> 154
    //   109: dload_1
    //   110: dconst_1
    //   111: dadd
    //   112: aload_0
    //   113: instanceof net/minecraft/world/entity/LivingEntity
    //   116: ifeq -> 150
    //   119: aload_0
    //   120: checkcast net/minecraft/world/entity/LivingEntity
    //   123: astore #4
    //   125: aload #4
    //   127: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   130: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   133: ifeq -> 150
    //   136: aload #4
    //   138: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   141: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   144: invokevirtual m_19564_ : ()I
    //   147: goto -> 151
    //   150: iconst_0
    //   151: i2d
    //   152: dadd
    //   153: dstore_1
    //   154: aload_0
    //   155: instanceof net/minecraft/world/entity/LivingEntity
    //   158: ifeq -> 221
    //   161: aload_0
    //   162: checkcast net/minecraft/world/entity/LivingEntity
    //   165: astore_3
    //   166: aload_3
    //   167: getstatic net/minecraft/world/effect/MobEffects.f_19613_ : Lnet/minecraft/world/effect/MobEffect;
    //   170: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   173: ifeq -> 221
    //   176: dload_1
    //   177: iconst_1
    //   178: aload_0
    //   179: instanceof net/minecraft/world/entity/LivingEntity
    //   182: ifeq -> 216
    //   185: aload_0
    //   186: checkcast net/minecraft/world/entity/LivingEntity
    //   189: astore #4
    //   191: aload #4
    //   193: getstatic net/minecraft/world/effect/MobEffects.f_19613_ : Lnet/minecraft/world/effect/MobEffect;
    //   196: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   199: ifeq -> 216
    //   202: aload #4
    //   204: getstatic net/minecraft/world/effect/MobEffects.f_19613_ : Lnet/minecraft/world/effect/MobEffect;
    //   207: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   210: invokevirtual m_19564_ : ()I
    //   213: goto -> 217
    //   216: iconst_0
    //   217: iadd
    //   218: i2d
    //   219: dsub
    //   220: dstore_1
    //   221: aload_0
    //   222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   225: ldc 'Damage'
    //   227: aload_0
    //   228: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   231: ldc 'Damage'
    //   233: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   236: dconst_1
    //   237: dload_1
    //   238: ldc2_w 0.333
    //   241: dmul
    //   242: dadd
    //   243: dmul
    //   244: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   247: aload_0
    //   248: instanceof net/minecraft/world/entity/LivingEntity
    //   251: ifeq -> 354
    //   254: aload_0
    //   255: checkcast net/minecraft/world/entity/LivingEntity
    //   258: astore_3
    //   259: aload_3
    //   260: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   263: invokevirtual get : ()Ljava/lang/Object;
    //   266: checkcast net/minecraft/world/effect/MobEffect
    //   269: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   272: ifeq -> 354
    //   275: aload_0
    //   276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   279: ldc 'Damage'
    //   281: aload_0
    //   282: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   285: ldc 'Damage'
    //   287: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   290: ldc2_w 1.2
    //   293: ldc2_w 0.1
    //   296: aload_0
    //   297: instanceof net/minecraft/world/entity/LivingEntity
    //   300: ifeq -> 346
    //   303: aload_0
    //   304: checkcast net/minecraft/world/entity/LivingEntity
    //   307: astore #4
    //   309: aload #4
    //   311: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   314: invokevirtual get : ()Ljava/lang/Object;
    //   317: checkcast net/minecraft/world/effect/MobEffect
    //   320: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   323: ifeq -> 346
    //   326: aload #4
    //   328: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   331: invokevirtual get : ()Ljava/lang/Object;
    //   334: checkcast net/minecraft/world/effect/MobEffect
    //   337: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   340: invokevirtual m_19564_ : ()I
    //   343: goto -> 347
    //   346: iconst_0
    //   347: i2d
    //   348: dmul
    //   349: dadd
    //   350: dmul
    //   351: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   354: aload_0
    //   355: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   358: ldc 'attack'
    //   360: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   363: ifeq -> 438
    //   366: aload_0
    //   367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   370: ldc 'knockback'
    //   372: aload_0
    //   373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   376: ldc 'knockback'
    //   378: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   381: ldc2_w 0.2
    //   384: dload_1
    //   385: ldc2_w 0.075
    //   388: dmul
    //   389: dadd
    //   390: dconst_1
    //   391: invokestatic min : (DD)D
    //   394: dmul
    //   395: ldc2_w 0.15
    //   398: invokestatic max : (DD)D
    //   401: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   404: aload_0
    //   405: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   408: aload_0
    //   409: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   412: ldc 'Damage'
    //   414: aload_0
    //   415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   418: ldc 'Damage'
    //   420: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   423: dconst_1
    //   424: aload_0
    //   425: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   428: ldc 'PASSIVE_POWERFIX'
    //   430: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   433: dadd
    //   434: dmul
    //   435: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   438: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 4
    //   #14	-> 5
    //   #15	-> 7
    //   #16	-> 11
    //   #17	-> 13
    //   #18	-> 38
    //   #20	-> 87
    //   #21	-> 109
    //   #23	-> 154
    //   #24	-> 176
    //   #26	-> 221
    //   #27	-> 247
    //   #28	-> 275
    //   #29	-> 281
    //   #28	-> 282
    //   #29	-> 296
    //   #28	-> 351
    //   #31	-> 354
    //   #32	-> 366
    //   #33	-> 404
    //   #34	-> 408
    //   #36	-> 438
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   52	28	4	_livingEntity1	Lnet/minecraft/world/entity/LivingEntity;
    //   25	62	3	_livingEntity0	Lnet/minecraft/world/entity/LivingEntity;
    //   125	25	4	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   99	55	3	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   191	25	4	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   166	55	3	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   309	37	4	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   259	95	3	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   0	439	0	entity	Lnet/minecraft/world/entity/Entity;
    //   7	432	1	strength_level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DamageFixProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */