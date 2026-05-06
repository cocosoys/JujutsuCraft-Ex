/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.GameType;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class StartCursedTechniqueProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload #7
/*    */     //   2: ifnonnull -> 6
/*    */     //   5: return
/*    */     //   6: ldc ''
/*    */     //   8: astore #8
/*    */     //   10: iconst_0
/*    */     //   11: istore #9
/*    */     //   13: iconst_0
/*    */     //   14: istore #10
/*    */     //   16: iconst_0
/*    */     //   17: istore #11
/*    */     //   19: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   22: astore #12
/*    */     //   24: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   27: astore #13
/*    */     //   29: dconst_0
/*    */     //   30: dstore #14
/*    */     //   32: dconst_0
/*    */     //   33: dstore #16
/*    */     //   35: dconst_0
/*    */     //   36: dstore #18
/*    */     //   38: dconst_0
/*    */     //   39: dstore #20
/*    */     //   41: dconst_0
/*    */     //   42: dstore #22
/*    */     //   44: dconst_0
/*    */     //   45: dstore #24
/*    */     //   47: dconst_0
/*    */     //   48: dstore #26
/*    */     //   50: aconst_null
/*    */     //   51: astore #28
/*    */     //   53: aload #7
/*    */     //   55: instanceof net/minecraft/world/entity/player/Player
/*    */     //   58: ifeq -> 79
/*    */     //   61: aload #7
/*    */     //   63: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   66: aconst_null
/*    */     //   67: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   70: aconst_null
/*    */     //   71: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   74: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   77: astore #28
/*    */     //   79: aload #7
/*    */     //   81: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   84: ifeq -> 102
/*    */     //   87: aload #7
/*    */     //   89: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   92: astore #29
/*    */     //   94: aload #29
/*    */     //   96: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   99: goto -> 105
/*    */     //   102: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   105: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   108: astore #12
/*    */     //   110: aload #7
/*    */     //   112: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   115: ifeq -> 133
/*    */     //   118: aload #7
/*    */     //   120: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   123: astore #29
/*    */     //   125: aload #29
/*    */     //   127: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   130: goto -> 136
/*    */     //   133: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   136: astore #13
/*    */     //   138: aload #12
/*    */     //   140: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   143: ldc 'used_item'
/*    */     //   145: invokevirtual m_128441_ : (Ljava/lang/String;)Z
/*    */     //   148: ifeq -> 178
/*    */     //   151: aload #12
/*    */     //   153: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   156: ldc 'used_item'
/*    */     //   158: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   161: ifeq -> 178
/*    */     //   164: aload #13
/*    */     //   166: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   169: ldc 'used_item'
/*    */     //   171: iconst_0
/*    */     //   172: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   175: iconst_1
/*    */     //   176: istore #10
/*    */     //   178: iload #10
/*    */     //   180: ifeq -> 239
/*    */     //   183: aload #12
/*    */     //   185: invokevirtual m_41611_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   188: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   193: astore #8
/*    */     //   195: aload #12
/*    */     //   197: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   200: ldc 'skill'
/*    */     //   202: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   205: dstore #18
/*    */     //   207: aload #12
/*    */     //   209: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   212: ldc 'COOLDOWN_TICKS'
/*    */     //   214: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   217: dstore #14
/*    */     //   219: aload #12
/*    */     //   221: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   224: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OKKOTSU_YUTA : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   227: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   230: if_acmpne -> 255
/*    */     //   233: iconst_1
/*    */     //   234: istore #11
/*    */     //   236: goto -> 255
/*    */     //   239: aload #28
/*    */     //   241: iconst_1
/*    */     //   242: putfield noChangeTechnique : Z
/*    */     //   245: aload_0
/*    */     //   246: dload_1
/*    */     //   247: dload_3
/*    */     //   248: dload #5
/*    */     //   250: aload #7
/*    */     //   252: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   255: iload #10
/*    */     //   257: ifeq -> 364
/*    */     //   260: aload #7
/*    */     //   262: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   265: ifeq -> 292
/*    */     //   268: aload #7
/*    */     //   270: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   273: astore #29
/*    */     //   275: aload #29
/*    */     //   277: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   280: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   283: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   286: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   289: ifne -> 1952
/*    */     //   292: aload #7
/*    */     //   294: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   297: ifeq -> 324
/*    */     //   300: aload #7
/*    */     //   302: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   305: astore #30
/*    */     //   307: aload #30
/*    */     //   309: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   312: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   315: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   318: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   321: ifne -> 356
/*    */     //   324: aload #7
/*    */     //   326: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   329: ifeq -> 372
/*    */     //   332: aload #7
/*    */     //   334: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   337: astore #31
/*    */     //   339: aload #31
/*    */     //   341: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   344: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   347: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   350: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   353: ifeq -> 372
/*    */     //   356: iload #11
/*    */     //   358: ifeq -> 1952
/*    */     //   361: goto -> 372
/*    */     //   364: aload #7
/*    */     //   366: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   369: ifeq -> 1952
/*    */     //   372: new net/mcreator/jujutsucraft/procedures/StartCursedTechniqueProcedure$1
/*    */     //   375: dup
/*    */     //   376: invokespecial <init> : ()V
/*    */     //   379: aload #7
/*    */     //   381: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   384: ifne -> 1952
/*    */     //   387: new net/mcreator/jujutsucraft/procedures/StartCursedTechniqueProcedure$2
/*    */     //   390: dup
/*    */     //   391: invokespecial <init> : ()V
/*    */     //   394: aload #7
/*    */     //   396: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   399: istore #9
/*    */     //   401: iload #11
/*    */     //   403: ifeq -> 418
/*    */     //   406: aload #28
/*    */     //   408: getfield PlayerCursePower : D
/*    */     //   411: dconst_0
/*    */     //   412: dsub
/*    */     //   413: dstore #16
/*    */     //   415: goto -> 441
/*    */     //   418: aload #28
/*    */     //   420: getfield PlayerCursePower : D
/*    */     //   423: iload #10
/*    */     //   425: ifeq -> 433
/*    */     //   428: dload #14
/*    */     //   430: goto -> 438
/*    */     //   433: aload #28
/*    */     //   435: getfield PlayerSelectCurseTechniqueCost : D
/*    */     //   438: dsub
/*    */     //   439: dstore #16
/*    */     //   441: dload #16
/*    */     //   443: dconst_0
/*    */     //   444: dcmpl
/*    */     //   445: ifge -> 453
/*    */     //   448: iload #9
/*    */     //   450: ifeq -> 1905
/*    */     //   453: iload #9
/*    */     //   455: ifne -> 465
/*    */     //   458: aload #28
/*    */     //   460: dload #16
/*    */     //   462: putfield PlayerCursePower : D
/*    */     //   465: iload #10
/*    */     //   467: ifeq -> 503
/*    */     //   470: dload #18
/*    */     //   472: ldc2_w 100.0
/*    */     //   475: ddiv
/*    */     //   476: invokestatic floor : (D)D
/*    */     //   479: invokestatic round : (D)J
/*    */     //   482: l2d
/*    */     //   483: dstore #22
/*    */     //   485: dload #18
/*    */     //   487: ldc2_w 100.0
/*    */     //   490: drem
/*    */     //   491: invokestatic floor : (D)D
/*    */     //   494: invokestatic round : (D)J
/*    */     //   497: l2d
/*    */     //   498: dstore #24
/*    */     //   500: goto -> 540
/*    */     //   503: aload #28
/*    */     //   505: getfield PlayerSelectCurseTechniqueName : Ljava/lang/String;
/*    */     //   508: astore #8
/*    */     //   510: aload #28
/*    */     //   512: getfield SecondTechnique : Z
/*    */     //   515: ifeq -> 526
/*    */     //   518: aload #28
/*    */     //   520: getfield PlayerCurseTechnique2 : D
/*    */     //   523: goto -> 531
/*    */     //   526: aload #28
/*    */     //   528: getfield PlayerCurseTechnique : D
/*    */     //   531: dstore #22
/*    */     //   533: aload #28
/*    */     //   535: getfield PlayerSelectCurseTechnique : D
/*    */     //   538: dstore #24
/*    */     //   540: aload #7
/*    */     //   542: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   545: ldc 'skill'
/*    */     //   547: iload #10
/*    */     //   549: ifeq -> 557
/*    */     //   552: dload #18
/*    */     //   554: goto -> 566
/*    */     //   557: dload #22
/*    */     //   559: ldc2_w 100.0
/*    */     //   562: dmul
/*    */     //   563: dload #24
/*    */     //   565: dadd
/*    */     //   566: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   569: aload #7
/*    */     //   571: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   574: aload #7
/*    */     //   576: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   579: ifeq -> 627
/*    */     //   582: aload #7
/*    */     //   584: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   587: astore #32
/*    */     //   589: aload #32
/*    */     //   591: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   594: invokevirtual m_5776_ : ()Z
/*    */     //   597: ifne -> 627
/*    */     //   600: aload #32
/*    */     //   602: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   605: dup
/*    */     //   606: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   609: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   612: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   615: ldc 2147483647
/*    */     //   617: iconst_0
/*    */     //   618: iconst_0
/*    */     //   619: iconst_0
/*    */     //   620: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   623: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   626: pop
/*    */     //   627: dload #22
/*    */     //   629: ldc2_w 2.0
/*    */     //   632: dcmpl
/*    */     //   633: ifne -> 645
/*    */     //   636: dload #24
/*    */     //   638: ldc2_w 5.0
/*    */     //   641: dcmpl
/*    */     //   642: ifeq -> 695
/*    */     //   645: dload #22
/*    */     //   647: ldc2_w 9.0
/*    */     //   650: dcmpl
/*    */     //   651: ifne -> 663
/*    */     //   654: dload #24
/*    */     //   656: ldc2_w 10.0
/*    */     //   659: dcmpl
/*    */     //   660: ifeq -> 695
/*    */     //   663: dload #22
/*    */     //   665: ldc2_w 18.0
/*    */     //   668: dcmpl
/*    */     //   669: ifne -> 690
/*    */     //   672: dload #24
/*    */     //   674: ldc2_w 10.0
/*    */     //   677: dcmpl
/*    */     //   678: iflt -> 690
/*    */     //   681: dload #24
/*    */     //   683: ldc2_w 15.0
/*    */     //   686: dcmpg
/*    */     //   687: iflt -> 695
/*    */     //   690: iload #9
/*    */     //   692: ifeq -> 701
/*    */     //   695: dconst_1
/*    */     //   696: dstore #20
/*    */     //   698: goto -> 1123
/*    */     //   701: dload #24
/*    */     //   703: ldc2_w 20.0
/*    */     //   706: dcmpl
/*    */     //   707: ifne -> 718
/*    */     //   710: ldc2_w 20.0
/*    */     //   713: dstore #20
/*    */     //   715: goto -> 1123
/*    */     //   718: iload #10
/*    */     //   720: ifeq -> 728
/*    */     //   723: dload #14
/*    */     //   725: goto -> 733
/*    */     //   728: aload #28
/*    */     //   730: getfield PlayerSelectCurseTechniqueCostOrgin : D
/*    */     //   733: ldc2_w 2.0
/*    */     //   736: ddiv
/*    */     //   737: ldc2_w 20.0
/*    */     //   740: invokestatic max : (DD)D
/*    */     //   743: dstore #20
/*    */     //   745: aload #8
/*    */     //   747: ldc 'jujutsu.technique.attack1'
/*    */     //   749: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   752: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   755: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   758: ifeq -> 769
/*    */     //   761: ldc2_w 5.0
/*    */     //   764: dstore #20
/*    */     //   766: goto -> 933
/*    */     //   769: aload #8
/*    */     //   771: ldc_w 'jujutsu.technique.attack2'
/*    */     //   774: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   777: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   780: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   783: ifeq -> 794
/*    */     //   786: ldc2_w 15.0
/*    */     //   789: dstore #20
/*    */     //   791: goto -> 933
/*    */     //   794: aload #8
/*    */     //   796: ldc_w 'jujutsu.technique.attack3'
/*    */     //   799: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   802: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   805: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   808: ifeq -> 819
/*    */     //   811: ldc2_w 20.0
/*    */     //   814: dstore #20
/*    */     //   816: goto -> 933
/*    */     //   819: aload #8
/*    */     //   821: ldc_w 'jujutsu.technique.attack4'
/*    */     //   824: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   827: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   830: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   833: ifeq -> 844
/*    */     //   836: ldc2_w 100.0
/*    */     //   839: dstore #20
/*    */     //   841: goto -> 933
/*    */     //   844: aload #8
/*    */     //   846: ldc_w 'jujutsu.technique.attack5'
/*    */     //   849: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   852: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   855: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   858: ifeq -> 869
/*    */     //   861: ldc2_w 200.0
/*    */     //   864: dstore #20
/*    */     //   866: goto -> 933
/*    */     //   869: aload #8
/*    */     //   871: ldc_w 'jujutsu.technique.attack6'
/*    */     //   874: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   877: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   880: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   883: ifne -> 903
/*    */     //   886: aload #8
/*    */     //   888: ldc_w 'jujutsu.technique.flying_kick'
/*    */     //   891: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   894: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   897: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   900: ifeq -> 911
/*    */     //   903: ldc2_w 100.0
/*    */     //   906: dstore #20
/*    */     //   908: goto -> 933
/*    */     //   911: aload #8
/*    */     //   913: ldc_w 'jujutsu.technique.attack7'
/*    */     //   916: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   919: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   922: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   925: ifeq -> 933
/*    */     //   928: ldc2_w 100.0
/*    */     //   931: dstore #20
/*    */     //   933: dload #22
/*    */     //   935: ldc2_w 5.0
/*    */     //   938: dcmpl
/*    */     //   939: ifne -> 956
/*    */     //   942: dload #24
/*    */     //   944: ldc2_w 5.0
/*    */     //   947: dcmpl
/*    */     //   948: ifne -> 956
/*    */     //   951: ldc2_w 20.0
/*    */     //   954: dstore #20
/*    */     //   956: dload #22
/*    */     //   958: ldc2_w 6.0
/*    */     //   961: dcmpl
/*    */     //   962: ifne -> 1005
/*    */     //   965: dload #24
/*    */     //   967: ldc2_w 5.0
/*    */     //   970: dcmpl
/*    */     //   971: iflt -> 1005
/*    */     //   974: dload #24
/*    */     //   976: ldc2_w 20.0
/*    */     //   979: dcmpg
/*    */     //   980: ifge -> 1005
/*    */     //   983: aload #8
/*    */     //   985: ldc_w 'jujutsu.technique.choso3'
/*    */     //   988: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   991: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   994: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   997: ifne -> 1005
/*    */     //   1000: ldc2_w 5.0
/*    */     //   1003: dstore #20
/*    */     //   1005: dload #22
/*    */     //   1007: ldc2_w 7.0
/*    */     //   1010: dcmpl
/*    */     //   1011: ifne -> 1037
/*    */     //   1014: dload #24
/*    */     //   1016: ldc2_w 5.0
/*    */     //   1019: dcmpl
/*    */     //   1020: ifeq -> 1032
/*    */     //   1023: dload #24
/*    */     //   1025: ldc2_w 10.0
/*    */     //   1028: dcmpl
/*    */     //   1029: ifne -> 1037
/*    */     //   1032: ldc2_w 20.0
/*    */     //   1035: dstore #20
/*    */     //   1037: dload #22
/*    */     //   1039: ldc2_w 19.0
/*    */     //   1042: dcmpl
/*    */     //   1043: ifne -> 1068
/*    */     //   1046: dload #24
/*    */     //   1048: ldc2_w 5.0
/*    */     //   1051: dcmpg
/*    */     //   1052: ifge -> 1068
/*    */     //   1055: aload #7
/*    */     //   1057: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   1060: ifeq -> 1068
/*    */     //   1063: ldc2_w 5.0
/*    */     //   1066: dstore #20
/*    */     //   1068: dload #22
/*    */     //   1070: ldc2_w 39.0
/*    */     //   1073: dcmpl
/*    */     //   1074: ifne -> 1091
/*    */     //   1077: dload #24
/*    */     //   1079: ldc2_w 8.0
/*    */     //   1082: dcmpl
/*    */     //   1083: iflt -> 1091
/*    */     //   1086: ldc2_w 20.0
/*    */     //   1089: dstore #20
/*    */     //   1091: dload #22
/*    */     //   1093: ldc2_w 40.0
/*    */     //   1096: dcmpl
/*    */     //   1097: ifne -> 1123
/*    */     //   1100: dload #24
/*    */     //   1102: ldc2_w 6.0
/*    */     //   1105: dcmpl
/*    */     //   1106: ifeq -> 1118
/*    */     //   1109: dload #24
/*    */     //   1111: ldc2_w 7.0
/*    */     //   1114: dcmpl
/*    */     //   1115: ifne -> 1123
/*    */     //   1118: ldc2_w 20.0
/*    */     //   1121: dstore #20
/*    */     //   1123: aload_0
/*    */     //   1124: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
/*    */     //   1129: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
/*    */     //   1134: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModGameRules.JUJUTSU_GAIN_FAME : Lnet/minecraft/world/level/GameRules$Key;
/*    */     //   1137: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
/*    */     //   1140: ifeq -> 1494
/*    */     //   1143: aload #28
/*    */     //   1145: dup
/*    */     //   1146: getfield PlayerTechniqueUsedNumber : D
/*    */     //   1149: dload #20
/*    */     //   1151: invokestatic round : (D)J
/*    */     //   1154: l2d
/*    */     //   1155: dadd
/*    */     //   1156: putfield PlayerTechniqueUsedNumber : D
/*    */     //   1159: aload #28
/*    */     //   1161: getfield PlayerTechniqueUsedNumber : D
/*    */     //   1164: dload #22
/*    */     //   1166: ldc2_w 27.0
/*    */     //   1169: dcmpl
/*    */     //   1170: ifeq -> 1182
/*    */     //   1173: dload #26
/*    */     //   1175: ldc2_w 27.0
/*    */     //   1178: dcmpl
/*    */     //   1179: ifne -> 1188
/*    */     //   1182: sipush #2000
/*    */     //   1185: goto -> 1191
/*    */     //   1188: sipush #4000
/*    */     //   1191: iconst_1
/*    */     //   1192: aload_0
/*    */     //   1193: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
/*    */     //   1198: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
/*    */     //   1203: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModGameRules.JUJUTSUUPGRADEDIFFICULTY : Lnet/minecraft/world/level/GameRules$Key;
/*    */     //   1206: invokevirtual m_46215_ : (Lnet/minecraft/world/level/GameRules$Key;)I
/*    */     //   1209: bipush #10
/*    */     //   1211: idiv
/*    */     //   1212: iadd
/*    */     //   1213: imul
/*    */     //   1214: i2d
/*    */     //   1215: dcmpl
/*    */     //   1216: ifle -> 1327
/*    */     //   1219: aload #7
/*    */     //   1221: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   1224: ifeq -> 1327
/*    */     //   1227: aload #7
/*    */     //   1229: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   1232: astore #32
/*    */     //   1234: aload #32
/*    */     //   1236: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   1239: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   1242: new net/minecraft/resources/ResourceLocation
/*    */     //   1245: dup
/*    */     //   1246: ldc_w 'jujutsucraft:mastery_simple_domain'
/*    */     //   1249: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1252: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   1255: astore #33
/*    */     //   1257: aload #32
/*    */     //   1259: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   1262: aload #33
/*    */     //   1264: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1267: astore #34
/*    */     //   1269: aload #34
/*    */     //   1271: invokevirtual m_8193_ : ()Z
/*    */     //   1274: ifne -> 1327
/*    */     //   1277: aload #34
/*    */     //   1279: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
/*    */     //   1282: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   1287: astore #35
/*    */     //   1289: aload #35
/*    */     //   1291: invokeinterface hasNext : ()Z
/*    */     //   1296: ifeq -> 1327
/*    */     //   1299: aload #35
/*    */     //   1301: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   1306: checkcast java/lang/String
/*    */     //   1309: astore #36
/*    */     //   1311: aload #32
/*    */     //   1313: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   1316: aload #33
/*    */     //   1318: aload #36
/*    */     //   1320: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
/*    */     //   1323: pop
/*    */     //   1324: goto -> 1289
/*    */     //   1327: aload #28
/*    */     //   1329: getfield PlayerTechniqueUsedNumber : D
/*    */     //   1332: dload #22
/*    */     //   1334: ldc2_w 27.0
/*    */     //   1337: dcmpl
/*    */     //   1338: ifeq -> 1350
/*    */     //   1341: dload #26
/*    */     //   1343: ldc2_w 27.0
/*    */     //   1346: dcmpl
/*    */     //   1347: ifne -> 1355
/*    */     //   1350: bipush #100
/*    */     //   1352: goto -> 1358
/*    */     //   1355: sipush #12000
/*    */     //   1358: iconst_1
/*    */     //   1359: aload_0
/*    */     //   1360: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
/*    */     //   1365: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
/*    */     //   1370: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModGameRules.JUJUTSUUPGRADEDIFFICULTY : Lnet/minecraft/world/level/GameRules$Key;
/*    */     //   1373: invokevirtual m_46215_ : (Lnet/minecraft/world/level/GameRules$Key;)I
/*    */     //   1376: bipush #10
/*    */     //   1378: idiv
/*    */     //   1379: iadd
/*    */     //   1380: imul
/*    */     //   1381: i2d
/*    */     //   1382: dcmpl
/*    */     //   1383: ifle -> 1494
/*    */     //   1386: aload #7
/*    */     //   1388: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   1391: ifeq -> 1494
/*    */     //   1394: aload #7
/*    */     //   1396: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   1399: astore #32
/*    */     //   1401: aload #32
/*    */     //   1403: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   1406: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   1409: new net/minecraft/resources/ResourceLocation
/*    */     //   1412: dup
/*    */     //   1413: ldc_w 'jujutsucraft:mastery_domain_expansion'
/*    */     //   1416: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1419: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   1422: astore #33
/*    */     //   1424: aload #32
/*    */     //   1426: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   1429: aload #33
/*    */     //   1431: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1434: astore #34
/*    */     //   1436: aload #34
/*    */     //   1438: invokevirtual m_8193_ : ()Z
/*    */     //   1441: ifne -> 1494
/*    */     //   1444: aload #34
/*    */     //   1446: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
/*    */     //   1449: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   1454: astore #35
/*    */     //   1456: aload #35
/*    */     //   1458: invokeinterface hasNext : ()Z
/*    */     //   1463: ifeq -> 1494
/*    */     //   1466: aload #35
/*    */     //   1468: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   1473: checkcast java/lang/String
/*    */     //   1476: astore #36
/*    */     //   1478: aload #32
/*    */     //   1480: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   1483: aload #33
/*    */     //   1485: aload #36
/*    */     //   1487: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
/*    */     //   1490: pop
/*    */     //   1491: goto -> 1456
/*    */     //   1494: aload #12
/*    */     //   1496: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   1499: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.LOUDSPEAKER : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1502: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1505: if_acmpne -> 1520
/*    */     //   1508: aload #13
/*    */     //   1510: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1513: ldc_w 'Used'
/*    */     //   1516: iconst_1
/*    */     //   1517: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1520: iload #11
/*    */     //   1522: ifne -> 1873
/*    */     //   1525: aload #28
/*    */     //   1527: getfield PhysicalAttack : Z
/*    */     //   1530: ifeq -> 1813
/*    */     //   1533: iload #10
/*    */     //   1535: ifne -> 1813
/*    */     //   1538: dload #24
/*    */     //   1540: dconst_0
/*    */     //   1541: dcmpl
/*    */     //   1542: iflt -> 1753
/*    */     //   1545: dload #24
/*    */     //   1547: ldc2_w 2.0
/*    */     //   1550: dcmpg
/*    */     //   1551: ifgt -> 1753
/*    */     //   1554: aload #7
/*    */     //   1556: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1559: ifeq -> 1580
/*    */     //   1562: aload #7
/*    */     //   1564: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1567: astore #32
/*    */     //   1569: aload #32
/*    */     //   1571: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   1574: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   1577: goto -> 1583
/*    */     //   1580: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   1583: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   1586: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_BODY_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1589: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1592: if_acmpne -> 1603
/*    */     //   1595: dload #20
/*    */     //   1597: ldc2_w 0.5
/*    */     //   1600: dmul
/*    */     //   1601: dstore #20
/*    */     //   1603: aload #7
/*    */     //   1605: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1608: ifeq -> 1693
/*    */     //   1611: aload #7
/*    */     //   1613: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1616: astore #32
/*    */     //   1618: aload #32
/*    */     //   1620: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   1623: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22283_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   1626: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   1629: ifeq -> 1693
/*    */     //   1632: dload #20
/*    */     //   1634: ldc2_w 20.0
/*    */     //   1637: ldc2_w 1.7
/*    */     //   1640: aload #7
/*    */     //   1642: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1645: ifeq -> 1683
/*    */     //   1648: aload #7
/*    */     //   1650: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1653: astore #33
/*    */     //   1655: aload #33
/*    */     //   1657: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   1660: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22283_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   1663: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   1666: ifeq -> 1683
/*    */     //   1669: aload #33
/*    */     //   1671: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22283_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   1674: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   1677: invokevirtual m_22135_ : ()D
/*    */     //   1680: goto -> 1684
/*    */     //   1683: dconst_0
/*    */     //   1684: dsub
/*    */     //   1685: dconst_0
/*    */     //   1686: invokestatic max : (DD)D
/*    */     //   1689: dmul
/*    */     //   1690: dadd
/*    */     //   1691: dstore #20
/*    */     //   1693: aload #7
/*    */     //   1695: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1698: ifeq -> 1750
/*    */     //   1701: aload #7
/*    */     //   1703: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1706: astore #32
/*    */     //   1708: aload #32
/*    */     //   1710: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1713: invokevirtual m_5776_ : ()Z
/*    */     //   1716: ifne -> 1750
/*    */     //   1719: aload #32
/*    */     //   1721: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1724: dup
/*    */     //   1725: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1728: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1731: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1734: dload #20
/*    */     //   1736: invokestatic round : (D)J
/*    */     //   1739: l2i
/*    */     //   1740: iconst_1
/*    */     //   1741: iconst_0
/*    */     //   1742: iconst_0
/*    */     //   1743: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1746: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1749: pop
/*    */     //   1750: goto -> 1996
/*    */     //   1753: aload #7
/*    */     //   1755: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1758: ifeq -> 1810
/*    */     //   1761: aload #7
/*    */     //   1763: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1766: astore #32
/*    */     //   1768: aload #32
/*    */     //   1770: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1773: invokevirtual m_5776_ : ()Z
/*    */     //   1776: ifne -> 1810
/*    */     //   1779: aload #32
/*    */     //   1781: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1784: dup
/*    */     //   1785: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1788: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1791: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1794: dload #20
/*    */     //   1796: invokestatic round : (D)J
/*    */     //   1799: l2i
/*    */     //   1800: iconst_0
/*    */     //   1801: iconst_0
/*    */     //   1802: iconst_0
/*    */     //   1803: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1806: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1809: pop
/*    */     //   1810: goto -> 1996
/*    */     //   1813: aload #7
/*    */     //   1815: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1818: ifeq -> 1870
/*    */     //   1821: aload #7
/*    */     //   1823: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1826: astore #32
/*    */     //   1828: aload #32
/*    */     //   1830: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1833: invokevirtual m_5776_ : ()Z
/*    */     //   1836: ifne -> 1870
/*    */     //   1839: aload #32
/*    */     //   1841: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1844: dup
/*    */     //   1845: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1848: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1851: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1854: dload #20
/*    */     //   1856: invokestatic round : (D)J
/*    */     //   1859: l2i
/*    */     //   1860: iconst_0
/*    */     //   1861: iconst_0
/*    */     //   1862: iconst_0
/*    */     //   1863: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1866: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1869: pop
/*    */     //   1870: goto -> 1996
/*    */     //   1873: aload #7
/*    */     //   1875: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1878: ldc 'COOLDOWN_TICKS'
/*    */     //   1880: aload #7
/*    */     //   1882: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1885: ldc 'COOLDOWN_TICKS'
/*    */     //   1887: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1890: dload #20
/*    */     //   1892: invokestatic round : (D)J
/*    */     //   1895: l2d
/*    */     //   1896: invokestatic max : (DD)D
/*    */     //   1899: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1902: goto -> 1996
/*    */     //   1905: aload #7
/*    */     //   1907: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1910: ifeq -> 1949
/*    */     //   1913: aload #7
/*    */     //   1915: checkcast net/minecraft/world/entity/player/Player
/*    */     //   1918: astore #32
/*    */     //   1920: aload #32
/*    */     //   1922: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1925: invokevirtual m_5776_ : ()Z
/*    */     //   1928: ifne -> 1949
/*    */     //   1931: aload #32
/*    */     //   1933: ldc_w 'jujutsu.message.dont_use'
/*    */     //   1936: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   1939: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   1942: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   1945: iconst_1
/*    */     //   1946: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
/*    */     //   1949: goto -> 1996
/*    */     //   1952: aload #7
/*    */     //   1954: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1957: ifeq -> 1996
/*    */     //   1960: aload #7
/*    */     //   1962: checkcast net/minecraft/world/entity/player/Player
/*    */     //   1965: astore #32
/*    */     //   1967: aload #32
/*    */     //   1969: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1972: invokevirtual m_5776_ : ()Z
/*    */     //   1975: ifne -> 1996
/*    */     //   1978: aload #32
/*    */     //   1980: ldc_w 'jujutsu.message.dont_use'
/*    */     //   1983: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   1986: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   1989: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   1992: iconst_1
/*    */     //   1993: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
/*    */     //   1996: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #26	-> 0
/*    */     //   #27	-> 5
/*    */     //   #28	-> 6
/*    */     //   #29	-> 10
/*    */     //   #30	-> 13
/*    */     //   #31	-> 16
/*    */     //   #32	-> 19
/*    */     //   #33	-> 24
/*    */     //   #34	-> 29
/*    */     //   #35	-> 32
/*    */     //   #36	-> 35
/*    */     //   #37	-> 38
/*    */     //   #38	-> 41
/*    */     //   #39	-> 44
/*    */     //   #40	-> 47
/*    */     //   #41	-> 50
/*    */     //   #42	-> 53
/*    */     //   #43	-> 61
/*    */     //   #45	-> 79
/*    */     //   #46	-> 110
/*    */     //   #47	-> 138
/*    */     //   #48	-> 164
/*    */     //   #49	-> 175
/*    */     //   #51	-> 178
/*    */     //   #52	-> 183
/*    */     //   #53	-> 195
/*    */     //   #54	-> 207
/*    */     //   #55	-> 219
/*    */     //   #56	-> 233
/*    */     //   #59	-> 239
/*    */     //   #60	-> 245
/*    */     //   #62	-> 255
/*    */     //   #63	-> 268
/*    */     //   #64	-> 332
/*    */     //   #65	-> 366
/*    */     //   #75	-> 381
/*    */     //   #76	-> 387
/*    */     //   #86	-> 396
/*    */     //   #87	-> 401
/*    */     //   #88	-> 406
/*    */     //   #90	-> 418
/*    */     //   #92	-> 441
/*    */     //   #93	-> 453
/*    */     //   #94	-> 458
/*    */     //   #96	-> 465
/*    */     //   #97	-> 470
/*    */     //   #98	-> 485
/*    */     //   #100	-> 503
/*    */     //   #101	-> 510
/*    */     //   #102	-> 533
/*    */     //   #104	-> 540
/*    */     //   #105	-> 569
/*    */     //   #106	-> 574
/*    */     //   #107	-> 600
/*    */     //   #108	-> 627
/*    */     //   #109	-> 695
/*    */     //   #110	-> 701
/*    */     //   #111	-> 710
/*    */     //   #113	-> 718
/*    */     //   #114	-> 745
/*    */     //   #115	-> 761
/*    */     //   #116	-> 769
/*    */     //   #117	-> 786
/*    */     //   #118	-> 794
/*    */     //   #119	-> 811
/*    */     //   #121	-> 819
/*    */     //   #122	-> 836
/*    */     //   #123	-> 844
/*    */     //   #124	-> 861
/*    */     //   #125	-> 869
/*    */     //   #126	-> 903
/*    */     //   #127	-> 911
/*    */     //   #128	-> 928
/*    */     //   #131	-> 933
/*    */     //   #132	-> 942
/*    */     //   #133	-> 951
/*    */     //   #136	-> 956
/*    */     //   #137	-> 965
/*    */     //   #138	-> 983
/*    */     //   #139	-> 1000
/*    */     //   #143	-> 1005
/*    */     //   #144	-> 1014
/*    */     //   #145	-> 1032
/*    */     //   #148	-> 1037
/*    */     //   #149	-> 1046
/*    */     //   #150	-> 1055
/*    */     //   #151	-> 1063
/*    */     //   #155	-> 1068
/*    */     //   #156	-> 1077
/*    */     //   #157	-> 1086
/*    */     //   #160	-> 1091
/*    */     //   #161	-> 1100
/*    */     //   #162	-> 1118
/*    */     //   #166	-> 1123
/*    */     //   #167	-> 1143
/*    */     //   #168	-> 1159
/*    */     //   #169	-> 1219
/*    */     //   #170	-> 1234
/*    */     //   #171	-> 1257
/*    */     //   #172	-> 1269
/*    */     //   #173	-> 1277
/*    */     //   #174	-> 1311
/*    */     //   #178	-> 1327
/*    */     //   #179	-> 1386
/*    */     //   #180	-> 1401
/*    */     //   #181	-> 1424
/*    */     //   #182	-> 1436
/*    */     //   #183	-> 1444
/*    */     //   #184	-> 1478
/*    */     //   #189	-> 1494
/*    */     //   #190	-> 1508
/*    */     //   #192	-> 1520
/*    */     //   #193	-> 1525
/*    */     //   #194	-> 1538
/*    */     //   #195	-> 1554
/*    */     //   #196	-> 1595
/*    */     //   #198	-> 1603
/*    */     //   #199	-> 1632
/*    */     //   #200	-> 1640
/*    */     //   #202	-> 1693
/*    */     //   #203	-> 1719
/*    */     //   #205	-> 1753
/*    */     //   #206	-> 1779
/*    */     //   #209	-> 1813
/*    */     //   #210	-> 1839
/*    */     //   #213	-> 1873
/*    */     //   #216	-> 1905
/*    */     //   #217	-> 1931
/*    */     //   #220	-> 1952
/*    */     //   #221	-> 1978
/*    */     //   #223	-> 1996
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   94	8	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   125	8	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   275	17	29	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   307	17	30	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   339	17	31	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   589	38	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1311	13	36	criteria	Ljava/lang/String;
/*    */     //   1257	70	33	_adv	Lnet/minecraft/advancements/Advancement;
/*    */     //   1269	58	34	_ap	Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1234	93	32	_player	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   1478	13	36	criteria	Ljava/lang/String;
/*    */     //   1424	70	33	_adv	Lnet/minecraft/advancements/Advancement;
/*    */     //   1436	58	34	_ap	Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1401	93	32	_player	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   1569	11	32	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1655	28	33	_livingEntity34	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1618	75	32	_livingEntity33	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1708	42	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1768	42	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1828	42	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1920	29	32	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   1967	29	32	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   0	1997	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	1997	1	x	D
/*    */     //   0	1997	3	y	D
/*    */     //   0	1997	5	z	D
/*    */     //   0	1997	7	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   10	1987	8	STR1	Ljava/lang/String;
/*    */     //   13	1984	9	CREATIVE	Z
/*    */     //   16	1981	10	item_use	Z
/*    */     //   19	1978	11	noUseCursePower	Z
/*    */     //   24	1973	12	mainHandItem	Lnet/minecraft/world/item/ItemStack;
/*    */     //   29	1968	13	mainHandItemOrgin	Lnet/minecraft/world/item/ItemStack;
/*    */     //   32	1965	14	cost	D
/*    */     //   35	1962	16	NUM1	D
/*    */     //   38	1959	18	skill	D
/*    */     //   41	1956	20	Tick	D
/*    */     //   44	1953	22	T1	D
/*    */     //   47	1950	24	S1	D
/*    */     //   50	1947	26	T2	D
/*    */     //   53	1944	28	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\StartCursedTechniqueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */