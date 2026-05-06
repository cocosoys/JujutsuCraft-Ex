package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class KugisakiRightClickProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #9
    //   9: dconst_0
    //   10: dstore #11
    //   12: iconst_0
    //   13: istore #13
    //   15: aload #7
    //   17: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   20: ldc 'skill'
    //   22: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   25: dconst_0
    //   26: dcmpl
    //   27: ifne -> 399
    //   30: aload #7
    //   32: instanceof net/minecraft/world/entity/LivingEntity
    //   35: ifeq -> 62
    //   38: aload #7
    //   40: checkcast net/minecraft/world/entity/LivingEntity
    //   43: astore #14
    //   45: aload #14
    //   47: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   50: invokevirtual get : ()Ljava/lang/Object;
    //   53: checkcast net/minecraft/world/effect/MobEffect
    //   56: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   59: ifne -> 399
    //   62: new java/util/concurrent/atomic/AtomicReference
    //   65: dup
    //   66: invokespecial <init> : ()V
    //   69: astore #15
    //   71: aload #7
    //   73: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   76: aconst_null
    //   77: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   80: aload #15
    //   82: dup
    //   83: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   86: pop
    //   87: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   92: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   95: aload #15
    //   97: invokevirtual get : ()Ljava/lang/Object;
    //   100: ifnull -> 170
    //   103: iconst_0
    //   104: istore #16
    //   106: iload #16
    //   108: aload #15
    //   110: invokevirtual get : ()Ljava/lang/Object;
    //   113: checkcast net/minecraftforge/items/IItemHandler
    //   116: invokeinterface getSlots : ()I
    //   121: if_icmpge -> 170
    //   124: aload #15
    //   126: invokevirtual get : ()Ljava/lang/Object;
    //   129: checkcast net/minecraftforge/items/IItemHandler
    //   132: iload #16
    //   134: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   139: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   142: astore #17
    //   144: aload #17
    //   146: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   149: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.NAIL : Lnet/minecraftforge/registries/RegistryObject;
    //   152: invokevirtual get : ()Ljava/lang/Object;
    //   155: if_acmpne -> 164
    //   158: iconst_1
    //   159: istore #13
    //   161: goto -> 170
    //   164: iinc #16, 1
    //   167: goto -> 106
    //   170: iload #13
    //   172: ifeq -> 233
    //   175: aload #7
    //   177: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   180: aconst_null
    //   181: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   184: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   187: dup
    //   188: invokespecial <init> : ()V
    //   191: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   194: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   197: getfield PlayerCursePower : D
    //   200: aload #7
    //   202: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   205: aconst_null
    //   206: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   209: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   212: dup
    //   213: invokespecial <init> : ()V
    //   216: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   219: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   222: getfield PlayerCursePowerChange : D
    //   225: dadd
    //   226: ldc2_w 10.0
    //   229: dcmpl
    //   230: ifge -> 259
    //   233: aload #7
    //   235: instanceof net/minecraft/world/entity/player/Player
    //   238: ifeq -> 353
    //   241: aload #7
    //   243: checkcast net/minecraft/world/entity/player/Player
    //   246: astore #15
    //   248: aload #15
    //   250: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   253: getfield f_35937_ : Z
    //   256: ifeq -> 353
    //   259: aload #7
    //   261: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   264: aconst_null
    //   265: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   268: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   271: dup
    //   272: invokespecial <init> : ()V
    //   275: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   278: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   281: getfield PlayerCursePowerChange : D
    //   284: ldc2_w 10.0
    //   287: dsub
    //   288: dstore #16
    //   290: aload #7
    //   292: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   295: aconst_null
    //   296: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   299: dload #16
    //   301: aload #7
    //   303: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   308: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   311: aload_0
    //   312: dload_1
    //   313: dload_3
    //   314: dload #5
    //   316: aload #7
    //   318: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   321: aload #7
    //   323: instanceof net/minecraft/world/entity/player/Player
    //   326: ifeq -> 350
    //   329: aload #7
    //   331: checkcast net/minecraft/world/entity/player/Player
    //   334: astore #16
    //   336: aload #16
    //   338: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   341: aload #8
    //   343: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   346: iconst_3
    //   347: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   350: goto -> 442
    //   353: aload #7
    //   355: instanceof net/minecraft/world/entity/player/Player
    //   358: ifeq -> 396
    //   361: aload #7
    //   363: checkcast net/minecraft/world/entity/player/Player
    //   366: astore #16
    //   368: aload #16
    //   370: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   373: invokevirtual m_5776_ : ()Z
    //   376: ifne -> 396
    //   379: aload #16
    //   381: ldc 'jujutsu.message.dont_use'
    //   383: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   386: invokevirtual getString : ()Ljava/lang/String;
    //   389: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   392: iconst_1
    //   393: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   396: goto -> 442
    //   399: aload #7
    //   401: instanceof net/minecraft/world/entity/player/Player
    //   404: ifeq -> 442
    //   407: aload #7
    //   409: checkcast net/minecraft/world/entity/player/Player
    //   412: astore #15
    //   414: aload #15
    //   416: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   419: invokevirtual m_5776_ : ()Z
    //   422: ifne -> 442
    //   425: aload #15
    //   427: ldc 'jujutsu.message.dont_use'
    //   429: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   432: invokevirtual getString : ()Ljava/lang/String;
    //   435: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   438: iconst_1
    //   439: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   442: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 5
    //   #23	-> 6
    //   #24	-> 9
    //   #25	-> 12
    //   #26	-> 15
    //   #28	-> 62
    //   #29	-> 71
    //   #30	-> 95
    //   #31	-> 103
    //   #32	-> 124
    //   #33	-> 144
    //   #34	-> 158
    //   #35	-> 161
    //   #31	-> 164
    //   #40	-> 170
    //   #41	-> 181
    //   #42	-> 206
    //   #43	-> 241
    //   #45	-> 259
    //   #46	-> 290
    //   #51	-> 311
    //   #52	-> 321
    //   #53	-> 336
    //   #55	-> 353
    //   #56	-> 379
    //   #59	-> 399
    //   #60	-> 425
    //   #62	-> 442
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   45	17	14	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   144	20	17	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   106	64	16	_idx	I
    //   71	99	15	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   248	11	15	_plr	Lnet/minecraft/world/entity/player/Player;
    //   290	21	16	_setval	D
    //   336	14	16	_player	Lnet/minecraft/world/entity/player/Player;
    //   368	28	16	_player	Lnet/minecraft/world/entity/player/Player;
    //   414	28	15	_player	Lnet/minecraft/world/entity/player/Player;
    //   0	443	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	443	1	x	D
    //   0	443	3	y	D
    //   0	443	5	z	D
    //   0	443	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	443	8	itemstack	Lnet/minecraft/world/item/ItemStack;
    //   9	434	9	old_select	D
    //   12	431	11	old_skill	D
    //   15	428	13	logic_a	Z
    // Local variable type table:
    //   start	length	slot	name	signature
    //   71	99	15	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KugisakiRightClickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */