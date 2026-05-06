package net.mcreator.jujutsucraft.procedures;

import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class HumanStockCarRightClickedOnBlockProcedure {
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
    //   20: aload #8
    //   22: instanceof net/minecraft/world/entity/LivingEntity
    //   25: ifeq -> 52
    //   28: aload #8
    //   30: checkcast net/minecraft/world/entity/LivingEntity
    //   33: astore #16
    //   35: aload #16
    //   37: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   40: invokevirtual get : ()Ljava/lang/Object;
    //   43: checkcast net/minecraft/world/effect/MobEffect
    //   46: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   49: ifne -> 691
    //   52: aload #8
    //   54: instanceof net/minecraft/world/entity/LivingEntity
    //   57: ifeq -> 84
    //   60: aload #8
    //   62: checkcast net/minecraft/world/entity/LivingEntity
    //   65: astore #17
    //   67: aload #17
    //   69: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   72: invokevirtual get : ()Ljava/lang/Object;
    //   75: checkcast net/minecraft/world/effect/MobEffect
    //   78: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   81: ifne -> 691
    //   84: aload #8
    //   86: instanceof net/minecraft/world/entity/LivingEntity
    //   89: ifeq -> 116
    //   92: aload #8
    //   94: checkcast net/minecraft/world/entity/LivingEntity
    //   97: astore #18
    //   99: aload #18
    //   101: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   104: invokevirtual get : ()Ljava/lang/Object;
    //   107: checkcast net/minecraft/world/effect/MobEffect
    //   110: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   113: ifne -> 691
    //   116: aload #8
    //   118: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   121: aconst_null
    //   122: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   125: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   128: dup
    //   129: invokespecial <init> : ()V
    //   132: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   135: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   138: getfield PlayerCurseTechnique : D
    //   141: ldc2_w 15.0
    //   144: dcmpl
    //   145: ifeq -> 180
    //   148: aload #8
    //   150: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   153: aconst_null
    //   154: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   157: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   160: dup
    //   161: invokespecial <init> : ()V
    //   164: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   167: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   170: getfield PlayerCurseTechnique2 : D
    //   173: ldc2_w 15.0
    //   176: dcmpl
    //   177: ifne -> 691
    //   180: dload_1
    //   181: aload #7
    //   183: invokevirtual m_122429_ : ()I
    //   186: i2d
    //   187: dadd
    //   188: dstore #12
    //   190: dload_3
    //   191: aload #7
    //   193: invokevirtual m_122430_ : ()I
    //   196: i2d
    //   197: dadd
    //   198: dstore #14
    //   200: dload #5
    //   202: aload #7
    //   204: invokevirtual m_122431_ : ()I
    //   207: i2d
    //   208: dadd
    //   209: dstore #10
    //   211: aload #8
    //   213: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   216: ldc 'friend_num'
    //   218: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   221: dconst_0
    //   222: dcmpl
    //   223: ifne -> 239
    //   226: aload #8
    //   228: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   231: ldc 'friend_num'
    //   233: invokestatic random : ()D
    //   236: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   239: aload_0
    //   240: instanceof net/minecraft/server/level/ServerLevel
    //   243: ifeq -> 325
    //   246: aload_0
    //   247: checkcast net/minecraft/server/level/ServerLevel
    //   250: astore #19
    //   252: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.HUMAN_CAR : Lnet/minecraftforge/registries/RegistryObject;
    //   255: invokevirtual get : ()Ljava/lang/Object;
    //   258: checkcast net/minecraft/world/entity/EntityType
    //   261: aload #19
    //   263: dload #12
    //   265: dload #14
    //   267: dload #10
    //   269: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   272: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   275: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   278: astore #20
    //   280: aload #20
    //   282: ifnull -> 325
    //   285: aload #20
    //   287: aload #8
    //   289: invokevirtual m_146908_ : ()F
    //   292: invokevirtual m_146922_ : (F)V
    //   295: aload #20
    //   297: aload #8
    //   299: invokevirtual m_146908_ : ()F
    //   302: invokevirtual m_5618_ : (F)V
    //   305: aload #20
    //   307: aload #8
    //   309: invokevirtual m_146908_ : ()F
    //   312: invokevirtual m_5616_ : (F)V
    //   315: aload #20
    //   317: aload #8
    //   319: invokevirtual m_146909_ : ()F
    //   322: invokevirtual m_146926_ : (F)V
    //   325: new net/minecraft/world/phys/Vec3
    //   328: dup
    //   329: dload #12
    //   331: dload #14
    //   333: dload #10
    //   335: invokespecial <init> : (DDD)V
    //   338: astore #19
    //   340: aload_0
    //   341: ldc net/minecraft/world/entity/Entity
    //   343: new net/minecraft/world/phys/AABB
    //   346: dup
    //   347: aload #19
    //   349: aload #19
    //   351: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   354: ldc2_w 0.5
    //   357: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   360: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   365: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   370: astore #20
    //   372: aload #20
    //   374: invokeinterface iterator : ()Ljava/util/Iterator;
    //   379: astore #21
    //   381: aload #21
    //   383: invokeinterface hasNext : ()Z
    //   388: ifeq -> 656
    //   391: aload #21
    //   393: invokeinterface next : ()Ljava/lang/Object;
    //   398: checkcast net/minecraft/world/entity/Entity
    //   401: astore #22
    //   403: aload #22
    //   405: instanceof net/mcreator/jujutsucraft/entity/HumanCarEntity
    //   408: ifeq -> 653
    //   411: aload #22
    //   413: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   416: ldc 'friend_num'
    //   418: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   421: dconst_0
    //   422: dcmpl
    //   423: ifne -> 653
    //   426: aload #22
    //   428: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   431: ldc 'OWNER_UUID'
    //   433: aload #8
    //   435: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   438: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   441: aload #22
    //   443: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   446: ldc 'friend_num'
    //   448: aload #8
    //   450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   453: ldc 'friend_num'
    //   455: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   458: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   461: aload #22
    //   463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   466: ldc 'friend_num_worker'
    //   468: aload #8
    //   470: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   473: ldc 'friend_num'
    //   475: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   478: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   481: aload #22
    //   483: instanceof net/minecraft/world/entity/LivingEntity
    //   486: ifeq -> 568
    //   489: aload #22
    //   491: checkcast net/minecraft/world/entity/LivingEntity
    //   494: astore #23
    //   496: aload #23
    //   498: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   501: invokevirtual m_5776_ : ()Z
    //   504: ifne -> 568
    //   507: aload #23
    //   509: new net/minecraft/world/effect/MobEffectInstance
    //   512: dup
    //   513: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   516: ldc 2147483647
    //   518: aload #8
    //   520: instanceof net/minecraft/world/entity/LivingEntity
    //   523: ifeq -> 558
    //   526: aload #8
    //   528: checkcast net/minecraft/world/entity/LivingEntity
    //   531: astore #24
    //   533: aload #24
    //   535: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   538: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   541: ifeq -> 558
    //   544: aload #24
    //   546: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   549: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   552: invokevirtual m_19564_ : ()I
    //   555: goto -> 559
    //   558: iconst_0
    //   559: iconst_0
    //   560: iconst_0
    //   561: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   564: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   567: pop
    //   568: aload #22
    //   570: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   573: ldc_w 'JujutsuSorcerer'
    //   576: aload #8
    //   578: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   581: ldc_w 'JujutsuSorcerer'
    //   584: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   587: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   590: aload #22
    //   592: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   595: ldc_w 'CurseUser'
    //   598: aload #8
    //   600: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   603: ldc_w 'CurseUser'
    //   606: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   609: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   612: aload #22
    //   614: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   617: ldc_w 'Player'
    //   620: aload #8
    //   622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   625: ldc_w 'Player'
    //   628: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   631: ifne -> 642
    //   634: aload #8
    //   636: instanceof net/minecraft/world/entity/player/Player
    //   639: ifeq -> 646
    //   642: iconst_1
    //   643: goto -> 647
    //   646: iconst_0
    //   647: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   650: goto -> 656
    //   653: goto -> 381
    //   656: aload #8
    //   658: instanceof net/minecraft/world/entity/player/Player
    //   661: ifeq -> 685
    //   664: aload #8
    //   666: checkcast net/minecraft/world/entity/player/Player
    //   669: astore #19
    //   671: aload #19
    //   673: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   676: aload #9
    //   678: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   681: iconst_3
    //   682: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   685: aload #9
    //   687: iconst_1
    //   688: invokevirtual m_41774_ : (I)V
    //   691: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #26	-> 0
    //   #27	-> 10
    //   #28	-> 11
    //   #29	-> 14
    //   #30	-> 17
    //   #31	-> 20
    //   #32	-> 92
    //   #33	-> 116
    //   #34	-> 154
    //   #35	-> 180
    //   #36	-> 190
    //   #37	-> 200
    //   #38	-> 211
    //   #39	-> 226
    //   #41	-> 239
    //   #42	-> 252
    //   #43	-> 280
    //   #44	-> 285
    //   #45	-> 295
    //   #46	-> 305
    //   #47	-> 315
    //   #51	-> 325
    //   #52	-> 340
    //   #53	-> 372
    //   #54	-> 403
    //   #55	-> 411
    //   #56	-> 426
    //   #57	-> 441
    //   #58	-> 461
    //   #59	-> 481
    //   #60	-> 507
    //   #61	-> 518
    //   #60	-> 564
    //   #62	-> 568
    //   #63	-> 590
    //   #64	-> 612
    //   #65	-> 650
    //   #68	-> 653
    //   #70	-> 656
    //   #71	-> 671
    //   #72	-> 685
    //   #75	-> 691
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   35	17	16	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   67	17	17	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   99	17	18	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   280	45	20	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   252	73	19	_level	Lnet/minecraft/server/level/ServerLevel;
    //   533	25	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   496	72	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   403	250	22	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   340	316	19	_center	Lnet/minecraft/world/phys/Vec3;
    //   372	284	20	_entfound	Ljava/util/List;
    //   671	14	19	_player	Lnet/minecraft/world/entity/player/Player;
    //   0	692	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	692	1	x	D
    //   0	692	3	y	D
    //   0	692	5	z	D
    //   0	692	7	direction	Lnet/minecraft/core/Direction;
    //   0	692	8	entity	Lnet/minecraft/world/entity/Entity;
    //   0	692	9	itemstack	Lnet/minecraft/world/item/ItemStack;
    //   14	678	10	z_pos	D
    //   17	675	12	x_pos	D
    //   20	672	14	y_pos	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   372	284	20	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HumanStockCarRightClickedOnBlockProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */