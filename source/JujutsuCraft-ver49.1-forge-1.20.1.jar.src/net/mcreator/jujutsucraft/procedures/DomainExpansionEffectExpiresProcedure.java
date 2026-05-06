/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.GameType;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class DomainExpansionEffectExpiresProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload #7
/*    */     //   2: ifnonnull -> 6
/*    */     //   5: return
/*    */     //   6: iconst_0
/*    */     //   7: istore #8
/*    */     //   9: dconst_0
/*    */     //   10: dstore #9
/*    */     //   12: dconst_0
/*    */     //   13: dstore #11
/*    */     //   15: dconst_0
/*    */     //   16: dstore #13
/*    */     //   18: dconst_0
/*    */     //   19: dstore #15
/*    */     //   21: aload #7
/*    */     //   23: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   26: ifeq -> 53
/*    */     //   29: aload #7
/*    */     //   31: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   34: astore #17
/*    */     //   36: aload #17
/*    */     //   38: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   41: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   44: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   47: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   50: ifne -> 1442
/*    */     //   53: new net/mcreator/jujutsucraft/procedures/DomainExpansionEffectExpiresProcedure$1
/*    */     //   56: dup
/*    */     //   57: invokespecial <init> : ()V
/*    */     //   60: aload #7
/*    */     //   62: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   65: ifeq -> 76
/*    */     //   68: ldc2_w 20.0
/*    */     //   71: dstore #11
/*    */     //   73: goto -> 648
/*    */     //   76: ldc2_w 600.0
/*    */     //   79: dstore #11
/*    */     //   81: aload #7
/*    */     //   83: instanceof net/minecraft/world/entity/player/Player
/*    */     //   86: ifne -> 555
/*    */     //   89: aload #7
/*    */     //   91: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   94: ldc 'cnt_break'
/*    */     //   96: aload #7
/*    */     //   98: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   101: ldc 'cnt_break'
/*    */     //   103: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   106: dconst_1
/*    */     //   107: dadd
/*    */     //   108: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   111: aload #7
/*    */     //   113: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
/*    */     //   116: ifne -> 143
/*    */     //   119: aload #7
/*    */     //   121: instanceof net/mcreator/jujutsucraft/entity/SukunaEntity
/*    */     //   124: ifne -> 143
/*    */     //   127: aload #7
/*    */     //   129: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
/*    */     //   132: ifne -> 143
/*    */     //   135: aload #7
/*    */     //   137: instanceof net/mcreator/jujutsucraft/entity/SukunaPerfectEntity
/*    */     //   140: ifeq -> 475
/*    */     //   143: iconst_0
/*    */     //   144: istore #8
/*    */     //   146: aload #7
/*    */     //   148: instanceof net/minecraft/world/entity/Mob
/*    */     //   151: ifeq -> 169
/*    */     //   154: aload #7
/*    */     //   156: checkcast net/minecraft/world/entity/Mob
/*    */     //   159: astore #18
/*    */     //   161: aload #18
/*    */     //   163: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   166: goto -> 170
/*    */     //   169: aconst_null
/*    */     //   170: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   173: ifeq -> 385
/*    */     //   176: aload #7
/*    */     //   178: instanceof net/minecraft/world/entity/Mob
/*    */     //   181: ifeq -> 199
/*    */     //   184: aload #7
/*    */     //   186: checkcast net/minecraft/world/entity/Mob
/*    */     //   189: astore #19
/*    */     //   191: aload #19
/*    */     //   193: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   196: goto -> 200
/*    */     //   199: aconst_null
/*    */     //   200: astore #22
/*    */     //   202: aload #22
/*    */     //   204: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   207: ifeq -> 242
/*    */     //   210: aload #22
/*    */     //   212: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   215: astore #20
/*    */     //   217: aload #20
/*    */     //   219: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   222: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   225: ifeq -> 242
/*    */     //   228: aload #20
/*    */     //   230: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   233: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   236: invokevirtual m_19564_ : ()I
/*    */     //   239: goto -> 243
/*    */     //   242: iconst_0
/*    */     //   243: aload #7
/*    */     //   245: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   248: ifeq -> 283
/*    */     //   251: aload #7
/*    */     //   253: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   256: astore #21
/*    */     //   258: aload #21
/*    */     //   260: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   263: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   266: ifeq -> 283
/*    */     //   269: aload #21
/*    */     //   271: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   274: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   277: invokevirtual m_19564_ : ()I
/*    */     //   280: goto -> 284
/*    */     //   283: iconst_0
/*    */     //   284: bipush #7
/*    */     //   286: isub
/*    */     //   287: if_icmple -> 385
/*    */     //   290: dload #11
/*    */     //   292: ldc2_w 300.0
/*    */     //   295: invokestatic min : (DD)D
/*    */     //   298: dstore #11
/*    */     //   300: aload #7
/*    */     //   302: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   305: ldc 'cnt_break'
/*    */     //   307: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   310: ldc2_w 3.0
/*    */     //   313: dcmpl
/*    */     //   314: ifle -> 385
/*    */     //   317: aload #7
/*    */     //   319: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   322: ldc 'cnt_break'
/*    */     //   324: dconst_0
/*    */     //   325: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   328: aload #7
/*    */     //   330: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   333: ifeq -> 382
/*    */     //   336: aload #7
/*    */     //   338: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   341: astore #22
/*    */     //   343: aload #22
/*    */     //   345: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   348: invokevirtual m_5776_ : ()Z
/*    */     //   351: ifne -> 382
/*    */     //   354: aload #22
/*    */     //   356: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   359: dup
/*    */     //   360: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   363: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   366: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   369: sipush #6000
/*    */     //   372: iconst_0
/*    */     //   373: iconst_0
/*    */     //   374: iconst_0
/*    */     //   375: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   378: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   381: pop
/*    */     //   382: iconst_1
/*    */     //   383: istore #8
/*    */     //   385: iload #8
/*    */     //   387: ifne -> 555
/*    */     //   390: aload #7
/*    */     //   392: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   395: ldc 'cnt_break'
/*    */     //   397: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   400: ldc2_w 3.0
/*    */     //   403: dcmpl
/*    */     //   404: ifle -> 555
/*    */     //   407: aload #7
/*    */     //   409: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   412: ldc 'cnt_break'
/*    */     //   414: dconst_0
/*    */     //   415: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   418: aload #7
/*    */     //   420: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   423: ifeq -> 472
/*    */     //   426: aload #7
/*    */     //   428: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   431: astore #18
/*    */     //   433: aload #18
/*    */     //   435: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   438: invokevirtual m_5776_ : ()Z
/*    */     //   441: ifne -> 472
/*    */     //   444: aload #18
/*    */     //   446: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   449: dup
/*    */     //   450: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   453: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   456: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   459: sipush #6000
/*    */     //   462: iconst_2
/*    */     //   463: iconst_0
/*    */     //   464: iconst_0
/*    */     //   465: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   468: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   471: pop
/*    */     //   472: goto -> 555
/*    */     //   475: aload #7
/*    */     //   477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   480: ldc 'cnt_break'
/*    */     //   482: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   485: dconst_1
/*    */     //   486: dcmpl
/*    */     //   487: ifle -> 555
/*    */     //   490: aload #7
/*    */     //   492: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   495: ldc 'cnt_break'
/*    */     //   497: dconst_0
/*    */     //   498: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   501: aload #7
/*    */     //   503: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   506: ifeq -> 555
/*    */     //   509: aload #7
/*    */     //   511: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   514: astore #18
/*    */     //   516: aload #18
/*    */     //   518: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   521: invokevirtual m_5776_ : ()Z
/*    */     //   524: ifne -> 555
/*    */     //   527: aload #18
/*    */     //   529: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   532: dup
/*    */     //   533: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   536: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   539: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   542: sipush #6000
/*    */     //   545: iconst_2
/*    */     //   546: iconst_0
/*    */     //   547: iconst_0
/*    */     //   548: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   551: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   554: pop
/*    */     //   555: aload #7
/*    */     //   557: instanceof net/minecraft/world/entity/player/Player
/*    */     //   560: ifeq -> 630
/*    */     //   563: aload #7
/*    */     //   565: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   568: aconst_null
/*    */     //   569: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   572: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   575: dup
/*    */     //   576: invokespecial <init> : ()V
/*    */     //   579: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   582: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   585: getfield PlayerCurseTechnique : D
/*    */     //   588: ldc2_w 15.0
/*    */     //   591: dcmpl
/*    */     //   592: ifeq -> 638
/*    */     //   595: aload #7
/*    */     //   597: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   600: aconst_null
/*    */     //   601: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   604: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   607: dup
/*    */     //   608: invokespecial <init> : ()V
/*    */     //   611: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   614: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   617: getfield PlayerCurseTechnique2 : D
/*    */     //   620: ldc2_w 15.0
/*    */     //   623: dcmpl
/*    */     //   624: ifne -> 648
/*    */     //   627: goto -> 638
/*    */     //   630: aload #7
/*    */     //   632: instanceof net/mcreator/jujutsucraft/entity/MahitoEntity
/*    */     //   635: ifeq -> 648
/*    */     //   638: dload #11
/*    */     //   640: ldc2_w 300.0
/*    */     //   643: invokestatic min : (DD)D
/*    */     //   646: dstore #11
/*    */     //   648: aload #7
/*    */     //   650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   653: ldc 'DomainDefeated'
/*    */     //   655: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   658: ifne -> 674
/*    */     //   661: aload #7
/*    */     //   663: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   666: ldc 'Failed'
/*    */     //   668: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   671: ifeq -> 688
/*    */     //   674: aload #7
/*    */     //   676: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   679: ldc 'DomainDefeated'
/*    */     //   681: iconst_0
/*    */     //   682: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   685: goto -> 694
/*    */     //   688: aload_0
/*    */     //   689: aload #7
/*    */     //   691: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   694: aload #7
/*    */     //   696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   699: ldc 'attack'
/*    */     //   701: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   704: ifne -> 718
/*    */     //   707: aload #7
/*    */     //   709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   712: ldc 'skill'
/*    */     //   714: dconst_0
/*    */     //   715: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   718: dconst_0
/*    */     //   719: dstore #15
/*    */     //   721: new java/util/concurrent/atomic/AtomicReference
/*    */     //   724: dup
/*    */     //   725: invokespecial <init> : ()V
/*    */     //   728: astore #18
/*    */     //   730: aload #7
/*    */     //   732: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   735: aconst_null
/*    */     //   736: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   739: aload #18
/*    */     //   741: dup
/*    */     //   742: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   745: pop
/*    */     //   746: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*    */     //   751: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*    */     //   754: aload #18
/*    */     //   756: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   759: ifnull -> 958
/*    */     //   762: iconst_0
/*    */     //   763: istore #19
/*    */     //   765: iload #19
/*    */     //   767: aload #18
/*    */     //   769: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   772: checkcast net/minecraftforge/items/IItemHandler
/*    */     //   775: invokeinterface getSlots : ()I
/*    */     //   780: if_icmpge -> 958
/*    */     //   783: aload #18
/*    */     //   785: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   788: checkcast net/minecraftforge/items/IItemHandler
/*    */     //   791: iload #19
/*    */     //   793: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
/*    */     //   798: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   801: astore #20
/*    */     //   803: aload #20
/*    */     //   805: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   808: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OKKOTSU_YUTA : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   811: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   814: if_acmpne -> 946
/*    */     //   817: aload #20
/*    */     //   819: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   822: ldc 'skill'
/*    */     //   824: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   827: dconst_0
/*    */     //   828: dcmpl
/*    */     //   829: ifeq -> 946
/*    */     //   832: aload #7
/*    */     //   834: astore #21
/*    */     //   836: aload #21
/*    */     //   838: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   841: invokevirtual m_5776_ : ()Z
/*    */     //   844: ifne -> 946
/*    */     //   847: aload #21
/*    */     //   849: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   852: ifnull -> 946
/*    */     //   855: aload #21
/*    */     //   857: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   860: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   863: new net/minecraft/commands/CommandSourceStack
/*    */     //   866: dup
/*    */     //   867: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   870: aload #21
/*    */     //   872: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   875: aload #21
/*    */     //   877: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   880: aload #21
/*    */     //   882: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   885: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   888: ifeq -> 902
/*    */     //   891: aload #21
/*    */     //   893: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   896: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   899: goto -> 903
/*    */     //   902: aconst_null
/*    */     //   903: iconst_4
/*    */     //   904: aload #21
/*    */     //   906: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   909: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   914: aload #21
/*    */     //   916: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   919: aload #21
/*    */     //   921: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   924: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   927: aload #21
/*    */     //   929: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   932: dload #15
/*    */     //   934: invokestatic round : (D)J
/*    */     //   937: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   942: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   945: pop
/*    */     //   946: dload #15
/*    */     //   948: dconst_1
/*    */     //   949: dadd
/*    */     //   950: dstore #15
/*    */     //   952: iinc #19, 1
/*    */     //   955: goto -> 765
/*    */     //   958: aload #7
/*    */     //   960: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   963: ldc_w 'skill_domain'
/*    */     //   966: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   969: ldc2_w 6.0
/*    */     //   972: dcmpl
/*    */     //   973: ifeq -> 1075
/*    */     //   976: aload #7
/*    */     //   978: instanceof net/minecraft/world/entity/player/Player
/*    */     //   981: ifeq -> 1051
/*    */     //   984: aload #7
/*    */     //   986: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   989: aconst_null
/*    */     //   990: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   993: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   996: dup
/*    */     //   997: invokespecial <init> : ()V
/*    */     //   1000: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   1003: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1006: getfield PlayerCurseTechnique : D
/*    */     //   1009: ldc2_w 6.0
/*    */     //   1012: dcmpl
/*    */     //   1013: ifeq -> 1075
/*    */     //   1016: aload #7
/*    */     //   1018: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   1021: aconst_null
/*    */     //   1022: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   1025: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1028: dup
/*    */     //   1029: invokespecial <init> : ()V
/*    */     //   1032: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   1035: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1038: getfield PlayerCurseTechnique2 : D
/*    */     //   1041: ldc2_w 6.0
/*    */     //   1044: dcmpl
/*    */     //   1045: ifne -> 1146
/*    */     //   1048: goto -> 1075
/*    */     //   1051: aload #7
/*    */     //   1053: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
/*    */     //   1056: ifne -> 1075
/*    */     //   1059: aload #7
/*    */     //   1061: instanceof net/mcreator/jujutsucraft/entity/FushiguroMegumiEntity
/*    */     //   1064: ifne -> 1075
/*    */     //   1067: aload #7
/*    */     //   1069: instanceof net/mcreator/jujutsucraft/entity/FushiguroMegumiShibuyaEntity
/*    */     //   1072: ifeq -> 1146
/*    */     //   1075: aload #7
/*    */     //   1077: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1080: ldc 'skill'
/*    */     //   1082: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1085: dstore #13
/*    */     //   1087: aload #7
/*    */     //   1089: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1092: ldc_w 'cnt4'
/*    */     //   1095: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1098: dstore #9
/*    */     //   1100: aload #7
/*    */     //   1102: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1105: ldc 'skill'
/*    */     //   1107: dconst_1
/*    */     //   1108: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1111: aload_0
/*    */     //   1112: dload_1
/*    */     //   1113: dload_3
/*    */     //   1114: dload #5
/*    */     //   1116: aload #7
/*    */     //   1118: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   1121: aload #7
/*    */     //   1123: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1126: ldc 'skill'
/*    */     //   1128: dload #13
/*    */     //   1130: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1133: aload #7
/*    */     //   1135: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1138: ldc_w 'cnt4'
/*    */     //   1141: dload #9
/*    */     //   1143: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1146: aload_0
/*    */     //   1147: dload_1
/*    */     //   1148: dload_3
/*    */     //   1149: dload #5
/*    */     //   1151: aload #7
/*    */     //   1153: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   1156: dload #11
/*    */     //   1158: ldc2_w 600.0
/*    */     //   1161: dcmpl
/*    */     //   1162: iflt -> 1179
/*    */     //   1165: iconst_1
/*    */     //   1166: aload #7
/*    */     //   1168: <illegal opcode> run : (Lnet/minecraft/world/entity/Entity;)Ljava/lang/Runnable;
/*    */     //   1173: invokestatic queueServerWork : (ILjava/lang/Runnable;)V
/*    */     //   1176: goto -> 1213
/*    */     //   1179: dload #11
/*    */     //   1181: ldc2_w 300.0
/*    */     //   1184: dcmpl
/*    */     //   1185: iflt -> 1202
/*    */     //   1188: iconst_1
/*    */     //   1189: aload #7
/*    */     //   1191: <illegal opcode> run : (Lnet/minecraft/world/entity/Entity;)Ljava/lang/Runnable;
/*    */     //   1196: invokestatic queueServerWork : (ILjava/lang/Runnable;)V
/*    */     //   1199: goto -> 1213
/*    */     //   1202: iconst_1
/*    */     //   1203: aload #7
/*    */     //   1205: <illegal opcode> run : (Lnet/minecraft/world/entity/Entity;)Ljava/lang/Runnable;
/*    */     //   1210: invokestatic queueServerWork : (ILjava/lang/Runnable;)V
/*    */     //   1213: iconst_1
/*    */     //   1214: aload #7
/*    */     //   1216: <illegal opcode> run : (Lnet/minecraft/world/entity/Entity;)Ljava/lang/Runnable;
/*    */     //   1221: invokestatic queueServerWork : (ILjava/lang/Runnable;)V
/*    */     //   1224: aload #7
/*    */     //   1226: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1229: ldc_w 'select'
/*    */     //   1232: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1235: dconst_0
/*    */     //   1236: dcmpl
/*    */     //   1237: ifeq -> 1293
/*    */     //   1240: aload #7
/*    */     //   1242: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1245: ldc_w 'select'
/*    */     //   1248: dconst_0
/*    */     //   1249: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1252: aload #7
/*    */     //   1254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1257: ldc 'skill'
/*    */     //   1259: dconst_0
/*    */     //   1260: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1263: aload #7
/*    */     //   1265: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1268: ifeq -> 1293
/*    */     //   1271: aload #7
/*    */     //   1273: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1276: astore #18
/*    */     //   1278: aload #18
/*    */     //   1280: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1283: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1286: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1289: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1292: pop
/*    */     //   1293: aload #7
/*    */     //   1295: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1298: ldc_w 'dust_amount'
/*    */     //   1301: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1304: dconst_0
/*    */     //   1305: dcmpl
/*    */     //   1306: ifeq -> 1373
/*    */     //   1309: aload #7
/*    */     //   1311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1314: ldc_w 'dust_amount'
/*    */     //   1317: dconst_0
/*    */     //   1318: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1321: ldc_w ''
/*    */     //   1324: astore #18
/*    */     //   1326: aload #7
/*    */     //   1328: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   1331: aconst_null
/*    */     //   1332: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   1335: aload #18
/*    */     //   1337: aload #7
/*    */     //   1339: <illegal opcode> accept : (Ljava/lang/String;Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*    */     //   1344: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*    */     //   1347: ldc_w ''
/*    */     //   1350: astore #18
/*    */     //   1352: aload #7
/*    */     //   1354: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   1357: aconst_null
/*    */     //   1358: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   1361: aload #18
/*    */     //   1363: aload #7
/*    */     //   1365: <illegal opcode> accept : (Ljava/lang/String;Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*    */     //   1370: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*    */     //   1373: aload #7
/*    */     //   1375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1378: ldc_w 'skill_domain'
/*    */     //   1381: dconst_0
/*    */     //   1382: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1385: aload #7
/*    */     //   1387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1390: ldc 'Failed'
/*    */     //   1392: iconst_0
/*    */     //   1393: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1396: aload #7
/*    */     //   1398: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1401: ldc_w 'Cover'
/*    */     //   1404: iconst_0
/*    */     //   1405: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1408: iconst_1
/*    */     //   1409: istore #18
/*    */     //   1411: aload #7
/*    */     //   1413: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   1416: aconst_null
/*    */     //   1417: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   1420: iload #18
/*    */     //   1422: aload #7
/*    */     //   1424: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*    */     //   1429: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*    */     //   1432: aload_0
/*    */     //   1433: dload_1
/*    */     //   1434: dload_3
/*    */     //   1435: dload #5
/*    */     //   1437: aload #7
/*    */     //   1439: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   1442: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #37	-> 0
/*    */     //   #38	-> 5
/*    */     //   #39	-> 6
/*    */     //   #40	-> 9
/*    */     //   #41	-> 12
/*    */     //   #42	-> 15
/*    */     //   #43	-> 18
/*    */     //   #44	-> 21
/*    */     //   #45	-> 53
/*    */     //   #55	-> 62
/*    */     //   #56	-> 68
/*    */     //   #58	-> 76
/*    */     //   #59	-> 81
/*    */     //   #60	-> 89
/*    */     //   #61	-> 111
/*    */     //   #62	-> 143
/*    */     //   #63	-> 146
/*    */     //   #64	-> 176
/*    */     //   #65	-> 228
/*    */     //   #66	-> 242
/*    */     //   #67	-> 290
/*    */     //   #68	-> 300
/*    */     //   #69	-> 317
/*    */     //   #70	-> 328
/*    */     //   #71	-> 354
/*    */     //   #72	-> 382
/*    */     //   #76	-> 385
/*    */     //   #77	-> 390
/*    */     //   #78	-> 407
/*    */     //   #79	-> 418
/*    */     //   #80	-> 444
/*    */     //   #84	-> 475
/*    */     //   #85	-> 490
/*    */     //   #86	-> 501
/*    */     //   #87	-> 527
/*    */     //   #91	-> 555
/*    */     //   #92	-> 569
/*    */     //   #93	-> 601
/*    */     //   #95	-> 638
/*    */     //   #98	-> 648
/*    */     //   #99	-> 674
/*    */     //   #101	-> 688
/*    */     //   #103	-> 694
/*    */     //   #104	-> 707
/*    */     //   #106	-> 718
/*    */     //   #108	-> 721
/*    */     //   #109	-> 730
/*    */     //   #110	-> 754
/*    */     //   #111	-> 762
/*    */     //   #112	-> 783
/*    */     //   #113	-> 803
/*    */     //   #114	-> 817
/*    */     //   #116	-> 832
/*    */     //   #117	-> 836
/*    */     //   #118	-> 855
/*    */     //   #119	-> 880
/*    */     //   #120	-> 934
/*    */     //   #118	-> 942
/*    */     //   #125	-> 946
/*    */     //   #111	-> 952
/*    */     //   #129	-> 958
/*    */     //   #130	-> 990
/*    */     //   #131	-> 1022
/*    */     //   #133	-> 1075
/*    */     //   #134	-> 1087
/*    */     //   #135	-> 1100
/*    */     //   #136	-> 1111
/*    */     //   #137	-> 1121
/*    */     //   #138	-> 1133
/*    */     //   #140	-> 1146
/*    */     //   #141	-> 1156
/*    */     //   #142	-> 1165
/*    */     //   #149	-> 1179
/*    */     //   #150	-> 1188
/*    */     //   #158	-> 1202
/*    */     //   #166	-> 1213
/*    */     //   #186	-> 1224
/*    */     //   #187	-> 1240
/*    */     //   #188	-> 1252
/*    */     //   #189	-> 1263
/*    */     //   #190	-> 1278
/*    */     //   #192	-> 1293
/*    */     //   #193	-> 1309
/*    */     //   #195	-> 1321
/*    */     //   #196	-> 1326
/*    */     //   #202	-> 1347
/*    */     //   #203	-> 1352
/*    */     //   #209	-> 1373
/*    */     //   #210	-> 1385
/*    */     //   #211	-> 1396
/*    */     //   #213	-> 1408
/*    */     //   #214	-> 1411
/*    */     //   #219	-> 1432
/*    */     //   #221	-> 1442
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   36	17	17	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   161	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   191	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   217	25	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   258	25	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   343	39	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   433	39	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   516	39	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   836	110	21	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   803	149	20	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
/*    */     //   765	193	19	_idx	I
/*    */     //   730	228	18	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
/*    */     //   1278	15	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1326	21	18	_setval	Ljava/lang/String;
/*    */     //   1352	21	18	_setval	Ljava/lang/String;
/*    */     //   1411	21	18	_setval	Z
/*    */     //   0	1443	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	1443	1	x	D
/*    */     //   0	1443	3	y	D
/*    */     //   0	1443	5	z	D
/*    */     //   0	1443	7	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   9	1434	8	logic_a	Z
/*    */     //   12	1431	9	old_cnt4	D
/*    */     //   15	1428	11	num_timer	D
/*    */     //   18	1425	13	old_skill	D
/*    */     //   21	1422	15	NUM1	D
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   730	228	18	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DomainExpansionEffectExpiresProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */