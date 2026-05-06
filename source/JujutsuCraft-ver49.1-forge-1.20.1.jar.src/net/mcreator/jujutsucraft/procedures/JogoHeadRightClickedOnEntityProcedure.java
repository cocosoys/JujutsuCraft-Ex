package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class JogoHeadRightClickedOnEntityProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnull -> 10
    //   5: aload #8
    //   7: ifnonnull -> 11
    //   10: return
    //   11: aload #8
    //   13: instanceof net/minecraft/world/entity/LivingEntity
    //   16: ifeq -> 34
    //   19: aload #8
    //   21: checkcast net/minecraft/world/entity/LivingEntity
    //   24: astore #9
    //   26: aload #9
    //   28: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   31: goto -> 37
    //   34: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   37: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   40: getstatic net/minecraft/world/item/Items.f_42436_ : Lnet/minecraft/world/item/Item;
    //   43: if_acmpeq -> 81
    //   46: aload #8
    //   48: instanceof net/minecraft/world/entity/LivingEntity
    //   51: ifeq -> 69
    //   54: aload #8
    //   56: checkcast net/minecraft/world/entity/LivingEntity
    //   59: astore #10
    //   61: aload #10
    //   63: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   66: goto -> 72
    //   69: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   72: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   75: getstatic net/minecraft/world/item/Items.f_42437_ : Lnet/minecraft/world/item/Item;
    //   78: if_acmpne -> 211
    //   81: aload #8
    //   83: instanceof net/minecraft/world/entity/LivingEntity
    //   86: ifeq -> 104
    //   89: aload #8
    //   91: checkcast net/minecraft/world/entity/LivingEntity
    //   94: astore #11
    //   96: aload #11
    //   98: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   101: goto -> 107
    //   104: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   107: iconst_1
    //   108: invokevirtual m_41774_ : (I)V
    //   111: aload_0
    //   112: instanceof net/minecraft/server/level/ServerLevel
    //   115: ifeq -> 195
    //   118: aload_0
    //   119: checkcast net/minecraft/server/level/ServerLevel
    //   122: astore #11
    //   124: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.JOGO : Lnet/minecraftforge/registries/RegistryObject;
    //   127: invokevirtual get : ()Ljava/lang/Object;
    //   130: checkcast net/minecraft/world/entity/EntityType
    //   133: aload #11
    //   135: dload_1
    //   136: dload_3
    //   137: dload #5
    //   139: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   142: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   145: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   148: astore #12
    //   150: aload #12
    //   152: ifnull -> 195
    //   155: aload #12
    //   157: aload #7
    //   159: invokevirtual m_146908_ : ()F
    //   162: invokevirtual m_146922_ : (F)V
    //   165: aload #12
    //   167: aload #7
    //   169: invokevirtual m_146908_ : ()F
    //   172: invokevirtual m_5618_ : (F)V
    //   175: aload #12
    //   177: aload #7
    //   179: invokevirtual m_146908_ : ()F
    //   182: invokevirtual m_5616_ : (F)V
    //   185: aload #12
    //   187: aload #7
    //   189: invokevirtual m_146909_ : ()F
    //   192: invokevirtual m_146926_ : (F)V
    //   195: aload #7
    //   197: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   200: invokevirtual m_5776_ : ()Z
    //   203: ifne -> 211
    //   206: aload #7
    //   208: invokevirtual m_146870_ : ()V
    //   211: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 10
    //   #18	-> 11
    //   #19	-> 46
    //   #20	-> 81
    //   #21	-> 111
    //   #22	-> 124
    //   #23	-> 150
    //   #24	-> 155
    //   #25	-> 165
    //   #26	-> 175
    //   #27	-> 185
    //   #30	-> 195
    //   #31	-> 206
    //   #33	-> 211
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   26	8	9	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   61	8	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   96	8	11	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   150	45	12	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   124	71	11	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	212	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	212	1	x	D
    //   0	212	3	y	D
    //   0	212	5	z	D
    //   0	212	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	212	8	sourceentity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\JogoHeadRightClickedOnEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */