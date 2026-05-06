package net.mcreator.jujutsucraft.procedures;

import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class NyoiStaffRightclickedOnBlockProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Direction direction, Entity entity, ItemStack itemstack) {
    // Byte code:
    //   0: aload #7
    //   2: ifnull -> 10
    //   5: aload #8
    //   7: ifnonnull -> 11
    //   10: return
    //   11: dconst_0
    //   12: dstore #10
    //   14: dconst_0
    //   15: dstore #12
    //   17: dconst_0
    //   18: dstore #14
    //   20: dconst_0
    //   21: dstore #16
    //   23: aload #8
    //   25: instanceof net/minecraft/world/entity/player/Player
    //   28: ifeq -> 54
    //   31: aload #8
    //   33: checkcast net/minecraft/world/entity/player/Player
    //   36: astore #18
    //   38: aload #18
    //   40: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   43: aload #9
    //   45: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   48: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   51: ifne -> 426
    //   54: dload_1
    //   55: aload #7
    //   57: invokevirtual m_122429_ : ()I
    //   60: i2d
    //   61: dadd
    //   62: dstore #10
    //   64: dload_3
    //   65: aload #7
    //   67: invokevirtual m_122430_ : ()I
    //   70: i2d
    //   71: dadd
    //   72: dstore #12
    //   74: dload #5
    //   76: aload #7
    //   78: invokevirtual m_122431_ : ()I
    //   81: i2d
    //   82: dadd
    //   83: dstore #14
    //   85: aload_0
    //   86: instanceof net/minecraft/server/level/ServerLevel
    //   89: ifeq -> 361
    //   92: aload_0
    //   93: checkcast net/minecraft/server/level/ServerLevel
    //   96: astore #19
    //   98: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_ITEM : Lnet/minecraftforge/registries/RegistryObject;
    //   101: invokevirtual get : ()Ljava/lang/Object;
    //   104: checkcast net/minecraft/world/entity/EntityType
    //   107: aload #19
    //   109: aconst_null
    //   110: aconst_null
    //   111: dload #10
    //   113: dload #12
    //   115: dload #14
    //   117: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   120: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   123: iconst_0
    //   124: iconst_0
    //   125: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   128: astore #20
    //   130: aload #20
    //   132: ifnull -> 361
    //   135: aload #20
    //   137: aload_0
    //   138: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   143: invokeinterface m_188501_ : ()F
    //   148: ldc 360.0
    //   150: fmul
    //   151: invokevirtual m_146922_ : (F)V
    //   154: aload #20
    //   156: astore #21
    //   158: aload #21
    //   160: aload #8
    //   162: invokevirtual m_146908_ : ()F
    //   165: invokevirtual m_146922_ : (F)V
    //   168: aload #21
    //   170: fconst_0
    //   171: invokevirtual m_146926_ : (F)V
    //   174: aload #21
    //   176: aload #21
    //   178: invokevirtual m_146908_ : ()F
    //   181: invokevirtual m_5618_ : (F)V
    //   184: aload #21
    //   186: aload #21
    //   188: invokevirtual m_146908_ : ()F
    //   191: invokevirtual m_5616_ : (F)V
    //   194: aload #21
    //   196: aload #21
    //   198: invokevirtual m_146908_ : ()F
    //   201: putfield f_19859_ : F
    //   204: aload #21
    //   206: aload #21
    //   208: invokevirtual m_146909_ : ()F
    //   211: putfield f_19860_ : F
    //   214: aload #21
    //   216: instanceof net/minecraft/world/entity/LivingEntity
    //   219: ifeq -> 249
    //   222: aload #21
    //   224: checkcast net/minecraft/world/entity/LivingEntity
    //   227: astore #22
    //   229: aload #22
    //   231: aload #22
    //   233: invokevirtual m_146908_ : ()F
    //   236: putfield f_20884_ : F
    //   239: aload #22
    //   241: aload #22
    //   243: invokevirtual m_146908_ : ()F
    //   246: putfield f_20886_ : F
    //   249: aload #20
    //   251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   254: ldc 'OWNER_UUID'
    //   256: aload #8
    //   258: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   261: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   264: aload #20
    //   266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   269: ldc 'Thunder'
    //   271: ldc2_w 6.0
    //   274: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   277: aload #20
    //   279: astore #21
    //   281: aload #21
    //   283: instanceof net/minecraft/world/entity/player/Player
    //   286: ifeq -> 325
    //   289: aload #21
    //   291: checkcast net/minecraft/world/entity/player/Player
    //   294: astore #22
    //   296: aload #22
    //   298: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   301: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   304: iconst_3
    //   305: aload #9
    //   307: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   310: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   313: pop
    //   314: aload #22
    //   316: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   319: invokevirtual m_6596_ : ()V
    //   322: goto -> 353
    //   325: aload #21
    //   327: instanceof net/minecraft/world/entity/LivingEntity
    //   330: ifeq -> 353
    //   333: aload #21
    //   335: checkcast net/minecraft/world/entity/LivingEntity
    //   338: astore #23
    //   340: aload #23
    //   342: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   345: aload #9
    //   347: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   350: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   353: aload #19
    //   355: aload #20
    //   357: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   360: pop
    //   361: aload #8
    //   363: instanceof net/minecraft/world/entity/player/Player
    //   366: ifeq -> 390
    //   369: aload #8
    //   371: checkcast net/minecraft/world/entity/player/Player
    //   374: astore #19
    //   376: aload #19
    //   378: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   381: getfield f_35937_ : Z
    //   384: ifeq -> 390
    //   387: goto -> 420
    //   390: aload #8
    //   392: instanceof net/minecraft/world/entity/player/Player
    //   395: ifeq -> 420
    //   398: aload #8
    //   400: checkcast net/minecraft/world/entity/player/Player
    //   403: astore #20
    //   405: aload #20
    //   407: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   410: aload #9
    //   412: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   415: bipush #100
    //   417: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   420: aload #9
    //   422: iconst_1
    //   423: invokevirtual m_41774_ : (I)V
    //   426: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 10
    //   #20	-> 11
    //   #21	-> 14
    //   #22	-> 17
    //   #23	-> 20
    //   #24	-> 23
    //   #25	-> 54
    //   #26	-> 64
    //   #27	-> 74
    //   #28	-> 85
    //   #29	-> 98
    //   #30	-> 130
    //   #31	-> 135
    //   #33	-> 154
    //   #34	-> 158
    //   #35	-> 168
    //   #36	-> 174
    //   #37	-> 184
    //   #38	-> 194
    //   #39	-> 204
    //   #40	-> 214
    //   #41	-> 229
    //   #42	-> 239
    //   #45	-> 249
    //   #46	-> 264
    //   #48	-> 277
    //   #49	-> 281
    //   #50	-> 296
    //   #51	-> 314
    //   #52	-> 325
    //   #53	-> 340
    //   #56	-> 353
    //   #59	-> 361
    //   #60	-> 390
    //   #61	-> 405
    //   #63	-> 420
    //   #65	-> 426
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   38	16	18	_plrCldCheck1	Lnet/minecraft/world/entity/player/Player;
    //   229	20	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   158	91	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   296	29	22	_player	Lnet/minecraft/world/entity/player/Player;
    //   340	13	23	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   281	72	21	_entity	Lnet/minecraft/world/entity/Entity;
    //   130	231	20	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   98	263	19	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   376	14	19	_plr	Lnet/minecraft/world/entity/player/Player;
    //   405	15	20	_player	Lnet/minecraft/world/entity/player/Player;
    //   0	427	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	427	1	x	D
    //   0	427	3	y	D
    //   0	427	5	z	D
    //   0	427	7	direction	Lnet/minecraft/core/Direction;
    //   0	427	8	entity	Lnet/minecraft/world/entity/Entity;
    //   0	427	9	itemstack	Lnet/minecraft/world/item/ItemStack;
    //   14	413	10	x_pos	D
    //   17	410	12	y_pos	D
    //   20	407	14	z_pos	D
    //   23	404	16	HP	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\NyoiStaffRightclickedOnBlockProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */