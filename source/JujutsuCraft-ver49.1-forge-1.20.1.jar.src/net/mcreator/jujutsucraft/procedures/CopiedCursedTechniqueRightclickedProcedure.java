package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class CopiedCursedTechniqueRightclickedProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #9
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: aload #7
    //   17: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   20: ldc 'PRESS_Z'
    //   22: iconst_0
    //   23: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   26: aload #8
    //   28: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   31: ldc 'skill'
    //   33: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   36: dconst_0
    //   37: dcmpl
    //   38: ifle -> 295
    //   41: aload #8
    //   43: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   46: ldc 'Used'
    //   48: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   51: ifne -> 295
    //   54: aload #7
    //   56: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   59: aconst_null
    //   60: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   63: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   66: dup
    //   67: invokespecial <init> : ()V
    //   70: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   73: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   76: getfield PlayerCurseTechnique : D
    //   79: ldc2_w 5.0
    //   82: dcmpl
    //   83: ifeq -> 118
    //   86: aload #7
    //   88: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   91: aconst_null
    //   92: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   95: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   98: dup
    //   99: invokespecial <init> : ()V
    //   102: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   105: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   108: getfield PlayerCurseTechnique2 : D
    //   111: ldc2_w 5.0
    //   114: dcmpl
    //   115: ifne -> 252
    //   118: aload_0
    //   119: aload #7
    //   121: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   124: ifne -> 172
    //   127: aload #7
    //   129: instanceof net/minecraft/world/entity/LivingEntity
    //   132: ifeq -> 252
    //   135: aload #7
    //   137: checkcast net/minecraft/world/entity/LivingEntity
    //   140: astore #14
    //   142: aload #14
    //   144: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   147: invokevirtual get : ()Ljava/lang/Object;
    //   150: checkcast net/minecraft/world/effect/MobEffect
    //   153: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   156: ifeq -> 252
    //   159: aload #7
    //   161: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   164: ldc 'Failed'
    //   166: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   169: ifne -> 252
    //   172: aload #7
    //   174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   177: ldc 'skill'
    //   179: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   182: dconst_0
    //   183: dcmpl
    //   184: ifne -> 295
    //   187: aload #8
    //   189: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   192: ldc 'used_item'
    //   194: iconst_1
    //   195: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   198: aload_0
    //   199: dload_1
    //   200: dload_3
    //   201: dload #5
    //   203: aload #7
    //   205: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   208: aload #7
    //   210: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   213: ldc 'skill'
    //   215: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   218: dconst_0
    //   219: dcmpl
    //   220: ifle -> 238
    //   223: aload #7
    //   225: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   228: ldc 'skill'
    //   230: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   233: dstore #12
    //   235: iconst_1
    //   236: istore #9
    //   238: aload #8
    //   240: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   243: ldc 'used_item'
    //   245: iconst_0
    //   246: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   249: goto -> 295
    //   252: aload #7
    //   254: instanceof net/minecraft/world/entity/player/Player
    //   257: ifeq -> 295
    //   260: aload #7
    //   262: checkcast net/minecraft/world/entity/player/Player
    //   265: astore #15
    //   267: aload #15
    //   269: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   272: invokevirtual m_5776_ : ()Z
    //   275: ifne -> 295
    //   278: aload #15
    //   280: ldc 'jujutsu.message.dont_use'
    //   282: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   285: invokevirtual getString : ()Ljava/lang/String;
    //   288: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   291: iconst_1
    //   292: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   295: ldc2_w -230.0
    //   298: invokestatic random : ()D
    //   301: dsub
    //   302: dstore #10
    //   304: iload #9
    //   306: ifeq -> 374
    //   309: aload_0
    //   310: instanceof net/minecraft/server/level/ServerLevel
    //   313: ifeq -> 374
    //   316: aload_0
    //   317: checkcast net/minecraft/server/level/ServerLevel
    //   320: astore #14
    //   322: getstatic net/minecraft/world/entity/EntityType.f_20549_ : Lnet/minecraft/world/entity/EntityType;
    //   325: aload #14
    //   327: aload #7
    //   329: invokevirtual m_20185_ : ()D
    //   332: dload #10
    //   334: aload #7
    //   336: invokevirtual m_20189_ : ()D
    //   339: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   342: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   345: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   348: astore #15
    //   350: aload #15
    //   352: ifnull -> 374
    //   355: aload #15
    //   357: aload_0
    //   358: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   363: invokeinterface m_188501_ : ()F
    //   368: ldc 360.0
    //   370: fmul
    //   371: invokevirtual m_146922_ : (F)V
    //   374: iconst_0
    //   375: istore #9
    //   377: new net/minecraft/world/phys/Vec3
    //   380: dup
    //   381: aload #7
    //   383: invokevirtual m_20185_ : ()D
    //   386: dload #10
    //   388: aload #7
    //   390: invokevirtual m_20189_ : ()D
    //   393: invokespecial <init> : (DDD)V
    //   396: astore #14
    //   398: aload_0
    //   399: ldc net/minecraft/world/entity/Entity
    //   401: new net/minecraft/world/phys/AABB
    //   404: dup
    //   405: aload #14
    //   407: aload #14
    //   409: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   412: ldc2_w 0.5
    //   415: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   418: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   423: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   428: astore #15
    //   430: aload #15
    //   432: invokeinterface iterator : ()Ljava/util/Iterator;
    //   437: astore #16
    //   439: aload #16
    //   441: invokeinterface hasNext : ()Z
    //   446: ifeq -> 609
    //   449: aload #16
    //   451: invokeinterface next : ()Ljava/lang/Object;
    //   456: checkcast net/minecraft/world/entity/Entity
    //   459: astore #17
    //   461: aload #17
    //   463: instanceof net/minecraft/world/entity/ambient/Bat
    //   466: ifeq -> 606
    //   469: aload #17
    //   471: invokevirtual m_6084_ : ()Z
    //   474: ifeq -> 606
    //   477: iconst_1
    //   478: istore #9
    //   480: aload #17
    //   482: astore #18
    //   484: aload #18
    //   486: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   489: invokevirtual m_5776_ : ()Z
    //   492: ifne -> 587
    //   495: aload #18
    //   497: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   500: ifnull -> 587
    //   503: aload #18
    //   505: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   508: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   511: new net/minecraft/commands/CommandSourceStack
    //   514: dup
    //   515: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   518: aload #18
    //   520: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   523: aload #18
    //   525: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   528: aload #18
    //   530: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   533: instanceof net/minecraft/server/level/ServerLevel
    //   536: ifeq -> 550
    //   539: aload #18
    //   541: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   544: checkcast net/minecraft/server/level/ServerLevel
    //   547: goto -> 551
    //   550: aconst_null
    //   551: iconst_4
    //   552: aload #18
    //   554: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   557: invokeinterface getString : ()Ljava/lang/String;
    //   562: aload #18
    //   564: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   567: aload #18
    //   569: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   572: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   575: aload #18
    //   577: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   580: ldc_w 'kill @s'
    //   583: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   586: pop
    //   587: aload #17
    //   589: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   592: invokevirtual m_5776_ : ()Z
    //   595: ifne -> 609
    //   598: aload #17
    //   600: invokevirtual m_146870_ : ()V
    //   603: goto -> 609
    //   606: goto -> 439
    //   609: iload #9
    //   611: ifeq -> 776
    //   614: aload #7
    //   616: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   619: ldc 'skill'
    //   621: dload #12
    //   623: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   626: aload #7
    //   628: instanceof net/minecraft/world/entity/LivingEntity
    //   631: ifeq -> 680
    //   634: aload #7
    //   636: checkcast net/minecraft/world/entity/LivingEntity
    //   639: astore #14
    //   641: aload #14
    //   643: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   646: invokevirtual m_5776_ : ()Z
    //   649: ifne -> 680
    //   652: aload #14
    //   654: new net/minecraft/world/effect/MobEffectInstance
    //   657: dup
    //   658: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   661: invokevirtual get : ()Ljava/lang/Object;
    //   664: checkcast net/minecraft/world/effect/MobEffect
    //   667: ldc_w 2147483647
    //   670: iconst_0
    //   671: iconst_0
    //   672: iconst_0
    //   673: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   676: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   679: pop
    //   680: aload #8
    //   682: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   685: ldc 'Used'
    //   687: iconst_1
    //   688: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   691: aload #7
    //   693: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   696: ldc 'PRESS_Z'
    //   698: iconst_1
    //   699: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   702: aload #7
    //   704: instanceof net/minecraft/world/entity/player/Player
    //   707: ifeq -> 747
    //   710: aload #7
    //   712: checkcast net/minecraft/world/entity/player/Player
    //   715: astore #14
    //   717: aload #14
    //   719: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   722: invokevirtual m_5776_ : ()Z
    //   725: ifne -> 747
    //   728: aload #14
    //   730: aload #8
    //   732: invokevirtual m_41611_ : ()Lnet/minecraft/network/chat/Component;
    //   735: invokeinterface getString : ()Ljava/lang/String;
    //   740: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   743: iconst_1
    //   744: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   747: aload #7
    //   749: instanceof net/minecraft/world/entity/player/Player
    //   752: ifeq -> 776
    //   755: aload #7
    //   757: checkcast net/minecraft/world/entity/player/Player
    //   760: astore #14
    //   762: aload #14
    //   764: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   767: aload #8
    //   769: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   772: iconst_5
    //   773: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   776: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #27	-> 0
    //   #28	-> 5
    //   #29	-> 6
    //   #30	-> 9
    //   #31	-> 12
    //   #32	-> 15
    //   #33	-> 26
    //   #34	-> 54
    //   #35	-> 92
    //   #36	-> 121
    //   #37	-> 172
    //   #38	-> 187
    //   #39	-> 198
    //   #40	-> 208
    //   #41	-> 223
    //   #42	-> 235
    //   #44	-> 238
    //   #47	-> 252
    //   #48	-> 278
    //   #51	-> 295
    //   #52	-> 304
    //   #53	-> 309
    //   #54	-> 322
    //   #55	-> 350
    //   #56	-> 355
    //   #60	-> 374
    //   #62	-> 377
    //   #63	-> 398
    //   #64	-> 430
    //   #65	-> 461
    //   #66	-> 469
    //   #67	-> 477
    //   #69	-> 480
    //   #70	-> 484
    //   #71	-> 503
    //   #72	-> 554
    //   #71	-> 583
    //   #75	-> 587
    //   #76	-> 598
    //   #80	-> 606
    //   #82	-> 609
    //   #83	-> 614
    //   #84	-> 626
    //   #85	-> 652
    //   #86	-> 680
    //   #87	-> 691
    //   #88	-> 702
    //   #89	-> 728
    //   #90	-> 747
    //   #91	-> 762
    //   #93	-> 776
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   142	30	14	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   267	28	15	_player	Lnet/minecraft/world/entity/player/Player;
    //   350	24	15	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   322	52	14	_level	Lnet/minecraft/server/level/ServerLevel;
    //   484	103	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   461	145	17	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   398	211	14	_center	Lnet/minecraft/world/phys/Vec3;
    //   430	179	15	_entfound	Ljava/util/List;
    //   641	39	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   717	30	14	_player	Lnet/minecraft/world/entity/player/Player;
    //   762	14	14	_player	Lnet/minecraft/world/entity/player/Player;
    //   0	777	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	777	1	x	D
    //   0	777	3	y	D
    //   0	777	5	z	D
    //   0	777	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	777	8	itemstack	Lnet/minecraft/world/item/ItemStack;
    //   9	768	9	used	Z
    //   12	765	10	NUM1	D
    //   15	762	12	skill	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   430	179	15	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CopiedCursedTechniqueRightclickedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */