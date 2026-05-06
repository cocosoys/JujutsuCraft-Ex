/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.level.GameType;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class AITornadeProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload #7
/*     */     //   2: ifnonnull -> 6
/*     */     //   5: return
/*     */     //   6: aconst_null
/*     */     //   7: astore #8
/*     */     //   9: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   12: astore #9
/*     */     //   14: iconst_0
/*     */     //   15: istore #10
/*     */     //   17: iconst_0
/*     */     //   18: istore #11
/*     */     //   20: iconst_0
/*     */     //   21: istore #12
/*     */     //   23: dconst_0
/*     */     //   24: dstore #13
/*     */     //   26: dconst_0
/*     */     //   27: dstore #15
/*     */     //   29: dconst_0
/*     */     //   30: dstore #17
/*     */     //   32: dconst_0
/*     */     //   33: dstore #19
/*     */     //   35: dconst_0
/*     */     //   36: dstore #21
/*     */     //   38: dconst_0
/*     */     //   39: dstore #23
/*     */     //   41: dconst_0
/*     */     //   42: dstore #25
/*     */     //   44: dconst_0
/*     */     //   45: dstore #27
/*     */     //   47: dconst_0
/*     */     //   48: dstore #29
/*     */     //   50: dconst_0
/*     */     //   51: dstore #31
/*     */     //   53: dconst_0
/*     */     //   54: dstore #33
/*     */     //   56: dconst_0
/*     */     //   57: dstore #35
/*     */     //   59: dconst_0
/*     */     //   60: dstore #37
/*     */     //   62: dconst_0
/*     */     //   63: dstore #39
/*     */     //   65: aload #7
/*     */     //   67: instanceof net/mcreator/jujutsucraft/entity/EntityTornadoEntity
/*     */     //   70: ifeq -> 133
/*     */     //   73: aload #7
/*     */     //   75: checkcast net/mcreator/jujutsucraft/entity/EntityTornadoEntity
/*     */     //   78: astore #41
/*     */     //   80: aload #41
/*     */     //   82: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*     */     //   85: getstatic net/mcreator/jujutsucraft/entity/EntityTornadoEntity.DATA_blue : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*     */     //   88: aload #7
/*     */     //   90: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   93: ldc 'skill'
/*     */     //   95: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   98: ldc2_w 3600.0
/*     */     //   101: dcmpl
/*     */     //   102: iflt -> 126
/*     */     //   105: aload #7
/*     */     //   107: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   110: ldc 'skill'
/*     */     //   112: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   115: ldc2_w 3700.0
/*     */     //   118: dcmpg
/*     */     //   119: ifge -> 126
/*     */     //   122: iconst_1
/*     */     //   123: goto -> 127
/*     */     //   126: iconst_0
/*     */     //   127: invokestatic valueOf : (Z)Ljava/lang/Boolean;
/*     */     //   130: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
/*     */     //   133: dconst_1
/*     */     //   134: aload #7
/*     */     //   136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   139: ldc 'cnt6'
/*     */     //   141: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   144: ldc2_w 0.1
/*     */     //   147: dmul
/*     */     //   148: dadd
/*     */     //   149: dstore #15
/*     */     //   151: aload #7
/*     */     //   153: instanceof net/mcreator/jujutsucraft/entity/EntityTornadoEntity
/*     */     //   156: ifeq -> 1556
/*     */     //   159: aload #7
/*     */     //   161: checkcast net/mcreator/jujutsucraft/entity/EntityTornadoEntity
/*     */     //   164: astore #41
/*     */     //   166: aload #41
/*     */     //   168: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*     */     //   171: getstatic net/mcreator/jujutsucraft/entity/EntityTornadoEntity.DATA_blue : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*     */     //   174: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*     */     //   177: checkcast java/lang/Boolean
/*     */     //   180: invokevirtual booleanValue : ()Z
/*     */     //   183: ifeq -> 1556
/*     */     //   186: aload #7
/*     */     //   188: instanceof net/mcreator/jujutsucraft/entity/EntityTornadoEntity
/*     */     //   191: ifeq -> 208
/*     */     //   194: aload #7
/*     */     //   196: checkcast net/mcreator/jujutsucraft/entity/EntityTornadoEntity
/*     */     //   199: astore #42
/*     */     //   201: aload #42
/*     */     //   203: ldc 'tornado_blue'
/*     */     //   205: invokevirtual setTexture : (Ljava/lang/String;)V
/*     */     //   208: aload #7
/*     */     //   210: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   213: ldc 'cnt2'
/*     */     //   215: aload #7
/*     */     //   217: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   220: ldc 'cnt2'
/*     */     //   222: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   225: dconst_1
/*     */     //   226: dadd
/*     */     //   227: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   230: aload #7
/*     */     //   232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   235: ldc 'cnt2'
/*     */     //   237: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   240: ldc2_w 60.0
/*     */     //   243: dcmpl
/*     */     //   244: ifle -> 263
/*     */     //   247: aload #7
/*     */     //   249: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   252: invokevirtual m_5776_ : ()Z
/*     */     //   255: ifne -> 263
/*     */     //   258: aload #7
/*     */     //   260: invokevirtual m_146870_ : ()V
/*     */     //   263: aload #7
/*     */     //   265: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   268: ifeq -> 318
/*     */     //   271: aload #7
/*     */     //   273: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   276: astore #42
/*     */     //   278: aload #42
/*     */     //   280: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   283: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   286: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   289: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   292: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   295: ifeq -> 318
/*     */     //   298: aload #42
/*     */     //   300: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   303: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   306: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   309: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   312: invokevirtual m_22115_ : ()D
/*     */     //   315: goto -> 319
/*     */     //   318: dconst_0
/*     */     //   319: ldc2_w 6.0
/*     */     //   322: aload #7
/*     */     //   324: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   327: ldc 'cnt6'
/*     */     //   329: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   332: dadd
/*     */     //   333: dcmpg
/*     */     //   334: ifge -> 469
/*     */     //   337: aload #7
/*     */     //   339: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   342: ifeq -> 469
/*     */     //   345: aload #7
/*     */     //   347: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   350: astore #43
/*     */     //   352: aload #43
/*     */     //   354: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   357: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   360: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   363: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   366: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   369: ifeq -> 469
/*     */     //   372: aload #43
/*     */     //   374: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   377: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   380: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   383: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   386: aload #7
/*     */     //   388: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   391: ifeq -> 441
/*     */     //   394: aload #7
/*     */     //   396: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   399: astore #44
/*     */     //   401: aload #44
/*     */     //   403: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   406: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   409: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   412: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   415: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   418: ifeq -> 441
/*     */     //   421: aload #44
/*     */     //   423: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   426: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   429: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   432: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   435: invokevirtual m_22115_ : ()D
/*     */     //   438: goto -> 442
/*     */     //   441: dconst_0
/*     */     //   442: ldc2_w 0.2
/*     */     //   445: dload #15
/*     */     //   447: dmul
/*     */     //   448: dadd
/*     */     //   449: ldc2_w 6.0
/*     */     //   452: aload #7
/*     */     //   454: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   457: ldc 'cnt6'
/*     */     //   459: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   462: dadd
/*     */     //   463: invokestatic min : (DD)D
/*     */     //   466: invokevirtual m_22100_ : (D)V
/*     */     //   469: aload #7
/*     */     //   471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   474: ldc 'BlockRange'
/*     */     //   476: fconst_2
/*     */     //   477: fconst_2
/*     */     //   478: aload #7
/*     */     //   480: invokevirtual m_20205_ : ()F
/*     */     //   483: fmul
/*     */     //   484: fadd
/*     */     //   485: f2d
/*     */     //   486: ldc2_w 0.5
/*     */     //   489: dmul
/*     */     //   490: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   493: aload #7
/*     */     //   495: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   498: ldc 'BlockDamage'
/*     */     //   500: ldc2_w 0.2
/*     */     //   503: dload #15
/*     */     //   505: dmul
/*     */     //   506: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   509: aload_0
/*     */     //   510: dload_1
/*     */     //   511: aload #7
/*     */     //   513: invokevirtual m_20186_ : ()D
/*     */     //   516: aload #7
/*     */     //   518: invokevirtual m_20206_ : ()F
/*     */     //   521: f2d
/*     */     //   522: ldc2_w 0.5
/*     */     //   525: dmul
/*     */     //   526: dadd
/*     */     //   527: dload #5
/*     */     //   529: aload #7
/*     */     //   531: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   534: aload_0
/*     */     //   535: aload #7
/*     */     //   537: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   540: dconst_1
/*     */     //   541: dstore #21
/*     */     //   543: iconst_0
/*     */     //   544: istore #10
/*     */     //   546: iconst_0
/*     */     //   547: istore #42
/*     */     //   549: iload #42
/*     */     //   551: iconst_5
/*     */     //   552: if_icmpge -> 1510
/*     */     //   555: aload #7
/*     */     //   557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   560: ldc 'Range'
/*     */     //   562: ldc2_w 30.0
/*     */     //   565: dload #21
/*     */     //   567: dmul
/*     */     //   568: dload #15
/*     */     //   570: dmul
/*     */     //   571: ldc2_w 50.0
/*     */     //   574: invokestatic min : (DD)D
/*     */     //   577: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   580: aload #7
/*     */     //   582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   585: ldc 'knockback'
/*     */     //   587: ldc2_w -2.5
/*     */     //   590: ldc2_w 1.2
/*     */     //   593: dload #21
/*     */     //   595: dsub
/*     */     //   596: dmul
/*     */     //   597: dload #15
/*     */     //   599: dmul
/*     */     //   600: ldc2_w -5.0
/*     */     //   603: invokestatic max : (DD)D
/*     */     //   606: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   609: new net/minecraft/world/phys/Vec3
/*     */     //   612: dup
/*     */     //   613: dload_1
/*     */     //   614: aload #7
/*     */     //   616: invokevirtual m_20186_ : ()D
/*     */     //   619: aload #7
/*     */     //   621: invokevirtual m_20206_ : ()F
/*     */     //   624: f2d
/*     */     //   625: ldc2_w 0.5
/*     */     //   628: dmul
/*     */     //   629: dadd
/*     */     //   630: dload #5
/*     */     //   632: invokespecial <init> : (DDD)V
/*     */     //   635: astore #43
/*     */     //   637: aload_0
/*     */     //   638: ldc net/minecraft/world/entity/Entity
/*     */     //   640: new net/minecraft/world/phys/AABB
/*     */     //   643: dup
/*     */     //   644: aload #43
/*     */     //   646: aload #43
/*     */     //   648: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   651: aload #7
/*     */     //   653: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   656: ldc 'Range'
/*     */     //   658: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   661: ldc2_w 2.0
/*     */     //   664: ddiv
/*     */     //   665: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*     */     //   668: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   673: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   678: astore #44
/*     */     //   680: aload #44
/*     */     //   682: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   687: astore #45
/*     */     //   689: aload #45
/*     */     //   691: invokeinterface hasNext : ()Z
/*     */     //   696: ifeq -> 1485
/*     */     //   699: aload #45
/*     */     //   701: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   706: checkcast net/minecraft/world/entity/Entity
/*     */     //   709: astore #46
/*     */     //   711: aload #7
/*     */     //   713: aload #46
/*     */     //   715: if_acmpeq -> 1482
/*     */     //   718: iconst_1
/*     */     //   719: istore #11
/*     */     //   721: aload #46
/*     */     //   723: instanceof net/minecraft/world/entity/player/Player
/*     */     //   726: ifeq -> 796
/*     */     //   729: aload #46
/*     */     //   731: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   734: aconst_null
/*     */     //   735: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   738: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   741: dup
/*     */     //   742: invokespecial <init> : ()V
/*     */     //   745: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   748: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   751: getfield PlayerCurseTechnique : D
/*     */     //   754: ldc2_w 16.0
/*     */     //   757: dcmpl
/*     */     //   758: ifeq -> 804
/*     */     //   761: aload #46
/*     */     //   763: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   766: aconst_null
/*     */     //   767: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   770: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   773: dup
/*     */     //   774: invokespecial <init> : ()V
/*     */     //   777: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   780: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   783: getfield PlayerCurseTechnique2 : D
/*     */     //   786: ldc2_w 16.0
/*     */     //   789: dcmpl
/*     */     //   790: ifne -> 933
/*     */     //   793: goto -> 804
/*     */     //   796: aload #46
/*     */     //   798: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
/*     */     //   801: ifeq -> 933
/*     */     //   804: aload #46
/*     */     //   806: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   809: ifeq -> 830
/*     */     //   812: aload #46
/*     */     //   814: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   817: astore #47
/*     */     //   819: aload #47
/*     */     //   821: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   824: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   827: goto -> 833
/*     */     //   830: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   833: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   836: astore #9
/*     */     //   838: aload #46
/*     */     //   840: instanceof net/minecraft/world/entity/player/Player
/*     */     //   843: ifeq -> 869
/*     */     //   846: aload #46
/*     */     //   848: checkcast net/minecraft/world/entity/player/Player
/*     */     //   851: astore #47
/*     */     //   853: aload #47
/*     */     //   855: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
/*     */     //   858: aload #9
/*     */     //   860: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   863: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
/*     */     //   866: ifne -> 933
/*     */     //   869: aload #9
/*     */     //   871: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   874: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   877: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   880: if_acmpeq -> 897
/*     */     //   883: aload #9
/*     */     //   885: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   888: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   891: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   894: if_acmpne -> 933
/*     */     //   897: aload #9
/*     */     //   899: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   902: aload #7
/*     */     //   904: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   907: ldc 'skill'
/*     */     //   909: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   912: invokestatic round : (D)J
/*     */     //   915: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*     */     //   920: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   923: ldc2_w 100.0
/*     */     //   926: dcmpl
/*     */     //   927: iflt -> 933
/*     */     //   930: iconst_0
/*     */     //   931: istore #11
/*     */     //   933: iload #11
/*     */     //   935: ifeq -> 1482
/*     */     //   938: aload #46
/*     */     //   940: instanceof net/minecraft/world/entity/player/Player
/*     */     //   943: istore #12
/*     */     //   945: aload #46
/*     */     //   947: invokevirtual m_20185_ : ()D
/*     */     //   950: aload #7
/*     */     //   952: invokevirtual m_20185_ : ()D
/*     */     //   955: dsub
/*     */     //   956: dstore #13
/*     */     //   958: aload #46
/*     */     //   960: invokevirtual m_20186_ : ()D
/*     */     //   963: aload #7
/*     */     //   965: invokevirtual m_20186_ : ()D
/*     */     //   968: dsub
/*     */     //   969: dstore #23
/*     */     //   971: aload #46
/*     */     //   973: invokevirtual m_20189_ : ()D
/*     */     //   976: aload #7
/*     */     //   978: invokevirtual m_20189_ : ()D
/*     */     //   981: dsub
/*     */     //   982: dstore #17
/*     */     //   984: dload #13
/*     */     //   986: ldc2_w 2.0
/*     */     //   989: invokestatic pow : (DD)D
/*     */     //   992: dload #23
/*     */     //   994: ldc2_w 2.0
/*     */     //   997: invokestatic pow : (DD)D
/*     */     //   1000: dadd
/*     */     //   1001: dload #17
/*     */     //   1003: ldc2_w 2.0
/*     */     //   1006: invokestatic pow : (DD)D
/*     */     //   1009: dadd
/*     */     //   1010: invokestatic sqrt : (D)D
/*     */     //   1013: dstore #25
/*     */     //   1015: dload #25
/*     */     //   1017: aload #7
/*     */     //   1019: invokevirtual m_20205_ : ()F
/*     */     //   1022: fconst_1
/*     */     //   1023: invokestatic max : (FF)F
/*     */     //   1026: f2d
/*     */     //   1027: dcmpg
/*     */     //   1028: ifge -> 1060
/*     */     //   1031: aload #7
/*     */     //   1033: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1036: ldc_w 'NameRanged_ranged'
/*     */     //   1039: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1042: aload #46
/*     */     //   1044: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1047: ldc_w 'NameRanged'
/*     */     //   1050: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1053: dcmpl
/*     */     //   1054: ifeq -> 1060
/*     */     //   1057: goto -> 689
/*     */     //   1060: dload #13
/*     */     //   1062: dload #25
/*     */     //   1064: ddiv
/*     */     //   1065: aload #7
/*     */     //   1067: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1070: ldc 'knockback'
/*     */     //   1072: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1075: dmul
/*     */     //   1076: dstore #13
/*     */     //   1078: dload #23
/*     */     //   1080: dload #25
/*     */     //   1082: ddiv
/*     */     //   1083: aload #7
/*     */     //   1085: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1088: ldc 'knockback'
/*     */     //   1090: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1093: dmul
/*     */     //   1094: dstore #23
/*     */     //   1096: dload #17
/*     */     //   1098: dload #25
/*     */     //   1100: ddiv
/*     */     //   1101: aload #7
/*     */     //   1103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1106: ldc 'knockback'
/*     */     //   1108: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1111: dmul
/*     */     //   1112: dstore #17
/*     */     //   1114: dload #13
/*     */     //   1116: ldc2_w 1.1
/*     */     //   1119: dmul
/*     */     //   1120: aload #46
/*     */     //   1122: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1125: invokevirtual m_7096_ : ()D
/*     */     //   1128: dcmpg
/*     */     //   1129: iflt -> 1150
/*     */     //   1132: dload #13
/*     */     //   1134: ldc2_w 0.9
/*     */     //   1137: dmul
/*     */     //   1138: aload #46
/*     */     //   1140: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1143: invokevirtual m_7096_ : ()D
/*     */     //   1146: dcmpl
/*     */     //   1147: ifle -> 1170
/*     */     //   1150: aload #46
/*     */     //   1152: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1155: invokevirtual m_7096_ : ()D
/*     */     //   1158: dload #13
/*     */     //   1160: ldc2_w 0.05
/*     */     //   1163: dmul
/*     */     //   1164: dadd
/*     */     //   1165: dstore #13
/*     */     //   1167: goto -> 1180
/*     */     //   1170: aload #46
/*     */     //   1172: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1175: invokevirtual m_7096_ : ()D
/*     */     //   1178: dstore #13
/*     */     //   1180: dload #23
/*     */     //   1182: ldc2_w 1.1
/*     */     //   1185: dmul
/*     */     //   1186: aload #46
/*     */     //   1188: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1191: invokevirtual m_7098_ : ()D
/*     */     //   1194: dcmpg
/*     */     //   1195: iflt -> 1216
/*     */     //   1198: dload #23
/*     */     //   1200: ldc2_w 0.9
/*     */     //   1203: dmul
/*     */     //   1204: aload #46
/*     */     //   1206: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1209: invokevirtual m_7098_ : ()D
/*     */     //   1212: dcmpl
/*     */     //   1213: ifle -> 1236
/*     */     //   1216: aload #46
/*     */     //   1218: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1221: invokevirtual m_7098_ : ()D
/*     */     //   1224: dload #23
/*     */     //   1226: ldc2_w 0.05
/*     */     //   1229: dmul
/*     */     //   1230: dadd
/*     */     //   1231: dstore #23
/*     */     //   1233: goto -> 1246
/*     */     //   1236: aload #46
/*     */     //   1238: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1241: invokevirtual m_7098_ : ()D
/*     */     //   1244: dstore #23
/*     */     //   1246: dload #17
/*     */     //   1248: ldc2_w 1.1
/*     */     //   1251: dmul
/*     */     //   1252: aload #46
/*     */     //   1254: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1257: invokevirtual m_7094_ : ()D
/*     */     //   1260: dcmpg
/*     */     //   1261: iflt -> 1282
/*     */     //   1264: dload #17
/*     */     //   1266: ldc2_w 0.9
/*     */     //   1269: dmul
/*     */     //   1270: aload #46
/*     */     //   1272: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1275: invokevirtual m_7094_ : ()D
/*     */     //   1278: dcmpl
/*     */     //   1279: ifle -> 1302
/*     */     //   1282: aload #46
/*     */     //   1284: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1287: invokevirtual m_7094_ : ()D
/*     */     //   1290: dload #17
/*     */     //   1292: ldc2_w 0.05
/*     */     //   1295: dmul
/*     */     //   1296: dadd
/*     */     //   1297: dstore #17
/*     */     //   1299: goto -> 1312
/*     */     //   1302: aload #46
/*     */     //   1304: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1307: invokevirtual m_7094_ : ()D
/*     */     //   1310: dstore #17
/*     */     //   1312: aload #46
/*     */     //   1314: invokevirtual m_20096_ : ()Z
/*     */     //   1317: ifeq -> 1340
/*     */     //   1320: dload #23
/*     */     //   1322: ldc2_w 0.5
/*     */     //   1325: ldc2_w 1.2
/*     */     //   1328: dload #21
/*     */     //   1330: dsub
/*     */     //   1331: dmul
/*     */     //   1332: dload #15
/*     */     //   1334: dmul
/*     */     //   1335: invokestatic max : (DD)D
/*     */     //   1338: dstore #23
/*     */     //   1340: aload_0
/*     */     //   1341: aload #7
/*     */     //   1343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1346: ldc_w 'OWNER_UUID'
/*     */     //   1349: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1352: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*     */     //   1355: astore #8
/*     */     //   1357: iload #12
/*     */     //   1359: ifeq -> 1439
/*     */     //   1362: aload #8
/*     */     //   1364: aload #46
/*     */     //   1366: if_acmpne -> 1372
/*     */     //   1369: goto -> 1482
/*     */     //   1372: aload_0
/*     */     //   1373: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
/*     */     //   1378: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
/*     */     //   1383: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModGameRules.JUJUTSUPVP : Lnet/minecraft/world/level/GameRules$Key;
/*     */     //   1386: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
/*     */     //   1389: ifeq -> 1482
/*     */     //   1392: aload #46
/*     */     //   1394: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1397: ifeq -> 1421
/*     */     //   1400: aload #46
/*     */     //   1402: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1405: astore #47
/*     */     //   1407: aload #47
/*     */     //   1409: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
/*     */     //   1412: getfield f_35937_ : Z
/*     */     //   1415: ifeq -> 1421
/*     */     //   1418: goto -> 1482
/*     */     //   1421: new net/mcreator/jujutsucraft/procedures/AITornadeProcedure$1
/*     */     //   1424: dup
/*     */     //   1425: invokespecial <init> : ()V
/*     */     //   1428: aload #46
/*     */     //   1430: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1433: ifne -> 1482
/*     */     //   1436: goto -> 1465
/*     */     //   1439: aload #7
/*     */     //   1441: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1444: ldc_w 'NameRanged_ranged'
/*     */     //   1447: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1450: aload #46
/*     */     //   1452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1455: ldc_w 'NameRanged'
/*     */     //   1458: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1461: dcmpl
/*     */     //   1462: ifeq -> 1482
/*     */     //   1465: aload #46
/*     */     //   1467: dload #13
/*     */     //   1469: dload #23
/*     */     //   1471: ldc2_w 1.5
/*     */     //   1474: invokestatic min : (DD)D
/*     */     //   1477: dload #17
/*     */     //   1479: invokestatic execute : (Lnet/minecraft/world/entity/Entity;DDD)V
/*     */     //   1482: goto -> 689
/*     */     //   1485: aload #7
/*     */     //   1487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1490: ldc 'knockback'
/*     */     //   1492: dconst_0
/*     */     //   1493: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1496: dload #21
/*     */     //   1498: ldc2_w 0.75
/*     */     //   1501: dmul
/*     */     //   1502: dstore #21
/*     */     //   1504: iinc #42, 1
/*     */     //   1507: goto -> 549
/*     */     //   1510: aload #7
/*     */     //   1512: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1515: ldc_w 'Damage'
/*     */     //   1518: ldc2_w 11.0
/*     */     //   1521: dload #15
/*     */     //   1523: dmul
/*     */     //   1524: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1527: aload #7
/*     */     //   1529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1532: ldc 'knockback'
/*     */     //   1534: dconst_1
/*     */     //   1535: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1538: aload #7
/*     */     //   1540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1543: ldc_w 'y_knockback'
/*     */     //   1546: dconst_1
/*     */     //   1547: dload #15
/*     */     //   1549: dmul
/*     */     //   1550: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1553: goto -> 1967
/*     */     //   1556: aload #7
/*     */     //   1558: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1561: ldc 'cnt2'
/*     */     //   1563: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1566: dconst_0
/*     */     //   1567: dcmpl
/*     */     //   1568: ifne -> 1861
/*     */     //   1571: aload_0
/*     */     //   1572: aload #7
/*     */     //   1574: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1577: ifeq -> 1847
/*     */     //   1580: aload #7
/*     */     //   1582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1585: ldc_w 'NameRanged_ranged'
/*     */     //   1588: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1591: dconst_0
/*     */     //   1592: dcmpl
/*     */     //   1593: ifeq -> 1847
/*     */     //   1596: aload_0
/*     */     //   1597: aload #7
/*     */     //   1599: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1602: ldc_w 'OWNER_UUID'
/*     */     //   1605: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1608: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*     */     //   1611: astore #8
/*     */     //   1613: aload #7
/*     */     //   1615: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1618: ldc_w 'NameRanged_ranged'
/*     */     //   1621: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1624: aload #8
/*     */     //   1626: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1629: ldc_w 'NameRanged'
/*     */     //   1632: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1635: dcmpl
/*     */     //   1636: ifne -> 1809
/*     */     //   1639: aload #7
/*     */     //   1641: astore #42
/*     */     //   1643: aload #42
/*     */     //   1645: aload #8
/*     */     //   1647: invokevirtual m_20185_ : ()D
/*     */     //   1650: aload #8
/*     */     //   1652: invokevirtual m_20186_ : ()D
/*     */     //   1655: aload #7
/*     */     //   1657: invokevirtual m_20206_ : ()F
/*     */     //   1660: f2d
/*     */     //   1661: dsub
/*     */     //   1662: aload #8
/*     */     //   1664: invokevirtual m_20189_ : ()D
/*     */     //   1667: invokevirtual m_6021_ : (DDD)V
/*     */     //   1670: aload #42
/*     */     //   1672: instanceof net/minecraft/server/level/ServerPlayer
/*     */     //   1675: ifeq -> 1725
/*     */     //   1678: aload #42
/*     */     //   1680: checkcast net/minecraft/server/level/ServerPlayer
/*     */     //   1683: astore #43
/*     */     //   1685: aload #43
/*     */     //   1687: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
/*     */     //   1690: aload #8
/*     */     //   1692: invokevirtual m_20185_ : ()D
/*     */     //   1695: aload #8
/*     */     //   1697: invokevirtual m_20186_ : ()D
/*     */     //   1700: aload #7
/*     */     //   1702: invokevirtual m_20206_ : ()F
/*     */     //   1705: f2d
/*     */     //   1706: dsub
/*     */     //   1707: aload #8
/*     */     //   1709: invokevirtual m_20189_ : ()D
/*     */     //   1712: aload #42
/*     */     //   1714: invokevirtual m_146908_ : ()F
/*     */     //   1717: aload #42
/*     */     //   1719: invokevirtual m_146909_ : ()F
/*     */     //   1722: invokevirtual m_9774_ : (DDDFF)V
/*     */     //   1725: aload #7
/*     */     //   1727: new net/minecraft/world/phys/Vec3
/*     */     //   1730: dup
/*     */     //   1731: aload #8
/*     */     //   1733: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1736: invokevirtual m_7096_ : ()D
/*     */     //   1739: aload #8
/*     */     //   1741: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1744: invokevirtual m_7098_ : ()D
/*     */     //   1747: aload #8
/*     */     //   1749: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1752: invokevirtual m_7094_ : ()D
/*     */     //   1755: invokespecial <init> : (DDD)V
/*     */     //   1758: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   1761: aload #8
/*     */     //   1763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1766: ldc 'skill'
/*     */     //   1768: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1771: dconst_0
/*     */     //   1772: dcmpg
/*     */     //   1773: ifgt -> 1787
/*     */     //   1776: aload #7
/*     */     //   1778: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1781: ldc 'cnt2'
/*     */     //   1783: dconst_1
/*     */     //   1784: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1787: aload #7
/*     */     //   1789: invokevirtual m_6084_ : ()Z
/*     */     //   1792: ifne -> 1820
/*     */     //   1795: aload #8
/*     */     //   1797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1800: ldc 'skill'
/*     */     //   1802: dconst_0
/*     */     //   1803: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1806: goto -> 1820
/*     */     //   1809: aload #7
/*     */     //   1811: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1814: ldc 'cnt2'
/*     */     //   1816: dconst_1
/*     */     //   1817: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1820: aload #8
/*     */     //   1822: invokevirtual m_6084_ : ()Z
/*     */     //   1825: ifne -> 1922
/*     */     //   1828: aload #7
/*     */     //   1830: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1833: invokevirtual m_5776_ : ()Z
/*     */     //   1836: ifne -> 1922
/*     */     //   1839: aload #7
/*     */     //   1841: invokevirtual m_146870_ : ()V
/*     */     //   1844: goto -> 1922
/*     */     //   1847: aload #7
/*     */     //   1849: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1852: ldc 'cnt2'
/*     */     //   1854: dconst_1
/*     */     //   1855: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1858: goto -> 1922
/*     */     //   1861: aload #7
/*     */     //   1863: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1866: ldc 'cnt2'
/*     */     //   1868: aload #7
/*     */     //   1870: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1873: ldc 'cnt2'
/*     */     //   1875: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1878: dconst_1
/*     */     //   1879: dadd
/*     */     //   1880: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1883: aload #7
/*     */     //   1885: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1888: ldc 'cnt2'
/*     */     //   1890: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1893: ldc2_w 25.0
/*     */     //   1896: dcmpl
/*     */     //   1897: ifle -> 1916
/*     */     //   1900: aload #7
/*     */     //   1902: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1905: invokevirtual m_5776_ : ()Z
/*     */     //   1908: ifne -> 1916
/*     */     //   1911: aload #7
/*     */     //   1913: invokevirtual m_146870_ : ()V
/*     */     //   1916: aload_0
/*     */     //   1917: aload #7
/*     */     //   1919: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1922: aload #7
/*     */     //   1924: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1927: ldc_w 'Damage'
/*     */     //   1930: ldc2_w 11.0
/*     */     //   1933: dload #15
/*     */     //   1935: dmul
/*     */     //   1936: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1939: aload #7
/*     */     //   1941: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1944: ldc 'knockback'
/*     */     //   1946: dconst_1
/*     */     //   1947: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1950: aload #7
/*     */     //   1952: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1955: ldc_w 'y_knockback'
/*     */     //   1958: ldc2_w 0.15
/*     */     //   1961: dload #15
/*     */     //   1963: dmul
/*     */     //   1964: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1967: aload #7
/*     */     //   1969: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1972: ldc 'Range'
/*     */     //   1974: fconst_2
/*     */     //   1975: fconst_2
/*     */     //   1976: aload #7
/*     */     //   1978: invokevirtual m_20205_ : ()F
/*     */     //   1981: fmul
/*     */     //   1982: fadd
/*     */     //   1983: f2d
/*     */     //   1984: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1987: aload_0
/*     */     //   1988: dload_1
/*     */     //   1989: aload #7
/*     */     //   1991: invokevirtual m_20186_ : ()D
/*     */     //   1994: aload #7
/*     */     //   1996: invokevirtual m_20206_ : ()F
/*     */     //   1999: f2d
/*     */     //   2000: ldc2_w 0.5
/*     */     //   2003: dmul
/*     */     //   2004: dadd
/*     */     //   2005: dload #5
/*     */     //   2007: aload #7
/*     */     //   2009: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   2012: aload_0
/*     */     //   2013: instanceof net/minecraft/world/level/Level
/*     */     //   2016: ifeq -> 2127
/*     */     //   2019: aload_0
/*     */     //   2020: checkcast net/minecraft/world/level/Level
/*     */     //   2023: astore #41
/*     */     //   2025: aload #41
/*     */     //   2027: invokevirtual m_5776_ : ()Z
/*     */     //   2030: ifne -> 2083
/*     */     //   2033: aload #41
/*     */     //   2035: aconst_null
/*     */     //   2036: dload_1
/*     */     //   2037: dload_3
/*     */     //   2038: dload #5
/*     */     //   2040: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   2043: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2046: new net/minecraft/resources/ResourceLocation
/*     */     //   2049: dup
/*     */     //   2050: ldc_w 'entity.player.attack.sweep'
/*     */     //   2053: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2056: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2061: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2064: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2067: ldc2_w 0.5
/*     */     //   2070: dload #15
/*     */     //   2072: dmul
/*     */     //   2073: d2f
/*     */     //   2074: ldc_w 0.7
/*     */     //   2077: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   2080: goto -> 2127
/*     */     //   2083: aload #41
/*     */     //   2085: dload_1
/*     */     //   2086: dload_3
/*     */     //   2087: dload #5
/*     */     //   2089: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2092: new net/minecraft/resources/ResourceLocation
/*     */     //   2095: dup
/*     */     //   2096: ldc_w 'entity.player.attack.sweep'
/*     */     //   2099: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2102: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2107: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2110: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2113: ldc2_w 0.5
/*     */     //   2116: dload #15
/*     */     //   2118: dmul
/*     */     //   2119: d2f
/*     */     //   2120: ldc_w 0.7
/*     */     //   2123: iconst_0
/*     */     //   2124: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   2127: iconst_0
/*     */     //   2128: istore #41
/*     */     //   2130: iload #41
/*     */     //   2132: ldc_w 4.0
/*     */     //   2135: aload #7
/*     */     //   2137: invokevirtual m_20206_ : ()F
/*     */     //   2140: fmul
/*     */     //   2141: f2i
/*     */     //   2142: if_icmpge -> 2447
/*     */     //   2145: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   2148: dconst_0
/*     */     //   2149: ldc2_w 360.0
/*     */     //   2152: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   2155: invokestatic toRadians : (D)D
/*     */     //   2158: dstore #37
/*     */     //   2160: aload #7
/*     */     //   2162: invokevirtual m_146909_ : ()F
/*     */     //   2165: f2d
/*     */     //   2166: invokestatic toRadians : (D)D
/*     */     //   2169: dstore #33
/*     */     //   2171: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   2174: ldc2_w 0.5
/*     */     //   2177: dconst_1
/*     */     //   2178: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   2181: dstore #27
/*     */     //   2183: aload #7
/*     */     //   2185: invokevirtual m_20185_ : ()D
/*     */     //   2188: dload #37
/*     */     //   2190: invokestatic cos : (D)D
/*     */     //   2193: dload #33
/*     */     //   2195: invokestatic cos : (D)D
/*     */     //   2198: dmul
/*     */     //   2199: dload #27
/*     */     //   2201: dmul
/*     */     //   2202: aload #7
/*     */     //   2204: invokevirtual m_20205_ : ()F
/*     */     //   2207: f2d
/*     */     //   2208: dmul
/*     */     //   2209: dadd
/*     */     //   2210: dstore #31
/*     */     //   2212: aload #7
/*     */     //   2214: invokevirtual m_20186_ : ()D
/*     */     //   2217: dload #33
/*     */     //   2219: invokestatic sin : (D)D
/*     */     //   2222: ldc2_w -1.0
/*     */     //   2225: dmul
/*     */     //   2226: dload #27
/*     */     //   2228: dmul
/*     */     //   2229: aload #7
/*     */     //   2231: invokevirtual m_20205_ : ()F
/*     */     //   2234: f2d
/*     */     //   2235: dmul
/*     */     //   2236: dadd
/*     */     //   2237: dstore #35
/*     */     //   2239: aload #7
/*     */     //   2241: invokevirtual m_20189_ : ()D
/*     */     //   2244: dload #37
/*     */     //   2246: invokestatic sin : (D)D
/*     */     //   2249: dload #33
/*     */     //   2251: invokestatic cos : (D)D
/*     */     //   2254: dmul
/*     */     //   2255: dload #27
/*     */     //   2257: dmul
/*     */     //   2258: aload #7
/*     */     //   2260: invokevirtual m_20205_ : ()F
/*     */     //   2263: f2d
/*     */     //   2264: dmul
/*     */     //   2265: dadd
/*     */     //   2266: dstore #19
/*     */     //   2268: dload #35
/*     */     //   2270: dload #27
/*     */     //   2272: ldc2_w 0.5
/*     */     //   2275: dsub
/*     */     //   2276: ldc2_w 2.0
/*     */     //   2279: dmul
/*     */     //   2280: aload #7
/*     */     //   2282: invokevirtual m_20206_ : ()F
/*     */     //   2285: f2d
/*     */     //   2286: dmul
/*     */     //   2287: dadd
/*     */     //   2288: dstore #35
/*     */     //   2290: aload_0
/*     */     //   2291: aload #7
/*     */     //   2293: invokevirtual m_20205_ : ()F
/*     */     //   2296: f2d
/*     */     //   2297: ldc2_w 0.25
/*     */     //   2300: dmul
/*     */     //   2301: dconst_1
/*     */     //   2302: dconst_0
/*     */     //   2303: dconst_1
/*     */     //   2304: dload #31
/*     */     //   2306: dload #31
/*     */     //   2308: dload #37
/*     */     //   2310: ldc2_w 90.0
/*     */     //   2313: invokestatic toRadians : (D)D
/*     */     //   2316: dadd
/*     */     //   2317: invokestatic cos : (D)D
/*     */     //   2320: dload #33
/*     */     //   2322: invokestatic cos : (D)D
/*     */     //   2325: dmul
/*     */     //   2326: dload #27
/*     */     //   2328: dmul
/*     */     //   2329: aload #7
/*     */     //   2331: invokevirtual m_20205_ : ()F
/*     */     //   2334: f2d
/*     */     //   2335: dmul
/*     */     //   2336: dadd
/*     */     //   2337: dload #35
/*     */     //   2339: dload #35
/*     */     //   2341: dload #33
/*     */     //   2343: invokestatic sin : (D)D
/*     */     //   2346: ldc2_w -1.0
/*     */     //   2349: dmul
/*     */     //   2350: dload #27
/*     */     //   2352: dmul
/*     */     //   2353: aload #7
/*     */     //   2355: invokevirtual m_20205_ : ()F
/*     */     //   2358: f2d
/*     */     //   2359: dmul
/*     */     //   2360: dadd
/*     */     //   2361: dload #19
/*     */     //   2363: dload #19
/*     */     //   2365: dload #37
/*     */     //   2367: ldc2_w 90.0
/*     */     //   2370: invokestatic toRadians : (D)D
/*     */     //   2373: dadd
/*     */     //   2374: invokestatic sin : (D)D
/*     */     //   2377: dload #33
/*     */     //   2379: invokestatic cos : (D)D
/*     */     //   2382: dmul
/*     */     //   2383: dload #27
/*     */     //   2385: dmul
/*     */     //   2386: aload #7
/*     */     //   2388: invokevirtual m_20205_ : ()F
/*     */     //   2391: f2d
/*     */     //   2392: dmul
/*     */     //   2393: dadd
/*     */     //   2394: aload #7
/*     */     //   2396: instanceof net/mcreator/jujutsucraft/entity/EntityTornadoEntity
/*     */     //   2399: ifeq -> 2435
/*     */     //   2402: aload #7
/*     */     //   2404: checkcast net/mcreator/jujutsucraft/entity/EntityTornadoEntity
/*     */     //   2407: astore #42
/*     */     //   2409: aload #42
/*     */     //   2411: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*     */     //   2414: getstatic net/mcreator/jujutsucraft/entity/EntityTornadoEntity.DATA_blue : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*     */     //   2417: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*     */     //   2420: checkcast java/lang/Boolean
/*     */     //   2423: invokevirtual booleanValue : ()Z
/*     */     //   2426: ifeq -> 2435
/*     */     //   2429: ldc_w 'minecraft:cloud'
/*     */     //   2432: goto -> 2438
/*     */     //   2435: ldc_w 'minecraft:squid_ink'
/*     */     //   2438: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
/*     */     //   2441: iinc #41, 1
/*     */     //   2444: goto -> 2130
/*     */     //   2447: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #34	-> 0
/*     */     //   #35	-> 5
/*     */     //   #36	-> 6
/*     */     //   #37	-> 9
/*     */     //   #38	-> 14
/*     */     //   #39	-> 17
/*     */     //   #40	-> 20
/*     */     //   #41	-> 23
/*     */     //   #42	-> 26
/*     */     //   #43	-> 29
/*     */     //   #44	-> 32
/*     */     //   #45	-> 35
/*     */     //   #46	-> 38
/*     */     //   #47	-> 41
/*     */     //   #48	-> 44
/*     */     //   #49	-> 47
/*     */     //   #50	-> 50
/*     */     //   #51	-> 53
/*     */     //   #52	-> 56
/*     */     //   #53	-> 59
/*     */     //   #54	-> 62
/*     */     //   #55	-> 65
/*     */     //   #56	-> 80
/*     */     //   #57	-> 133
/*     */     //   #58	-> 151
/*     */     //   #59	-> 186
/*     */     //   #60	-> 201
/*     */     //   #61	-> 208
/*     */     //   #62	-> 230
/*     */     //   #63	-> 247
/*     */     //   #64	-> 258
/*     */     //   #66	-> 263
/*     */     //   #67	-> 324
/*     */     //   #68	-> 337
/*     */     //   #69	-> 372
/*     */     //   #70	-> 386
/*     */     //   #72	-> 454
/*     */     //   #69	-> 463
/*     */     //   #74	-> 469
/*     */     //   #75	-> 493
/*     */     //   #76	-> 509
/*     */     //   #77	-> 534
/*     */     //   #78	-> 540
/*     */     //   #79	-> 543
/*     */     //   #80	-> 546
/*     */     //   #81	-> 555
/*     */     //   #82	-> 580
/*     */     //   #84	-> 609
/*     */     //   #85	-> 637
/*     */     //   #86	-> 680
/*     */     //   #87	-> 711
/*     */     //   #88	-> 718
/*     */     //   #89	-> 721
/*     */     //   #90	-> 735
/*     */     //   #91	-> 767
/*     */     //   #93	-> 804
/*     */     //   #94	-> 838
/*     */     //   #95	-> 869
/*     */     //   #96	-> 899
/*     */     //   #97	-> 930
/*     */     //   #101	-> 933
/*     */     //   #102	-> 938
/*     */     //   #103	-> 945
/*     */     //   #104	-> 958
/*     */     //   #105	-> 971
/*     */     //   #106	-> 984
/*     */     //   #107	-> 1015
/*     */     //   #108	-> 1057
/*     */     //   #110	-> 1060
/*     */     //   #111	-> 1078
/*     */     //   #112	-> 1096
/*     */     //   #113	-> 1114
/*     */     //   #114	-> 1150
/*     */     //   #116	-> 1170
/*     */     //   #118	-> 1180
/*     */     //   #119	-> 1216
/*     */     //   #121	-> 1236
/*     */     //   #123	-> 1246
/*     */     //   #124	-> 1282
/*     */     //   #126	-> 1302
/*     */     //   #128	-> 1312
/*     */     //   #129	-> 1320
/*     */     //   #131	-> 1340
/*     */     //   #132	-> 1357
/*     */     //   #133	-> 1373
/*     */     //   #134	-> 1400
/*     */     //   #144	-> 1430
/*     */     //   #145	-> 1441
/*     */     //   #146	-> 1465
/*     */     //   #151	-> 1482
/*     */     //   #153	-> 1485
/*     */     //   #154	-> 1496
/*     */     //   #80	-> 1504
/*     */     //   #156	-> 1510
/*     */     //   #157	-> 1527
/*     */     //   #158	-> 1538
/*     */     //   #160	-> 1556
/*     */     //   #161	-> 1571
/*     */     //   #162	-> 1596
/*     */     //   #163	-> 1613
/*     */     //   #165	-> 1639
/*     */     //   #166	-> 1643
/*     */     //   #167	-> 1670
/*     */     //   #168	-> 1685
/*     */     //   #170	-> 1725
/*     */     //   #171	-> 1761
/*     */     //   #172	-> 1776
/*     */     //   #174	-> 1787
/*     */     //   #175	-> 1795
/*     */     //   #178	-> 1809
/*     */     //   #180	-> 1820
/*     */     //   #181	-> 1828
/*     */     //   #182	-> 1839
/*     */     //   #185	-> 1847
/*     */     //   #188	-> 1861
/*     */     //   #189	-> 1883
/*     */     //   #190	-> 1900
/*     */     //   #191	-> 1911
/*     */     //   #193	-> 1916
/*     */     //   #195	-> 1922
/*     */     //   #196	-> 1939
/*     */     //   #197	-> 1950
/*     */     //   #199	-> 1967
/*     */     //   #200	-> 1987
/*     */     //   #201	-> 2012
/*     */     //   #202	-> 2025
/*     */     //   #203	-> 2033
/*     */     //   #205	-> 2083
/*     */     //   #209	-> 2127
/*     */     //   #210	-> 2145
/*     */     //   #211	-> 2160
/*     */     //   #212	-> 2171
/*     */     //   #213	-> 2183
/*     */     //   #214	-> 2212
/*     */     //   #215	-> 2239
/*     */     //   #216	-> 2268
/*     */     //   #217	-> 2290
/*     */     //   #218	-> 2343
/*     */     //   #219	-> 2394
/*     */     //   #217	-> 2438
/*     */     //   #209	-> 2441
/*     */     //   #222	-> 2447
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   80	53	41	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/EntityTornadoEntity;
/*     */     //   201	7	42	animatable	Lnet/mcreator/jujutsucraft/entity/EntityTornadoEntity;
/*     */     //   278	40	42	_livingEntity10	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   401	40	44	_livingEntity12	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   352	117	43	_livingEntity14	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   819	11	47	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   853	16	47	_plrCldCheck29	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1407	14	47	_plr	Lnet/minecraft/world/entity/player/Player;
/*     */     //   711	771	46	entityiterator	Lnet/minecraft/world/entity/Entity;
/*     */     //   637	848	43	_center	Lnet/minecraft/world/phys/Vec3;
/*     */     //   680	805	44	_entfound	Ljava/util/List;
/*     */     //   549	961	42	index0	I
/*     */     //   166	1390	41	_datEntL4	Lnet/mcreator/jujutsucraft/entity/EntityTornadoEntity;
/*     */     //   1685	40	43	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
/*     */     //   1643	82	42	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   2025	102	41	_level	Lnet/minecraft/world/level/Level;
/*     */     //   2409	26	42	_datEntL123	Lnet/mcreator/jujutsucraft/entity/EntityTornadoEntity;
/*     */     //   2130	317	41	index1	I
/*     */     //   0	2448	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	2448	1	x	D
/*     */     //   0	2448	3	y	D
/*     */     //   0	2448	5	z	D
/*     */     //   0	2448	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   9	2439	8	entity_a	Lnet/minecraft/world/entity/Entity;
/*     */     //   14	2434	9	old_health	Lnet/minecraft/world/item/ItemStack;
/*     */     //   17	2431	10	logic_b	Z
/*     */     //   20	2428	11	logic_a	Z
/*     */     //   23	2425	12	player	Z
/*     */     //   26	2422	13	x_knockback	D
/*     */     //   29	2419	15	CNT6	D
/*     */     //   32	2416	17	z_knockback	D
/*     */     //   35	2413	19	z_pos	D
/*     */     //   38	2410	21	power_attenuation	D
/*     */     //   41	2407	23	y_knockback	D
/*     */     //   44	2404	25	num2	D
/*     */     //   47	2401	27	distance	D
/*     */     //   50	2398	29	range	D
/*     */     //   53	2395	31	x_pos	D
/*     */     //   56	2392	33	pitch	D
/*     */     //   59	2389	35	y_pos	D
/*     */     //   62	2386	37	yaw	D
/*     */     //   65	2383	39	height	D
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   680	805	44	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AITornadeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */