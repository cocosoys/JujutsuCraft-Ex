package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;

public class ZoneEffectStartedappliedProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_1
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: dconst_0
    //   13: dstore #7
    //   15: aload_0
    //   16: instanceof net/minecraft/world/entity/LivingEntity
    //   19: ifeq -> 66
    //   22: aload_0
    //   23: checkcast net/minecraft/world/entity/LivingEntity
    //   26: astore #9
    //   28: aload #9
    //   30: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   33: invokevirtual get : ()Ljava/lang/Object;
    //   36: checkcast net/minecraft/world/effect/MobEffect
    //   39: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   42: ifeq -> 66
    //   45: aload #9
    //   47: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   50: invokevirtual get : ()Ljava/lang/Object;
    //   53: checkcast net/minecraft/world/effect/MobEffect
    //   56: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   59: invokevirtual m_19564_ : ()I
    //   62: i2d
    //   63: goto -> 67
    //   66: dconst_0
    //   67: dstore_1
    //   68: aload_0
    //   69: instanceof net/minecraft/world/entity/LivingEntity
    //   72: ifeq -> 119
    //   75: aload_0
    //   76: checkcast net/minecraft/world/entity/LivingEntity
    //   79: astore #9
    //   81: aload #9
    //   83: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   86: invokevirtual get : ()Ljava/lang/Object;
    //   89: checkcast net/minecraft/world/effect/MobEffect
    //   92: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   95: ifeq -> 119
    //   98: aload #9
    //   100: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   103: invokevirtual get : ()Ljava/lang/Object;
    //   106: checkcast net/minecraft/world/effect/MobEffect
    //   109: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   112: invokevirtual m_19557_ : ()I
    //   115: i2d
    //   116: goto -> 120
    //   119: dconst_0
    //   120: dstore_3
    //   121: dload_3
    //   122: ldc2_w 20.0
    //   125: dcmpl
    //   126: iflt -> 201
    //   129: aload_0
    //   130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   133: ldc 'Life'
    //   135: dconst_1
    //   136: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   139: aload_0
    //   140: instanceof net/minecraft/world/entity/player/Player
    //   143: ifeq -> 201
    //   146: aload_0
    //   147: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   150: aconst_null
    //   151: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   154: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   157: dup
    //   158: invokespecial <init> : ()V
    //   161: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   164: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   167: getfield PlayerCursePowerChange : D
    //   170: ldc2_w 250.0
    //   173: dadd
    //   174: dload_1
    //   175: ldc2_w 50.0
    //   178: dmul
    //   179: dadd
    //   180: dstore #9
    //   182: aload_0
    //   183: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   186: aconst_null
    //   187: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   190: dload #9
    //   192: aload_0
    //   193: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   198: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   201: aload_0
    //   202: instanceof net/minecraft/world/entity/player/Player
    //   205: ifeq -> 409
    //   208: invokestatic random : ()D
    //   211: ldc2_w 0.2
    //   214: dcmpg
    //   215: ifge -> 409
    //   218: aload_0
    //   219: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   222: aconst_null
    //   223: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   226: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   229: dup
    //   230: invokespecial <init> : ()V
    //   233: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   236: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   239: getfield PlayerCurseTechnique : D
    //   242: dstore #7
    //   244: aload_0
    //   245: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   248: aconst_null
    //   249: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   252: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   255: dup
    //   256: invokespecial <init> : ()V
    //   259: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   262: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   265: getfield PlayerCurseTechnique2 : D
    //   268: dstore #5
    //   270: dload #7
    //   272: ldc2_w 21.0
    //   275: dcmpl
    //   276: ifeq -> 288
    //   279: dload #5
    //   281: ldc2_w 21.0
    //   284: dcmpl
    //   285: ifne -> 409
    //   288: aload_0
    //   289: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/item/ItemStack;
    //   292: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   295: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_FINGER : Lnet/minecraftforge/registries/RegistryObject;
    //   298: invokevirtual get : ()Ljava/lang/Object;
    //   301: if_acmpne -> 409
    //   304: aload_0
    //   305: instanceof net/minecraft/server/level/ServerPlayer
    //   308: ifeq -> 409
    //   311: aload_0
    //   312: checkcast net/minecraft/server/level/ServerPlayer
    //   315: astore #9
    //   317: aload #9
    //   319: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   322: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   325: new net/minecraft/resources/ResourceLocation
    //   328: dup
    //   329: ldc 'jujutsucraft:skill_dismantle_itadori'
    //   331: invokespecial <init> : (Ljava/lang/String;)V
    //   334: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   337: astore #10
    //   339: aload #9
    //   341: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   344: aload #10
    //   346: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   349: astore #11
    //   351: aload #11
    //   353: invokevirtual m_8193_ : ()Z
    //   356: ifne -> 409
    //   359: aload #11
    //   361: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   364: invokeinterface iterator : ()Ljava/util/Iterator;
    //   369: astore #12
    //   371: aload #12
    //   373: invokeinterface hasNext : ()Z
    //   378: ifeq -> 409
    //   381: aload #12
    //   383: invokeinterface next : ()Ljava/lang/Object;
    //   388: checkcast java/lang/String
    //   391: astore #13
    //   393: aload #9
    //   395: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   398: aload #10
    //   400: aload #13
    //   402: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   405: pop
    //   406: goto -> 371
    //   409: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 4
    //   #19	-> 5
    //   #20	-> 7
    //   #21	-> 9
    //   #22	-> 12
    //   #23	-> 15
    //   #24	-> 68
    //   #25	-> 121
    //   #26	-> 129
    //   #27	-> 139
    //   #29	-> 146
    //   #30	-> 182
    //   #37	-> 201
    //   #38	-> 208
    //   #39	-> 218
    //   #40	-> 244
    //   #41	-> 270
    //   #42	-> 288
    //   #43	-> 304
    //   #44	-> 317
    //   #45	-> 339
    //   #46	-> 351
    //   #47	-> 359
    //   #48	-> 393
    //   #55	-> 409
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   28	38	9	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   81	38	9	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   182	19	9	_setval	D
    //   393	13	13	criteria	Ljava/lang/String;
    //   339	70	10	_adv	Lnet/minecraft/advancements/Advancement;
    //   351	58	11	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   317	92	9	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   0	410	0	entity	Lnet/minecraft/world/entity/Entity;
    //   7	403	1	level	D
    //   9	401	3	tick	D
    //   12	398	5	cursed_technique2	D
    //   15	395	7	cursed_technique	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ZoneEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */