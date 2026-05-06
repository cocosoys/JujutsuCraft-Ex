/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.Comparator;
/*    */ import net.mcreator.jujutsucraft.entity.JogoAshEntity;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class Effect3Procedure {
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: ifnull -> 8
/*    */     //   4: aload_2
/*    */     //   5: ifnonnull -> 9
/*    */     //   8: return
/*    */     //   9: dconst_0
/*    */     //   10: dstore_3
/*    */     //   11: dconst_0
/*    */     //   12: dstore #5
/*    */     //   14: dconst_0
/*    */     //   15: dstore #7
/*    */     //   17: aconst_null
/*    */     //   18: astore #9
/*    */     //   20: aload_2
/*    */     //   21: astore #9
/*    */     //   23: aload_1
/*    */     //   24: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   27: ldc 'cnt2'
/*    */     //   29: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   32: dconst_0
/*    */     //   33: dcmpl
/*    */     //   34: ifne -> 99
/*    */     //   37: aload #9
/*    */     //   39: invokevirtual m_6084_ : ()Z
/*    */     //   42: ifne -> 89
/*    */     //   45: aload_0
/*    */     //   46: aload_1
/*    */     //   47: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   50: ldc 'OWNER_UUID'
/*    */     //   52: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   55: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*    */     //   58: astore #11
/*    */     //   60: aload #11
/*    */     //   62: instanceof net/minecraft/world/entity/Mob
/*    */     //   65: ifeq -> 83
/*    */     //   68: aload #11
/*    */     //   70: checkcast net/minecraft/world/entity/Mob
/*    */     //   73: astore #10
/*    */     //   75: aload #10
/*    */     //   77: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   80: goto -> 84
/*    */     //   83: aconst_null
/*    */     //   84: aload #9
/*    */     //   86: if_acmpne -> 99
/*    */     //   89: aload_1
/*    */     //   90: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   93: ldc 'cnt2'
/*    */     //   95: dconst_1
/*    */     //   96: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   99: aload #9
/*    */     //   101: iconst_2
/*    */     //   102: invokevirtual m_20254_ : (I)V
/*    */     //   105: aload #9
/*    */     //   107: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   110: ifeq -> 284
/*    */     //   113: aload #9
/*    */     //   115: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   118: astore #10
/*    */     //   120: aload #10
/*    */     //   122: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   125: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   128: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   131: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   134: ifeq -> 284
/*    */     //   137: aload #9
/*    */     //   139: invokevirtual m_6060_ : ()Z
/*    */     //   142: ifeq -> 284
/*    */     //   145: aload #9
/*    */     //   147: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   150: ifeq -> 171
/*    */     //   153: aload #9
/*    */     //   155: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   158: astore #11
/*    */     //   160: aload #11
/*    */     //   162: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   165: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   168: goto -> 174
/*    */     //   171: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   174: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   177: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   180: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   183: if_acmpne -> 284
/*    */     //   186: aload #9
/*    */     //   188: astore #12
/*    */     //   190: aload #12
/*    */     //   192: instanceof net/minecraft/world/entity/player/Player
/*    */     //   195: ifeq -> 245
/*    */     //   198: aload #12
/*    */     //   200: checkcast net/minecraft/world/entity/player/Player
/*    */     //   203: astore #13
/*    */     //   205: aload #13
/*    */     //   207: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   210: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*    */     //   213: iconst_3
/*    */     //   214: new net/minecraft/world/item/ItemStack
/*    */     //   217: dup
/*    */     //   218: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.COSTUME_TAKABA_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   221: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   224: checkcast net/minecraft/world/level/ItemLike
/*    */     //   227: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   230: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*    */     //   233: pop
/*    */     //   234: aload #13
/*    */     //   236: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   239: invokevirtual m_6596_ : ()V
/*    */     //   242: goto -> 284
/*    */     //   245: aload #12
/*    */     //   247: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   250: ifeq -> 284
/*    */     //   253: aload #12
/*    */     //   255: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   258: astore #14
/*    */     //   260: aload #14
/*    */     //   262: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   265: new net/minecraft/world/item/ItemStack
/*    */     //   268: dup
/*    */     //   269: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.COSTUME_TAKABA_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   272: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   275: checkcast net/minecraft/world/level/ItemLike
/*    */     //   278: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   281: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*    */     //   284: aload #9
/*    */     //   286: instanceof net/mcreator/jujutsucraft/entity/JogoEntity
/*    */     //   289: ifeq -> 578
/*    */     //   292: aload #9
/*    */     //   294: invokevirtual m_6084_ : ()Z
/*    */     //   297: ifne -> 578
/*    */     //   300: aload #9
/*    */     //   302: invokevirtual m_20185_ : ()D
/*    */     //   305: dstore_3
/*    */     //   306: aload #9
/*    */     //   308: invokevirtual m_20186_ : ()D
/*    */     //   311: dstore #5
/*    */     //   313: aload #9
/*    */     //   315: invokevirtual m_20189_ : ()D
/*    */     //   318: dstore #7
/*    */     //   320: aload_0
/*    */     //   321: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   324: ifeq -> 405
/*    */     //   327: aload_0
/*    */     //   328: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   331: astore #10
/*    */     //   333: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.JOGO_ASH : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   336: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   339: checkcast net/minecraft/world/entity/EntityType
/*    */     //   342: aload #10
/*    */     //   344: dload_3
/*    */     //   345: dload #5
/*    */     //   347: dload #7
/*    */     //   349: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   352: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
/*    */     //   355: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
/*    */     //   358: astore #11
/*    */     //   360: aload #11
/*    */     //   362: ifnull -> 405
/*    */     //   365: aload #11
/*    */     //   367: aload #9
/*    */     //   369: invokevirtual m_146908_ : ()F
/*    */     //   372: invokevirtual m_146922_ : (F)V
/*    */     //   375: aload #11
/*    */     //   377: aload #9
/*    */     //   379: invokevirtual m_146908_ : ()F
/*    */     //   382: invokevirtual m_5618_ : (F)V
/*    */     //   385: aload #11
/*    */     //   387: aload #9
/*    */     //   389: invokevirtual m_146908_ : ()F
/*    */     //   392: invokevirtual m_5616_ : (F)V
/*    */     //   395: aload #11
/*    */     //   397: aload #9
/*    */     //   399: invokevirtual m_146909_ : ()F
/*    */     //   402: invokevirtual m_146926_ : (F)V
/*    */     //   405: aload_0
/*    */     //   406: ldc net/mcreator/jujutsucraft/entity/JogoAshEntity
/*    */     //   408: new net/minecraft/world/phys/Vec3
/*    */     //   411: dup
/*    */     //   412: dload_3
/*    */     //   413: dload #5
/*    */     //   415: dload #7
/*    */     //   417: invokespecial <init> : (DDD)V
/*    */     //   420: dconst_1
/*    */     //   421: dconst_1
/*    */     //   422: dconst_1
/*    */     //   423: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*    */     //   426: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   431: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   436: invokeinterface isEmpty : ()Z
/*    */     //   441: ifne -> 562
/*    */     //   444: aload_0
/*    */     //   445: ldc net/mcreator/jujutsucraft/entity/JogoAshEntity
/*    */     //   447: new net/minecraft/world/phys/Vec3
/*    */     //   450: dup
/*    */     //   451: dload_3
/*    */     //   452: dload #5
/*    */     //   454: dload #7
/*    */     //   456: invokespecial <init> : (DDD)V
/*    */     //   459: dconst_1
/*    */     //   460: dconst_1
/*    */     //   461: dconst_1
/*    */     //   462: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*    */     //   465: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   470: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   475: invokeinterface stream : ()Ljava/util/stream/Stream;
/*    */     //   480: new net/mcreator/jujutsucraft/procedures/Effect3Procedure$1
/*    */     //   483: dup
/*    */     //   484: invokespecial <init> : ()V
/*    */     //   487: dload_3
/*    */     //   488: dload #5
/*    */     //   490: dload #7
/*    */     //   492: invokevirtual compareDistOf : (DDD)Ljava/util/Comparator;
/*    */     //   495: invokeinterface sorted : (Ljava/util/Comparator;)Ljava/util/stream/Stream;
/*    */     //   500: invokeinterface findFirst : ()Ljava/util/Optional;
/*    */     //   505: aconst_null
/*    */     //   506: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   509: checkcast net/minecraft/world/entity/Entity
/*    */     //   512: astore #11
/*    */     //   514: aload #11
/*    */     //   516: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   519: ifeq -> 562
/*    */     //   522: aload #11
/*    */     //   524: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   527: astore #10
/*    */     //   529: aload #10
/*    */     //   531: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   534: invokevirtual m_5776_ : ()Z
/*    */     //   537: ifne -> 562
/*    */     //   540: aload #10
/*    */     //   542: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   545: dup
/*    */     //   546: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   549: bipush #40
/*    */     //   551: bipush #10
/*    */     //   553: iconst_0
/*    */     //   554: iconst_0
/*    */     //   555: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   558: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   561: pop
/*    */     //   562: aload #9
/*    */     //   564: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   567: invokevirtual m_5776_ : ()Z
/*    */     //   570: ifne -> 578
/*    */     //   573: aload #9
/*    */     //   575: invokevirtual m_146870_ : ()V
/*    */     //   578: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #28	-> 0
/*    */     //   #29	-> 8
/*    */     //   #30	-> 9
/*    */     //   #31	-> 11
/*    */     //   #32	-> 14
/*    */     //   #33	-> 17
/*    */     //   #34	-> 20
/*    */     //   #35	-> 23
/*    */     //   #36	-> 37
/*    */     //   #37	-> 89
/*    */     //   #40	-> 99
/*    */     //   #41	-> 105
/*    */     //   #42	-> 137
/*    */     //   #43	-> 145
/*    */     //   #45	-> 186
/*    */     //   #46	-> 190
/*    */     //   #47	-> 205
/*    */     //   #48	-> 234
/*    */     //   #49	-> 245
/*    */     //   #50	-> 260
/*    */     //   #56	-> 284
/*    */     //   #57	-> 300
/*    */     //   #58	-> 306
/*    */     //   #59	-> 313
/*    */     //   #60	-> 320
/*    */     //   #61	-> 333
/*    */     //   #62	-> 360
/*    */     //   #63	-> 365
/*    */     //   #64	-> 375
/*    */     //   #65	-> 385
/*    */     //   #66	-> 395
/*    */     //   #69	-> 405
/*    */     //   #74	-> 444
/*    */     //   #70	-> 462
/*    */     //   #74	-> 492
/*    */     //   #70	-> 495
/*    */     //   #74	-> 500
/*    */     //   #75	-> 540
/*    */     //   #77	-> 562
/*    */     //   #78	-> 573
/*    */     //   #80	-> 578
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   75	8	10	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   160	11	11	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   205	40	13	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   260	24	14	_living	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   190	94	12	_entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   120	164	10	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   360	45	11	entityToSpawn	Lnet/minecraft/world/entity/Entity;
/*    */     //   333	72	10	_level	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   529	33	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	579	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	579	1	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   0	579	2	entityiterator	Lnet/minecraft/world/entity/Entity;
/*    */     //   11	568	3	x_pos	D
/*    */     //   14	565	5	y_pos	D
/*    */     //   17	562	7	z_pos	D
/*    */     //   20	559	9	entity_a	Lnet/minecraft/world/entity/Entity;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */