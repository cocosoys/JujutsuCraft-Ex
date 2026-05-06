package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;

public class WeaponRightClickedWithChargeProcedure {
  public static void execute(Entity entity, ItemStack itemstack) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: dconst_0
    //   11: dstore #6
    //   13: aload_1
    //   14: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   17: ldc 'COOLDOWN_TICKS'
    //   19: dconst_0
    //   20: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   23: aload_0
    //   24: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   27: ldc 'skill'
    //   29: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   32: dconst_0
    //   33: dcmpl
    //   34: ifne -> 274
    //   37: aload_1
    //   38: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   41: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_BIG : Lnet/minecraftforge/registries/RegistryObject;
    //   44: invokevirtual get : ()Ljava/lang/Object;
    //   47: if_acmpne -> 59
    //   50: ldc2_w 2712.0
    //   53: dstore #4
    //   55: ldc2_w 200.0
    //   58: dstore_2
    //   59: aload_1
    //   60: new net/minecraft/resources/ResourceLocation
    //   63: dup
    //   64: ldc 'forge:rifle'
    //   66: invokespecial <init> : (Ljava/lang/String;)V
    //   69: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   72: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   75: ifne -> 97
    //   78: aload_1
    //   79: new net/minecraft/resources/ResourceLocation
    //   82: dup
    //   83: ldc 'forge:bow'
    //   85: invokespecial <init> : (Ljava/lang/String;)V
    //   88: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   91: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   94: ifeq -> 128
    //   97: aload_0
    //   98: invokevirtual m_6144_ : ()Z
    //   101: ifeq -> 116
    //   104: ldc2_w 3201.0
    //   107: dstore #4
    //   109: ldc2_w 20.0
    //   112: dstore_2
    //   113: goto -> 125
    //   116: ldc2_w 3200.0
    //   119: dstore #4
    //   121: ldc2_w 5.0
    //   124: dstore_2
    //   125: dconst_1
    //   126: dstore #6
    //   128: dload #4
    //   130: dconst_0
    //   131: dcmpl
    //   132: ifle -> 274
    //   135: aload_0
    //   136: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   139: aload_0
    //   140: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   143: ldc 'skill'
    //   145: dload #4
    //   147: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   150: aload_0
    //   151: instanceof net/minecraft/world/entity/LivingEntity
    //   154: ifeq -> 201
    //   157: aload_0
    //   158: checkcast net/minecraft/world/entity/LivingEntity
    //   161: astore #8
    //   163: aload #8
    //   165: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   168: invokevirtual m_5776_ : ()Z
    //   171: ifne -> 201
    //   174: aload #8
    //   176: new net/minecraft/world/effect/MobEffectInstance
    //   179: dup
    //   180: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   183: invokevirtual get : ()Ljava/lang/Object;
    //   186: checkcast net/minecraft/world/effect/MobEffect
    //   189: ldc 2147483647
    //   191: iconst_0
    //   192: iconst_0
    //   193: iconst_0
    //   194: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   197: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   200: pop
    //   201: aload_0
    //   202: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   205: ldc 'COOLDOWN_TICKS'
    //   207: ldc2_w 2.0
    //   210: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   213: aload_0
    //   214: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   217: ldc 'PRESS_Z'
    //   219: iconst_1
    //   220: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   223: aload_0
    //   224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   227: ldc 'cnt10'
    //   229: dload #6
    //   231: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   234: aload_1
    //   235: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   238: ldc 'COOLDOWN_TICKS'
    //   240: aload_0
    //   241: instanceof net/minecraft/world/entity/player/Player
    //   244: ifeq -> 270
    //   247: aload_0
    //   248: checkcast net/minecraft/world/entity/player/Player
    //   251: astore #8
    //   253: aload #8
    //   255: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   258: getfield f_35937_ : Z
    //   261: ifeq -> 270
    //   264: ldc2_w 20.0
    //   267: goto -> 271
    //   270: dload_2
    //   271: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   274: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 4
    //   #18	-> 5
    //   #19	-> 7
    //   #20	-> 10
    //   #21	-> 13
    //   #22	-> 23
    //   #23	-> 37
    //   #24	-> 50
    //   #25	-> 55
    //   #27	-> 59
    //   #28	-> 97
    //   #29	-> 104
    //   #30	-> 109
    //   #32	-> 116
    //   #33	-> 121
    //   #35	-> 125
    //   #37	-> 128
    //   #38	-> 135
    //   #39	-> 139
    //   #40	-> 150
    //   #41	-> 174
    //   #42	-> 201
    //   #43	-> 213
    //   #44	-> 223
    //   #45	-> 234
    //   #48	-> 274
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   163	38	8	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   253	17	8	_plr	Lnet/minecraft/world/entity/player/Player;
    //   0	275	0	entity	Lnet/minecraft/world/entity/Entity;
    //   0	275	1	itemstack	Lnet/minecraft/world/item/ItemStack;
    //   7	268	2	ticks	D
    //   10	265	4	skill	D
    //   13	262	6	cnt10	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WeaponRightClickedWithChargeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */