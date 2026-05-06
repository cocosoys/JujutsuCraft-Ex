/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.entity.BlockEntity;
/*    */ 
/*    */ public class DomainEntityCollidesInTheBlockProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload #7
/*    */     //   2: ifnonnull -> 6
/*    */     //   5: return
/*    */     //   6: aconst_null
/*    */     //   7: astore #8
/*    */     //   9: ldc ''
/*    */     //   11: astore #9
/*    */     //   13: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   16: astore #10
/*    */     //   18: iconst_0
/*    */     //   19: istore #11
/*    */     //   21: iconst_0
/*    */     //   22: istore #12
/*    */     //   24: iconst_0
/*    */     //   25: istore #13
/*    */     //   27: dconst_0
/*    */     //   28: dstore #14
/*    */     //   30: dconst_0
/*    */     //   31: dstore #16
/*    */     //   33: dconst_0
/*    */     //   34: dstore #18
/*    */     //   36: aload_0
/*    */     //   37: new net/mcreator/jujutsucraft/procedures/DomainEntityCollidesInTheBlockProcedure$1
/*    */     //   40: dup
/*    */     //   41: invokespecial <init> : ()V
/*    */     //   44: aload_0
/*    */     //   45: dload_1
/*    */     //   46: dload_3
/*    */     //   47: dload #5
/*    */     //   49: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   52: ldc 'OWNER_UUID'
/*    */     //   54: invokevirtual getValue : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)Ljava/lang/String;
/*    */     //   57: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*    */     //   60: astore #8
/*    */     //   62: ldc2_w 12.0
/*    */     //   65: dstore #14
/*    */     //   67: new net/mcreator/jujutsucraft/procedures/DomainEntityCollidesInTheBlockProcedure$2
/*    */     //   70: dup
/*    */     //   71: invokespecial <init> : ()V
/*    */     //   74: aload_0
/*    */     //   75: dload_1
/*    */     //   76: dload_3
/*    */     //   77: dload #5
/*    */     //   79: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   82: ldc 'OWNER_UUID'
/*    */     //   84: invokevirtual getValue : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)Ljava/lang/String;
/*    */     //   87: invokevirtual isEmpty : ()Z
/*    */     //   90: ifne -> 1389
/*    */     //   93: aload #8
/*    */     //   95: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   98: ifeq -> 1378
/*    */     //   101: iconst_1
/*    */     //   102: istore #12
/*    */     //   104: aload #8
/*    */     //   106: aload #7
/*    */     //   108: if_acmpne -> 114
/*    */     //   111: iconst_0
/*    */     //   112: istore #12
/*    */     //   114: aload #8
/*    */     //   116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   119: ldc 'friend_num'
/*    */     //   121: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   124: dconst_0
/*    */     //   125: dcmpl
/*    */     //   126: ifeq -> 156
/*    */     //   129: aload #8
/*    */     //   131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   134: ldc 'friend_num'
/*    */     //   136: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   139: aload #7
/*    */     //   141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   144: ldc 'friend_num'
/*    */     //   146: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   149: dcmpl
/*    */     //   150: ifne -> 156
/*    */     //   153: iconst_0
/*    */     //   154: istore #12
/*    */     //   156: aload #8
/*    */     //   158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   161: ldc 'OWNER_UUID'
/*    */     //   163: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   166: aload #7
/*    */     //   168: invokevirtual m_20149_ : ()Ljava/lang/String;
/*    */     //   171: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   174: ifne -> 198
/*    */     //   177: aload #7
/*    */     //   179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   182: ldc 'OWNER_UUID'
/*    */     //   184: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   187: aload #8
/*    */     //   189: invokevirtual m_20149_ : ()Ljava/lang/String;
/*    */     //   192: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   195: ifeq -> 201
/*    */     //   198: iconst_0
/*    */     //   199: istore #12
/*    */     //   201: aload_0
/*    */     //   202: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
/*    */     //   207: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
/*    */     //   212: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModGameRules.JUJUTSUPVP : Lnet/minecraft/world/level/GameRules$Key;
/*    */     //   215: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
/*    */     //   218: ifne -> 266
/*    */     //   221: aload #8
/*    */     //   223: instanceof net/minecraft/world/entity/player/Player
/*    */     //   226: ifne -> 242
/*    */     //   229: aload #8
/*    */     //   231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   234: ldc 'Player'
/*    */     //   236: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   239: ifeq -> 266
/*    */     //   242: aload #7
/*    */     //   244: instanceof net/minecraft/world/entity/player/Player
/*    */     //   247: ifne -> 263
/*    */     //   250: aload #7
/*    */     //   252: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   255: ldc 'Player'
/*    */     //   257: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   260: ifeq -> 266
/*    */     //   263: iconst_0
/*    */     //   264: istore #12
/*    */     //   266: iload #12
/*    */     //   268: ifeq -> 895
/*    */     //   271: aload #7
/*    */     //   273: instanceof net/minecraft/world/entity/player/Player
/*    */     //   276: ifeq -> 329
/*    */     //   279: aload #7
/*    */     //   281: checkcast net/minecraft/world/entity/player/Player
/*    */     //   284: astore #20
/*    */     //   286: aload #20
/*    */     //   288: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
/*    */     //   291: aload #7
/*    */     //   293: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   296: ifeq -> 317
/*    */     //   299: aload #7
/*    */     //   301: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   304: astore #21
/*    */     //   306: aload #21
/*    */     //   308: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   311: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   314: goto -> 320
/*    */     //   317: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   320: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   323: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
/*    */     //   326: ifne -> 895
/*    */     //   329: aload #7
/*    */     //   331: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   334: ifeq -> 355
/*    */     //   337: aload #7
/*    */     //   339: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   342: astore #22
/*    */     //   344: aload #22
/*    */     //   346: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   349: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   352: goto -> 358
/*    */     //   355: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   358: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   361: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   364: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   367: if_acmpeq -> 411
/*    */     //   370: aload #7
/*    */     //   372: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   375: ifeq -> 396
/*    */     //   378: aload #7
/*    */     //   380: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   383: astore #23
/*    */     //   385: aload #23
/*    */     //   387: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   390: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   393: goto -> 399
/*    */     //   396: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   399: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   402: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   405: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   408: if_acmpne -> 895
/*    */     //   411: aload #7
/*    */     //   413: instanceof net/minecraft/world/entity/player/Player
/*    */     //   416: ifeq -> 491
/*    */     //   419: aload #7
/*    */     //   421: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   424: aconst_null
/*    */     //   425: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   428: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   431: dup
/*    */     //   432: invokespecial <init> : ()V
/*    */     //   435: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   438: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   441: getfield PlayerCurseTechnique : D
/*    */     //   444: ldc2_w 16.0
/*    */     //   447: dcmpl
/*    */     //   448: ifeq -> 483
/*    */     //   451: aload #7
/*    */     //   453: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   456: aconst_null
/*    */     //   457: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   460: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   463: dup
/*    */     //   464: invokespecial <init> : ()V
/*    */     //   467: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   470: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   473: getfield PlayerCurseTechnique2 : D
/*    */     //   476: ldc2_w 16.0
/*    */     //   479: dcmpl
/*    */     //   480: ifne -> 487
/*    */     //   483: iconst_1
/*    */     //   484: goto -> 496
/*    */     //   487: iconst_0
/*    */     //   488: goto -> 496
/*    */     //   491: aload #7
/*    */     //   493: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
/*    */     //   496: istore #13
/*    */     //   498: dconst_0
/*    */     //   499: dstore #18
/*    */     //   501: ldc ''
/*    */     //   503: astore #9
/*    */     //   505: dload #18
/*    */     //   507: dconst_0
/*    */     //   508: dcmpl
/*    */     //   509: ifne -> 628
/*    */     //   512: ldc 'skill3705'
/*    */     //   514: astore #9
/*    */     //   516: aload #7
/*    */     //   518: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   521: ifeq -> 542
/*    */     //   524: aload #7
/*    */     //   526: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   529: astore #24
/*    */     //   531: aload #24
/*    */     //   533: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   536: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   539: goto -> 545
/*    */     //   542: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   545: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   548: aload #9
/*    */     //   550: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   553: dconst_0
/*    */     //   554: dcmpl
/*    */     //   555: ifne -> 564
/*    */     //   558: dconst_1
/*    */     //   559: dstore #18
/*    */     //   561: goto -> 628
/*    */     //   564: aload #7
/*    */     //   566: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   569: ifeq -> 590
/*    */     //   572: aload #7
/*    */     //   574: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   577: astore #25
/*    */     //   579: aload #25
/*    */     //   581: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   584: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   587: goto -> 593
/*    */     //   590: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   593: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   596: aload #9
/*    */     //   598: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   601: ldc2_w 100.0
/*    */     //   604: dcmpl
/*    */     //   605: iflt -> 628
/*    */     //   608: iload #13
/*    */     //   610: ifeq -> 628
/*    */     //   613: ldc ''
/*    */     //   615: astore #9
/*    */     //   617: iconst_0
/*    */     //   618: istore #12
/*    */     //   620: aload_0
/*    */     //   621: dload_1
/*    */     //   622: dload_3
/*    */     //   623: dload #5
/*    */     //   625: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDD)V
/*    */     //   628: dload #18
/*    */     //   630: dconst_0
/*    */     //   631: dcmpl
/*    */     //   632: ifle -> 895
/*    */     //   635: iconst_0
/*    */     //   636: istore #24
/*    */     //   638: iload #24
/*    */     //   640: sipush #800
/*    */     //   643: if_icmpge -> 852
/*    */     //   646: aload #7
/*    */     //   648: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   651: ifeq -> 672
/*    */     //   654: aload #7
/*    */     //   656: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   659: astore #25
/*    */     //   661: aload #25
/*    */     //   663: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   666: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   669: goto -> 675
/*    */     //   672: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   675: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   678: dload #18
/*    */     //   680: invokestatic round : (D)J
/*    */     //   683: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   688: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   691: ldc ''
/*    */     //   693: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   696: ifne -> 752
/*    */     //   699: aload #7
/*    */     //   701: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   704: ifeq -> 725
/*    */     //   707: aload #7
/*    */     //   709: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   712: astore #26
/*    */     //   714: aload #26
/*    */     //   716: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   719: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   722: goto -> 728
/*    */     //   725: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   728: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   731: dload #18
/*    */     //   733: invokestatic round : (D)J
/*    */     //   736: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   741: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   744: aload #9
/*    */     //   746: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   749: ifeq -> 840
/*    */     //   752: aload #7
/*    */     //   754: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   757: ifeq -> 778
/*    */     //   760: aload #7
/*    */     //   762: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   765: astore #27
/*    */     //   767: aload #27
/*    */     //   769: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   772: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   775: goto -> 781
/*    */     //   778: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   781: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   784: dload #18
/*    */     //   786: invokestatic round : (D)J
/*    */     //   789: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   794: aload #9
/*    */     //   796: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   799: aload #7
/*    */     //   801: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   804: ifeq -> 825
/*    */     //   807: aload #7
/*    */     //   809: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   812: astore #27
/*    */     //   814: aload #27
/*    */     //   816: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   819: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   822: goto -> 828
/*    */     //   825: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   828: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   831: aload #9
/*    */     //   833: dconst_1
/*    */     //   834: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   837: goto -> 852
/*    */     //   840: dload #18
/*    */     //   842: dconst_1
/*    */     //   843: dadd
/*    */     //   844: dstore #18
/*    */     //   846: iinc #24, 1
/*    */     //   849: goto -> 638
/*    */     //   852: aload #7
/*    */     //   854: instanceof net/minecraft/world/entity/player/Player
/*    */     //   857: ifeq -> 895
/*    */     //   860: aload #7
/*    */     //   862: checkcast net/minecraft/world/entity/player/Player
/*    */     //   865: astore #24
/*    */     //   867: aload #24
/*    */     //   869: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   872: invokevirtual m_5776_ : ()Z
/*    */     //   875: ifne -> 895
/*    */     //   878: aload #24
/*    */     //   880: ldc 'jujutsu.message.adaptation_start'
/*    */     //   882: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   885: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   888: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   891: iconst_0
/*    */     //   892: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
/*    */     //   895: iload #12
/*    */     //   897: ifeq -> 1359
/*    */     //   900: dload #14
/*    */     //   902: dconst_1
/*    */     //   903: ldc2_w 0.333
/*    */     //   906: aload #8
/*    */     //   908: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   911: ifeq -> 978
/*    */     //   914: aload #8
/*    */     //   916: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   919: astore #21
/*    */     //   921: aload #21
/*    */     //   923: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   926: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   929: ifeq -> 978
/*    */     //   932: aload #8
/*    */     //   934: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   937: ifeq -> 972
/*    */     //   940: aload #8
/*    */     //   942: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   945: astore #20
/*    */     //   947: aload #20
/*    */     //   949: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   952: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   955: ifeq -> 972
/*    */     //   958: aload #20
/*    */     //   960: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   963: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   966: invokevirtual m_19564_ : ()I
/*    */     //   969: goto -> 973
/*    */     //   972: iconst_0
/*    */     //   973: iconst_1
/*    */     //   974: iadd
/*    */     //   975: goto -> 979
/*    */     //   978: iconst_0
/*    */     //   979: i2d
/*    */     //   980: dmul
/*    */     //   981: dadd
/*    */     //   982: dmul
/*    */     //   983: dstore #14
/*    */     //   985: aload #7
/*    */     //   987: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   990: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   993: new net/minecraft/resources/ResourceLocation
/*    */     //   996: dup
/*    */     //   997: ldc_w 'forge:ranged_ammo'
/*    */     //   1000: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1003: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   1006: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   1009: ifeq -> 1020
/*    */     //   1012: dload #14
/*    */     //   1014: ldc2_w 2.5
/*    */     //   1017: dmul
/*    */     //   1018: dstore #14
/*    */     //   1020: aload #8
/*    */     //   1022: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1025: ldc_w 'ignore'
/*    */     //   1028: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   1031: istore #11
/*    */     //   1033: aload #7
/*    */     //   1035: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1038: ldc_w 'Damage'
/*    */     //   1041: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1044: dstore #16
/*    */     //   1046: aload #7
/*    */     //   1048: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1051: ifeq -> 1076
/*    */     //   1054: aload #7
/*    */     //   1056: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1059: astore #20
/*    */     //   1061: aload #20
/*    */     //   1063: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1066: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1069: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1072: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1075: pop
/*    */     //   1076: aload #8
/*    */     //   1078: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1081: ldc_w 'ignore'
/*    */     //   1084: iconst_1
/*    */     //   1085: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1088: aload #7
/*    */     //   1090: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1093: ldc_w 'Damage'
/*    */     //   1096: dconst_0
/*    */     //   1097: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1100: aload #7
/*    */     //   1102: new net/minecraft/world/damagesource/DamageSource
/*    */     //   1105: dup
/*    */     //   1106: aload_0
/*    */     //   1107: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
/*    */     //   1112: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1115: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
/*    */     //   1120: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1123: new net/minecraft/resources/ResourceLocation
/*    */     //   1126: dup
/*    */     //   1127: ldc_w 'jujutsucraft:damage_curse'
/*    */     //   1130: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1133: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   1136: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
/*    */     //   1141: aload #8
/*    */     //   1143: invokespecial <init> : (Lnet/minecraft/core/Holder;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1146: dload #14
/*    */     //   1148: d2f
/*    */     //   1149: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
/*    */     //   1152: pop
/*    */     //   1153: aload #8
/*    */     //   1155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1158: ldc_w 'ignore'
/*    */     //   1161: iload #11
/*    */     //   1163: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1166: aload #7
/*    */     //   1168: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1171: ldc_w 'Damage'
/*    */     //   1174: dload #16
/*    */     //   1176: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1179: aload #7
/*    */     //   1181: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1184: ifeq -> 1359
/*    */     //   1187: aload #7
/*    */     //   1189: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   1192: aconst_null
/*    */     //   1193: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   1196: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1199: dup
/*    */     //   1200: invokespecial <init> : ()V
/*    */     //   1203: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   1206: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1209: getfield PlayerCurseTechnique : D
/*    */     //   1212: ldc2_w 5.0
/*    */     //   1215: dcmpl
/*    */     //   1216: ifeq -> 1251
/*    */     //   1219: aload #7
/*    */     //   1221: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   1224: aconst_null
/*    */     //   1225: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   1228: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1231: dup
/*    */     //   1232: invokespecial <init> : ()V
/*    */     //   1235: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   1238: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1241: getfield PlayerCurseTechnique2 : D
/*    */     //   1244: ldc2_w 5.0
/*    */     //   1247: dcmpl
/*    */     //   1248: ifne -> 1359
/*    */     //   1251: aload #7
/*    */     //   1253: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   1256: ifeq -> 1359
/*    */     //   1259: aload #7
/*    */     //   1261: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   1264: astore #20
/*    */     //   1266: aload #20
/*    */     //   1268: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   1271: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   1274: new net/minecraft/resources/ResourceLocation
/*    */     //   1277: dup
/*    */     //   1278: ldc_w 'jujutsucraft:skill_copy_dhruv_lakdawalla'
/*    */     //   1281: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1284: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   1287: astore #21
/*    */     //   1289: aload #20
/*    */     //   1291: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   1294: aload #21
/*    */     //   1296: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1299: astore #22
/*    */     //   1301: aload #22
/*    */     //   1303: invokevirtual m_8193_ : ()Z
/*    */     //   1306: ifne -> 1359
/*    */     //   1309: aload #22
/*    */     //   1311: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
/*    */     //   1314: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   1319: astore #23
/*    */     //   1321: aload #23
/*    */     //   1323: invokeinterface hasNext : ()Z
/*    */     //   1328: ifeq -> 1359
/*    */     //   1331: aload #23
/*    */     //   1333: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   1338: checkcast java/lang/String
/*    */     //   1341: astore #24
/*    */     //   1343: aload #20
/*    */     //   1345: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   1348: aload #21
/*    */     //   1350: aload #24
/*    */     //   1352: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
/*    */     //   1355: pop
/*    */     //   1356: goto -> 1321
/*    */     //   1359: aload #8
/*    */     //   1361: invokevirtual m_6084_ : ()Z
/*    */     //   1364: ifne -> 1440
/*    */     //   1367: aload_0
/*    */     //   1368: dload_1
/*    */     //   1369: dload_3
/*    */     //   1370: dload #5
/*    */     //   1372: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDD)V
/*    */     //   1375: goto -> 1440
/*    */     //   1378: aload_0
/*    */     //   1379: dload_1
/*    */     //   1380: dload_3
/*    */     //   1381: dload #5
/*    */     //   1383: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDD)V
/*    */     //   1386: goto -> 1440
/*    */     //   1389: aload #7
/*    */     //   1391: new net/minecraft/world/damagesource/DamageSource
/*    */     //   1394: dup
/*    */     //   1395: aload_0
/*    */     //   1396: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
/*    */     //   1401: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1404: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
/*    */     //   1409: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1412: new net/minecraft/resources/ResourceLocation
/*    */     //   1415: dup
/*    */     //   1416: ldc_w 'jujutsucraft:damage_curse'
/*    */     //   1419: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1422: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   1425: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
/*    */     //   1430: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
/*    */     //   1433: dload #14
/*    */     //   1435: d2f
/*    */     //   1436: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
/*    */     //   1439: pop
/*    */     //   1440: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #30	-> 0
/*    */     //   #31	-> 5
/*    */     //   #32	-> 6
/*    */     //   #33	-> 9
/*    */     //   #34	-> 13
/*    */     //   #35	-> 18
/*    */     //   #36	-> 21
/*    */     //   #37	-> 24
/*    */     //   #38	-> 27
/*    */     //   #39	-> 30
/*    */     //   #40	-> 33
/*    */     //   #41	-> 36
/*    */     //   #48	-> 49
/*    */     //   #41	-> 57
/*    */     //   #49	-> 62
/*    */     //   #50	-> 67
/*    */     //   #57	-> 79
/*    */     //   #58	-> 93
/*    */     //   #59	-> 101
/*    */     //   #60	-> 104
/*    */     //   #61	-> 111
/*    */     //   #63	-> 114
/*    */     //   #64	-> 129
/*    */     //   #65	-> 153
/*    */     //   #68	-> 156
/*    */     //   #69	-> 198
/*    */     //   #71	-> 201
/*    */     //   #72	-> 221
/*    */     //   #73	-> 242
/*    */     //   #74	-> 263
/*    */     //   #78	-> 266
/*    */     //   #79	-> 271
/*    */     //   #80	-> 329
/*    */     //   #81	-> 370
/*    */     //   #82	-> 411
/*    */     //   #84	-> 419
/*    */     //   #83	-> 425
/*    */     //   #84	-> 457
/*    */     //   #85	-> 491
/*    */     //   #86	-> 498
/*    */     //   #87	-> 501
/*    */     //   #88	-> 505
/*    */     //   #89	-> 512
/*    */     //   #90	-> 516
/*    */     //   #91	-> 558
/*    */     //   #92	-> 564
/*    */     //   #93	-> 613
/*    */     //   #94	-> 617
/*    */     //   #95	-> 620
/*    */     //   #98	-> 628
/*    */     //   #99	-> 635
/*    */     //   #100	-> 646
/*    */     //   #101	-> 699
/*    */     //   #102	-> 752
/*    */     //   #103	-> 799
/*    */     //   #104	-> 837
/*    */     //   #106	-> 840
/*    */     //   #99	-> 846
/*    */     //   #108	-> 852
/*    */     //   #109	-> 878
/*    */     //   #114	-> 895
/*    */     //   #115	-> 900
/*    */     //   #116	-> 932
/*    */     //   #117	-> 978
/*    */     //   #118	-> 985
/*    */     //   #119	-> 1012
/*    */     //   #121	-> 1020
/*    */     //   #122	-> 1033
/*    */     //   #123	-> 1046
/*    */     //   #124	-> 1061
/*    */     //   #125	-> 1076
/*    */     //   #126	-> 1088
/*    */     //   #127	-> 1100
/*    */     //   #129	-> 1153
/*    */     //   #130	-> 1166
/*    */     //   #131	-> 1179
/*    */     //   #132	-> 1187
/*    */     //   #133	-> 1225
/*    */     //   #134	-> 1251
/*    */     //   #135	-> 1266
/*    */     //   #136	-> 1289
/*    */     //   #137	-> 1301
/*    */     //   #138	-> 1309
/*    */     //   #139	-> 1343
/*    */     //   #145	-> 1359
/*    */     //   #146	-> 1367
/*    */     //   #149	-> 1378
/*    */     //   #152	-> 1389
/*    */     //   #154	-> 1440
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   306	11	21	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   286	43	20	_plrCldCheck18	Lnet/minecraft/world/entity/player/Player;
/*    */     //   344	11	22	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   385	11	23	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   531	11	24	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   579	11	25	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   661	11	25	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   714	11	26	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   767	11	27	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   814	11	27	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   638	214	24	index0	I
/*    */     //   867	28	24	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   947	25	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   921	57	21	_livEnt39	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1061	15	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1343	13	24	criteria	Ljava/lang/String;
/*    */     //   1289	70	21	_adv	Lnet/minecraft/advancements/Advancement;
/*    */     //   1301	58	22	_ap	Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1266	93	20	_player	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   0	1441	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	1441	1	x	D
/*    */     //   0	1441	3	y	D
/*    */     //   0	1441	5	z	D
/*    */     //   0	1441	7	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   9	1432	8	owner_entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   13	1428	9	STR1	Ljava/lang/String;
/*    */     //   18	1423	10	item_A	Lnet/minecraft/world/item/ItemStack;
/*    */     //   21	1420	11	old_ignore	Z
/*    */     //   24	1417	12	logic_attack	Z
/*    */     //   27	1414	13	mahorage	Z
/*    */     //   30	1411	14	Damage	D
/*    */     //   33	1408	16	old_damage	D
/*    */     //   36	1405	18	NUM1	D
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DomainEntityCollidesInTheBlockProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */