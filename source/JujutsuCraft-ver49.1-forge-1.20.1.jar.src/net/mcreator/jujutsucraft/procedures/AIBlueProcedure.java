/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.level.GameType;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class AIBlueProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload #7
/*     */     //   2: ifnonnull -> 6
/*     */     //   5: return
/*     */     //   6: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   9: astore #8
/*     */     //   11: aconst_null
/*     */     //   12: astore #9
/*     */     //   14: iconst_0
/*     */     //   15: istore #10
/*     */     //   17: iconst_0
/*     */     //   18: istore #11
/*     */     //   20: dconst_0
/*     */     //   21: dstore #12
/*     */     //   23: dconst_0
/*     */     //   24: dstore #14
/*     */     //   26: dconst_0
/*     */     //   27: dstore #16
/*     */     //   29: dconst_0
/*     */     //   30: dstore #18
/*     */     //   32: dconst_0
/*     */     //   33: dstore #20
/*     */     //   35: dconst_0
/*     */     //   36: dstore #22
/*     */     //   38: dconst_0
/*     */     //   39: dstore #24
/*     */     //   41: dconst_0
/*     */     //   42: dstore #26
/*     */     //   44: dconst_0
/*     */     //   45: dstore #28
/*     */     //   47: dconst_0
/*     */     //   48: dstore #30
/*     */     //   50: dconst_0
/*     */     //   51: dstore #32
/*     */     //   53: dconst_0
/*     */     //   54: dstore #34
/*     */     //   56: dconst_0
/*     */     //   57: dstore #36
/*     */     //   59: aload_0
/*     */     //   60: aload #7
/*     */     //   62: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   65: aload_0
/*     */     //   66: aload #7
/*     */     //   68: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   71: ifeq -> 90
/*     */     //   74: aload_0
/*     */     //   75: aload #7
/*     */     //   77: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   80: ldc 'OWNER_UUID'
/*     */     //   82: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   85: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*     */     //   88: astore #9
/*     */     //   90: aload #7
/*     */     //   92: instanceof net/mcreator/jujutsucraft/entity/BlackHoleEntity
/*     */     //   95: ifeq -> 524
/*     */     //   98: aload #7
/*     */     //   100: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   103: ifeq -> 153
/*     */     //   106: aload #7
/*     */     //   108: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   111: astore #38
/*     */     //   113: aload #38
/*     */     //   115: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   118: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   121: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   124: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   127: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   130: ifeq -> 153
/*     */     //   133: aload #38
/*     */     //   135: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   138: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   141: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   144: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   147: invokevirtual m_22115_ : ()D
/*     */     //   150: goto -> 154
/*     */     //   153: dconst_0
/*     */     //   154: ldc2_w 64.0
/*     */     //   157: dcmpg
/*     */     //   158: ifge -> 279
/*     */     //   161: aload #7
/*     */     //   163: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   166: ifeq -> 279
/*     */     //   169: aload #7
/*     */     //   171: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   174: astore #39
/*     */     //   176: aload #39
/*     */     //   178: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   181: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   184: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   187: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   190: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   193: ifeq -> 279
/*     */     //   196: aload #39
/*     */     //   198: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   201: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   204: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   207: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   210: aload #7
/*     */     //   212: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   215: ifeq -> 265
/*     */     //   218: aload #7
/*     */     //   220: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   223: astore #40
/*     */     //   225: aload #40
/*     */     //   227: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   230: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   233: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   236: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   239: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   242: ifeq -> 265
/*     */     //   245: aload #40
/*     */     //   247: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   250: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   253: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   256: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   259: invokevirtual m_22115_ : ()D
/*     */     //   262: goto -> 266
/*     */     //   265: dconst_0
/*     */     //   266: ldc2_w 0.8
/*     */     //   269: dadd
/*     */     //   270: ldc2_w 64.0
/*     */     //   273: invokestatic min : (DD)D
/*     */     //   276: invokevirtual m_22100_ : (D)V
/*     */     //   279: aload #7
/*     */     //   281: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   284: ifeq -> 334
/*     */     //   287: aload #7
/*     */     //   289: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   292: astore #38
/*     */     //   294: aload #38
/*     */     //   296: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   299: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   302: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   305: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   308: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   311: ifeq -> 334
/*     */     //   314: aload #38
/*     */     //   316: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   319: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   322: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   325: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   328: invokevirtual m_22115_ : ()D
/*     */     //   331: goto -> 335
/*     */     //   334: dconst_0
/*     */     //   335: ldc2_w 10.0
/*     */     //   338: dmul
/*     */     //   339: dstore #20
/*     */     //   341: aload_0
/*     */     //   342: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   345: ifeq -> 396
/*     */     //   348: aload_0
/*     */     //   349: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   352: astore #38
/*     */     //   354: aload #38
/*     */     //   356: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   359: dload_1
/*     */     //   360: dload_3
/*     */     //   361: dload #5
/*     */     //   363: dload #20
/*     */     //   365: d2i
/*     */     //   366: dload #20
/*     */     //   368: ldc2_w 0.05
/*     */     //   371: dmul
/*     */     //   372: dload #20
/*     */     //   374: ldc2_w 0.05
/*     */     //   377: dmul
/*     */     //   378: dload #20
/*     */     //   380: ldc2_w 0.05
/*     */     //   383: dmul
/*     */     //   384: dconst_1
/*     */     //   385: dload #20
/*     */     //   387: ldc2_w 0.02
/*     */     //   390: dmul
/*     */     //   391: dadd
/*     */     //   392: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   395: pop
/*     */     //   396: aload_0
/*     */     //   397: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   400: ifeq -> 451
/*     */     //   403: aload_0
/*     */     //   404: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   407: astore #38
/*     */     //   409: aload #38
/*     */     //   411: getstatic net/minecraft/core/particles/ParticleTypes.f_123799_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   414: dload_1
/*     */     //   415: dload_3
/*     */     //   416: dload #5
/*     */     //   418: dload #20
/*     */     //   420: d2i
/*     */     //   421: dload #20
/*     */     //   423: ldc2_w 0.05
/*     */     //   426: dmul
/*     */     //   427: dload #20
/*     */     //   429: ldc2_w 0.05
/*     */     //   432: dmul
/*     */     //   433: dload #20
/*     */     //   435: ldc2_w 0.05
/*     */     //   438: dmul
/*     */     //   439: dconst_1
/*     */     //   440: dload #20
/*     */     //   442: ldc2_w 0.02
/*     */     //   445: dmul
/*     */     //   446: dadd
/*     */     //   447: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   450: pop
/*     */     //   451: aload #9
/*     */     //   453: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   456: ifeq -> 524
/*     */     //   459: aload #9
/*     */     //   461: new net/minecraft/world/phys/Vec3
/*     */     //   464: dup
/*     */     //   465: dconst_0
/*     */     //   466: dconst_0
/*     */     //   467: dconst_0
/*     */     //   468: invokespecial <init> : (DDD)V
/*     */     //   471: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   474: aload #9
/*     */     //   476: astore #38
/*     */     //   478: aload #38
/*     */     //   480: dload_1
/*     */     //   481: dload_3
/*     */     //   482: dload #5
/*     */     //   484: invokevirtual m_6021_ : (DDD)V
/*     */     //   487: aload #38
/*     */     //   489: instanceof net/minecraft/server/level/ServerPlayer
/*     */     //   492: ifeq -> 524
/*     */     //   495: aload #38
/*     */     //   497: checkcast net/minecraft/server/level/ServerPlayer
/*     */     //   500: astore #39
/*     */     //   502: aload #39
/*     */     //   504: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
/*     */     //   507: dload_1
/*     */     //   508: dload_3
/*     */     //   509: dload #5
/*     */     //   511: aload #38
/*     */     //   513: invokevirtual m_146908_ : ()F
/*     */     //   516: aload #38
/*     */     //   518: invokevirtual m_146909_ : ()F
/*     */     //   521: invokevirtual m_9774_ : (DDDFF)V
/*     */     //   524: aload #7
/*     */     //   526: instanceof net/mcreator/jujutsucraft/entity/BlueEntity
/*     */     //   529: ifeq -> 559
/*     */     //   532: aload #7
/*     */     //   534: checkcast net/mcreator/jujutsucraft/entity/BlueEntity
/*     */     //   537: astore #38
/*     */     //   539: aload #38
/*     */     //   541: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*     */     //   544: getstatic net/mcreator/jujutsucraft/entity/BlueEntity.DATA_flag_start : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*     */     //   547: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*     */     //   550: checkcast java/lang/Boolean
/*     */     //   553: invokevirtual booleanValue : ()Z
/*     */     //   556: ifne -> 567
/*     */     //   559: aload #7
/*     */     //   561: instanceof net/mcreator/jujutsucraft/entity/BlueEntity
/*     */     //   564: ifne -> 3846
/*     */     //   567: aload #7
/*     */     //   569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   572: ldc 'circle'
/*     */     //   574: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   577: ifeq -> 1148
/*     */     //   580: aload #7
/*     */     //   582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   585: ldc 'NameRanged_ranged'
/*     */     //   587: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   590: dconst_0
/*     */     //   591: dcmpl
/*     */     //   592: ifeq -> 797
/*     */     //   595: aload #9
/*     */     //   597: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   600: ifeq -> 797
/*     */     //   603: aload #7
/*     */     //   605: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   608: ldc 'NameRanged_ranged'
/*     */     //   610: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   613: aload #9
/*     */     //   615: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   618: ldc 'NameRanged'
/*     */     //   620: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   623: dcmpl
/*     */     //   624: ifne -> 797
/*     */     //   627: aload #9
/*     */     //   629: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   632: new net/minecraft/world/level/ClipContext
/*     */     //   635: dup
/*     */     //   636: aload #9
/*     */     //   638: fconst_1
/*     */     //   639: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   642: aload #9
/*     */     //   644: fconst_1
/*     */     //   645: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   648: aload #9
/*     */     //   650: fconst_1
/*     */     //   651: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   654: dconst_0
/*     */     //   655: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   658: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   661: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   664: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   667: aload #9
/*     */     //   669: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   672: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   675: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   678: invokevirtual m_123341_ : ()I
/*     */     //   681: i2d
/*     */     //   682: aload #9
/*     */     //   684: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   687: new net/minecraft/world/level/ClipContext
/*     */     //   690: dup
/*     */     //   691: aload #9
/*     */     //   693: fconst_1
/*     */     //   694: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   697: aload #9
/*     */     //   699: fconst_1
/*     */     //   700: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   703: aload #9
/*     */     //   705: fconst_1
/*     */     //   706: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   709: dconst_0
/*     */     //   710: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   713: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   716: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   719: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   722: aload #9
/*     */     //   724: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   727: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   730: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   733: invokevirtual m_123342_ : ()I
/*     */     //   736: i2d
/*     */     //   737: aload #9
/*     */     //   739: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   742: new net/minecraft/world/level/ClipContext
/*     */     //   745: dup
/*     */     //   746: aload #9
/*     */     //   748: fconst_1
/*     */     //   749: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   752: aload #9
/*     */     //   754: fconst_1
/*     */     //   755: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   758: aload #9
/*     */     //   760: fconst_1
/*     */     //   761: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   764: dconst_0
/*     */     //   765: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   768: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   771: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   774: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   777: aload #9
/*     */     //   779: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   782: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   785: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   788: invokevirtual m_123343_ : ()I
/*     */     //   791: i2d
/*     */     //   792: aload #7
/*     */     //   794: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   797: aload #7
/*     */     //   799: astore #39
/*     */     //   801: aload #39
/*     */     //   803: aload #7
/*     */     //   805: invokevirtual m_146908_ : ()F
/*     */     //   808: ldc_w 90.0
/*     */     //   811: fadd
/*     */     //   812: invokevirtual m_146922_ : (F)V
/*     */     //   815: aload #39
/*     */     //   817: aload #7
/*     */     //   819: invokevirtual m_146909_ : ()F
/*     */     //   822: invokevirtual m_146926_ : (F)V
/*     */     //   825: aload #39
/*     */     //   827: aload #39
/*     */     //   829: invokevirtual m_146908_ : ()F
/*     */     //   832: invokevirtual m_5618_ : (F)V
/*     */     //   835: aload #39
/*     */     //   837: aload #39
/*     */     //   839: invokevirtual m_146908_ : ()F
/*     */     //   842: invokevirtual m_5616_ : (F)V
/*     */     //   845: aload #39
/*     */     //   847: aload #39
/*     */     //   849: invokevirtual m_146908_ : ()F
/*     */     //   852: putfield f_19859_ : F
/*     */     //   855: aload #39
/*     */     //   857: aload #39
/*     */     //   859: invokevirtual m_146909_ : ()F
/*     */     //   862: putfield f_19860_ : F
/*     */     //   865: aload #39
/*     */     //   867: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   870: ifeq -> 900
/*     */     //   873: aload #39
/*     */     //   875: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   878: astore #40
/*     */     //   880: aload #40
/*     */     //   882: aload #40
/*     */     //   884: invokevirtual m_146908_ : ()F
/*     */     //   887: putfield f_20884_ : F
/*     */     //   890: aload #40
/*     */     //   892: aload #40
/*     */     //   894: invokevirtual m_146908_ : ()F
/*     */     //   897: putfield f_20886_ : F
/*     */     //   900: aload #7
/*     */     //   902: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   905: ldc_w 'free'
/*     */     //   908: iconst_1
/*     */     //   909: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   912: aload #7
/*     */     //   914: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   917: new net/minecraft/world/level/ClipContext
/*     */     //   920: dup
/*     */     //   921: aload #7
/*     */     //   923: fconst_1
/*     */     //   924: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   927: aload #7
/*     */     //   929: fconst_1
/*     */     //   930: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   933: aload #7
/*     */     //   935: fconst_1
/*     */     //   936: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   939: ldc2_w 24.0
/*     */     //   942: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   945: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   948: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   951: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   954: aload #7
/*     */     //   956: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   959: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   962: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   965: invokevirtual m_123341_ : ()I
/*     */     //   968: i2d
/*     */     //   969: aload #7
/*     */     //   971: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   974: new net/minecraft/world/level/ClipContext
/*     */     //   977: dup
/*     */     //   978: aload #7
/*     */     //   980: fconst_1
/*     */     //   981: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   984: aload #7
/*     */     //   986: fconst_1
/*     */     //   987: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   990: aload #7
/*     */     //   992: fconst_1
/*     */     //   993: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   996: ldc2_w 24.0
/*     */     //   999: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1002: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1005: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   1008: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   1011: aload #7
/*     */     //   1013: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1016: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   1019: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1022: invokevirtual m_123342_ : ()I
/*     */     //   1025: i2d
/*     */     //   1026: aload #7
/*     */     //   1028: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1031: new net/minecraft/world/level/ClipContext
/*     */     //   1034: dup
/*     */     //   1035: aload #7
/*     */     //   1037: fconst_1
/*     */     //   1038: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1041: aload #7
/*     */     //   1043: fconst_1
/*     */     //   1044: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1047: aload #7
/*     */     //   1049: fconst_1
/*     */     //   1050: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1053: ldc2_w 24.0
/*     */     //   1056: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1059: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1062: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   1065: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   1068: aload #7
/*     */     //   1070: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1073: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   1076: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1079: invokevirtual m_123343_ : ()I
/*     */     //   1082: i2d
/*     */     //   1083: aload #7
/*     */     //   1085: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   1088: aload #7
/*     */     //   1090: new net/minecraft/world/phys/Vec3
/*     */     //   1093: dup
/*     */     //   1094: aload #7
/*     */     //   1096: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1099: ldc_w 'x_power'
/*     */     //   1102: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1105: ldc2_w 0.4
/*     */     //   1108: dmul
/*     */     //   1109: aload #7
/*     */     //   1111: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1114: ldc_w 'y_power'
/*     */     //   1117: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1120: ldc2_w 0.4
/*     */     //   1123: dmul
/*     */     //   1124: aload #7
/*     */     //   1126: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1129: ldc_w 'z_power'
/*     */     //   1132: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1135: ldc2_w 0.4
/*     */     //   1138: dmul
/*     */     //   1139: invokespecial <init> : (DDD)V
/*     */     //   1142: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   1145: goto -> 1199
/*     */     //   1148: aload #7
/*     */     //   1150: new net/minecraft/world/phys/Vec3
/*     */     //   1153: dup
/*     */     //   1154: aload #7
/*     */     //   1156: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1159: ldc_w 'x_power'
/*     */     //   1162: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1165: dconst_0
/*     */     //   1166: dmul
/*     */     //   1167: aload #7
/*     */     //   1169: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1172: ldc_w 'y_power'
/*     */     //   1175: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1178: dconst_0
/*     */     //   1179: dmul
/*     */     //   1180: aload #7
/*     */     //   1182: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1185: ldc_w 'z_power'
/*     */     //   1188: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1191: dconst_0
/*     */     //   1192: dmul
/*     */     //   1193: invokespecial <init> : (DDD)V
/*     */     //   1196: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   1199: dconst_1
/*     */     //   1200: aload #7
/*     */     //   1202: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1205: ldc_w 'cnt6'
/*     */     //   1208: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1211: ldc2_w 0.1
/*     */     //   1214: dmul
/*     */     //   1215: dadd
/*     */     //   1216: dstore #24
/*     */     //   1218: aload #7
/*     */     //   1220: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1223: ldc_w 'cnt1'
/*     */     //   1226: aload #7
/*     */     //   1228: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1231: ldc_w 'cnt1'
/*     */     //   1234: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1237: dconst_1
/*     */     //   1238: dadd
/*     */     //   1239: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1242: aload #7
/*     */     //   1244: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1247: ldc_w 'cnt2'
/*     */     //   1250: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1253: dconst_0
/*     */     //   1254: dcmpl
/*     */     //   1255: ifne -> 1516
/*     */     //   1258: aload #7
/*     */     //   1260: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1263: ldc_w 'cnt2'
/*     */     //   1266: dconst_1
/*     */     //   1267: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1270: aload_0
/*     */     //   1271: instanceof net/minecraft/world/level/Level
/*     */     //   1274: ifeq -> 1381
/*     */     //   1277: aload_0
/*     */     //   1278: checkcast net/minecraft/world/level/Level
/*     */     //   1281: astore #39
/*     */     //   1283: aload #39
/*     */     //   1285: invokevirtual m_5776_ : ()Z
/*     */     //   1288: ifne -> 1339
/*     */     //   1291: aload #39
/*     */     //   1293: aconst_null
/*     */     //   1294: dload_1
/*     */     //   1295: dload_3
/*     */     //   1296: dload #5
/*     */     //   1298: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   1301: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1304: new net/minecraft/resources/ResourceLocation
/*     */     //   1307: dup
/*     */     //   1308: ldc_w 'block.end_gateway.spawn'
/*     */     //   1311: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1314: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1319: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1322: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1325: ldc2_w 1.5
/*     */     //   1328: dload #24
/*     */     //   1330: dadd
/*     */     //   1331: d2f
/*     */     //   1332: fconst_1
/*     */     //   1333: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   1336: goto -> 1381
/*     */     //   1339: aload #39
/*     */     //   1341: dload_1
/*     */     //   1342: dload_3
/*     */     //   1343: dload #5
/*     */     //   1345: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1348: new net/minecraft/resources/ResourceLocation
/*     */     //   1351: dup
/*     */     //   1352: ldc_w 'block.end_gateway.spawn'
/*     */     //   1355: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1358: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1363: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1366: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1369: ldc2_w 1.5
/*     */     //   1372: dload #24
/*     */     //   1374: dadd
/*     */     //   1375: d2f
/*     */     //   1376: fconst_1
/*     */     //   1377: iconst_0
/*     */     //   1378: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   1381: aload_0
/*     */     //   1382: instanceof net/minecraft/world/level/Level
/*     */     //   1385: ifeq -> 1496
/*     */     //   1388: aload_0
/*     */     //   1389: checkcast net/minecraft/world/level/Level
/*     */     //   1392: astore #39
/*     */     //   1394: aload #39
/*     */     //   1396: invokevirtual m_5776_ : ()Z
/*     */     //   1399: ifne -> 1452
/*     */     //   1402: aload #39
/*     */     //   1404: aconst_null
/*     */     //   1405: dload_1
/*     */     //   1406: dload_3
/*     */     //   1407: dload #5
/*     */     //   1409: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   1412: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1415: new net/minecraft/resources/ResourceLocation
/*     */     //   1418: dup
/*     */     //   1419: ldc_w 'block.end_gateway.spawn'
/*     */     //   1422: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1425: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1430: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1433: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1436: ldc2_w 1.5
/*     */     //   1439: dload #24
/*     */     //   1441: dadd
/*     */     //   1442: d2f
/*     */     //   1443: ldc_w 0.5
/*     */     //   1446: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   1449: goto -> 1496
/*     */     //   1452: aload #39
/*     */     //   1454: dload_1
/*     */     //   1455: dload_3
/*     */     //   1456: dload #5
/*     */     //   1458: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1461: new net/minecraft/resources/ResourceLocation
/*     */     //   1464: dup
/*     */     //   1465: ldc_w 'block.end_gateway.spawn'
/*     */     //   1468: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1471: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1476: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1479: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1482: ldc2_w 1.5
/*     */     //   1485: dload #24
/*     */     //   1487: dadd
/*     */     //   1488: d2f
/*     */     //   1489: ldc_w 0.5
/*     */     //   1492: iconst_0
/*     */     //   1493: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   1496: aload #7
/*     */     //   1498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1501: ldc_w 'cnt_bullet_hit'
/*     */     //   1504: ldc2_w 15.0
/*     */     //   1507: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1510: aload_0
/*     */     //   1511: aload #7
/*     */     //   1513: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1516: aload #7
/*     */     //   1518: invokevirtual m_20185_ : ()D
/*     */     //   1521: dstore #14
/*     */     //   1523: aload #7
/*     */     //   1525: invokevirtual m_20186_ : ()D
/*     */     //   1528: dstore #28
/*     */     //   1530: aload #7
/*     */     //   1532: invokevirtual m_20189_ : ()D
/*     */     //   1535: dstore #16
/*     */     //   1537: aload #7
/*     */     //   1539: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1542: ldc_w 'cnt1'
/*     */     //   1545: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1548: ldc2_w 2.0
/*     */     //   1551: drem
/*     */     //   1552: dconst_1
/*     */     //   1553: dcmpl
/*     */     //   1554: ifne -> 1796
/*     */     //   1557: aload #7
/*     */     //   1559: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1562: ifeq -> 1597
/*     */     //   1565: aload #7
/*     */     //   1567: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1570: astore #39
/*     */     //   1572: aload #39
/*     */     //   1574: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   1577: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1580: ifeq -> 1597
/*     */     //   1583: aload #39
/*     */     //   1585: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   1588: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   1591: invokevirtual m_19564_ : ()I
/*     */     //   1594: goto -> 1598
/*     */     //   1597: iconst_0
/*     */     //   1598: bipush #30
/*     */     //   1600: invokestatic min : (II)I
/*     */     //   1603: i2d
/*     */     //   1604: ldc2_w 0.0333
/*     */     //   1607: dmul
/*     */     //   1608: dstore #12
/*     */     //   1610: aload #7
/*     */     //   1612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1615: ldc_w 'knockback'
/*     */     //   1618: ldc2_w -1.0
/*     */     //   1621: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1624: aload #7
/*     */     //   1626: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1629: ldc_w 'BlockRange'
/*     */     //   1632: ldc2_w 7.0
/*     */     //   1635: dload #24
/*     */     //   1637: dmul
/*     */     //   1638: aload #7
/*     */     //   1640: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1643: ldc_w 'cnt1'
/*     */     //   1646: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1649: ldc2_w 0.5
/*     */     //   1652: dmul
/*     */     //   1653: invokestatic min : (DD)D
/*     */     //   1656: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1659: aload #7
/*     */     //   1661: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1664: ldc_w 'BlockDamage'
/*     */     //   1667: ldc2_w 5.0
/*     */     //   1670: dload #12
/*     */     //   1672: ldc2_w 0.01
/*     */     //   1675: dadd
/*     */     //   1676: dmul
/*     */     //   1677: dload #24
/*     */     //   1679: dmul
/*     */     //   1680: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1683: aload #7
/*     */     //   1685: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1688: ldc_w 'noParticle'
/*     */     //   1691: aload #7
/*     */     //   1693: instanceof net/mcreator/jujutsucraft/entity/BlackHoleEntity
/*     */     //   1696: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1699: aload_0
/*     */     //   1700: dload #14
/*     */     //   1702: dload #28
/*     */     //   1704: dload #16
/*     */     //   1706: aload #7
/*     */     //   1708: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   1711: aload #7
/*     */     //   1713: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1716: ldc_w 'BlockRange'
/*     */     //   1719: ldc2_w 9.0
/*     */     //   1722: dload #24
/*     */     //   1724: dmul
/*     */     //   1725: aload #7
/*     */     //   1727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1730: ldc_w 'cnt1'
/*     */     //   1733: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1736: dconst_1
/*     */     //   1737: dmul
/*     */     //   1738: invokestatic min : (DD)D
/*     */     //   1741: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1744: aload #7
/*     */     //   1746: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1749: ldc_w 'BlockDamage'
/*     */     //   1752: ldc2_w 2.5
/*     */     //   1755: dload #12
/*     */     //   1757: ldc2_w 0.01
/*     */     //   1760: dadd
/*     */     //   1761: dmul
/*     */     //   1762: dload #24
/*     */     //   1764: dmul
/*     */     //   1765: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1768: aload #7
/*     */     //   1770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1773: ldc_w 'noParticle'
/*     */     //   1776: aload #7
/*     */     //   1778: instanceof net/mcreator/jujutsucraft/entity/BlackHoleEntity
/*     */     //   1781: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1784: aload_0
/*     */     //   1785: dload #14
/*     */     //   1787: dload #28
/*     */     //   1789: dload #16
/*     */     //   1791: aload #7
/*     */     //   1793: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   1796: dconst_1
/*     */     //   1797: dstore #18
/*     */     //   1799: iconst_0
/*     */     //   1800: istore #10
/*     */     //   1802: iconst_0
/*     */     //   1803: istore #39
/*     */     //   1805: iload #39
/*     */     //   1807: iconst_5
/*     */     //   1808: if_icmpge -> 3115
/*     */     //   1811: aload #7
/*     */     //   1813: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1816: ldc_w 'Range'
/*     */     //   1819: ldc2_w 45.0
/*     */     //   1822: dload #18
/*     */     //   1824: dmul
/*     */     //   1825: dload #24
/*     */     //   1827: dmul
/*     */     //   1828: ldc2_w 75.0
/*     */     //   1831: invokestatic min : (DD)D
/*     */     //   1834: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1837: aload #7
/*     */     //   1839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1842: ldc_w 'knockback'
/*     */     //   1845: ldc2_w -5.0
/*     */     //   1848: ldc2_w 1.2
/*     */     //   1851: dload #18
/*     */     //   1853: dsub
/*     */     //   1854: dmul
/*     */     //   1855: dload #24
/*     */     //   1857: dmul
/*     */     //   1858: ldc2_w -8.0
/*     */     //   1861: invokestatic max : (DD)D
/*     */     //   1864: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1867: new net/minecraft/world/phys/Vec3
/*     */     //   1870: dup
/*     */     //   1871: dload_1
/*     */     //   1872: dload_3
/*     */     //   1873: dload #5
/*     */     //   1875: invokespecial <init> : (DDD)V
/*     */     //   1878: astore #40
/*     */     //   1880: aload_0
/*     */     //   1881: ldc net/minecraft/world/entity/Entity
/*     */     //   1883: new net/minecraft/world/phys/AABB
/*     */     //   1886: dup
/*     */     //   1887: aload #40
/*     */     //   1889: aload #40
/*     */     //   1891: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   1894: aload #7
/*     */     //   1896: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1899: ldc_w 'Range'
/*     */     //   1902: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1905: ldc2_w 2.0
/*     */     //   1908: ddiv
/*     */     //   1909: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*     */     //   1912: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   1917: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   1922: astore #41
/*     */     //   1924: aload #41
/*     */     //   1926: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   1931: astore #42
/*     */     //   1933: aload #42
/*     */     //   1935: invokeinterface hasNext : ()Z
/*     */     //   1940: ifeq -> 3089
/*     */     //   1943: aload #42
/*     */     //   1945: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   1950: checkcast net/minecraft/world/entity/Entity
/*     */     //   1953: astore #43
/*     */     //   1955: aload #7
/*     */     //   1957: aload #43
/*     */     //   1959: if_acmpeq -> 3086
/*     */     //   1962: aload_0
/*     */     //   1963: aload #7
/*     */     //   1965: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1968: ldc 'OWNER_UUID'
/*     */     //   1970: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1973: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*     */     //   1976: astore #9
/*     */     //   1978: aload #43
/*     */     //   1980: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1983: ifeq -> 2019
/*     */     //   1986: new net/mcreator/jujutsucraft/procedures/AIBlueProcedure$1
/*     */     //   1989: dup
/*     */     //   1990: invokespecial <init> : ()V
/*     */     //   1993: aload #43
/*     */     //   1995: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1998: ifne -> 1933
/*     */     //   2001: new net/mcreator/jujutsucraft/procedures/AIBlueProcedure$2
/*     */     //   2004: dup
/*     */     //   2005: invokespecial <init> : ()V
/*     */     //   2008: aload #43
/*     */     //   2010: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   2013: ifeq -> 2019
/*     */     //   2016: goto -> 1933
/*     */     //   2019: aload #7
/*     */     //   2021: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2024: ldc 'OWNER_UUID'
/*     */     //   2026: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2029: aload #43
/*     */     //   2031: invokevirtual m_20149_ : ()Ljava/lang/String;
/*     */     //   2034: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   2037: ifeq -> 2043
/*     */     //   2040: goto -> 1933
/*     */     //   2043: aload #7
/*     */     //   2045: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2048: ldc 'NameRanged_ranged'
/*     */     //   2050: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2053: aload #43
/*     */     //   2055: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2058: ldc 'NameRanged'
/*     */     //   2060: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2063: dcmpl
/*     */     //   2064: ifne -> 2070
/*     */     //   2067: goto -> 1933
/*     */     //   2070: aload #9
/*     */     //   2072: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2075: ifeq -> 2088
/*     */     //   2078: aload #9
/*     */     //   2080: aload #43
/*     */     //   2082: if_acmpne -> 2088
/*     */     //   2085: goto -> 1933
/*     */     //   2088: aload #43
/*     */     //   2090: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2093: ifeq -> 2163
/*     */     //   2096: aload #43
/*     */     //   2098: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   2101: aconst_null
/*     */     //   2102: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   2105: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   2108: dup
/*     */     //   2109: invokespecial <init> : ()V
/*     */     //   2112: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   2115: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   2118: getfield PlayerCurseTechnique : D
/*     */     //   2121: ldc2_w 16.0
/*     */     //   2124: dcmpl
/*     */     //   2125: ifeq -> 2171
/*     */     //   2128: aload #43
/*     */     //   2130: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   2133: aconst_null
/*     */     //   2134: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   2137: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   2140: dup
/*     */     //   2141: invokespecial <init> : ()V
/*     */     //   2144: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   2147: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   2150: getfield PlayerCurseTechnique2 : D
/*     */     //   2153: ldc2_w 16.0
/*     */     //   2156: dcmpl
/*     */     //   2157: ifne -> 2301
/*     */     //   2160: goto -> 2171
/*     */     //   2163: aload #43
/*     */     //   2165: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
/*     */     //   2168: ifeq -> 2301
/*     */     //   2171: aload #43
/*     */     //   2173: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2176: ifeq -> 2197
/*     */     //   2179: aload #43
/*     */     //   2181: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2184: astore #44
/*     */     //   2186: aload #44
/*     */     //   2188: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   2191: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   2194: goto -> 2200
/*     */     //   2197: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   2200: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   2203: astore #8
/*     */     //   2205: aload #43
/*     */     //   2207: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2210: ifeq -> 2236
/*     */     //   2213: aload #43
/*     */     //   2215: checkcast net/minecraft/world/entity/player/Player
/*     */     //   2218: astore #44
/*     */     //   2220: aload #44
/*     */     //   2222: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
/*     */     //   2225: aload #8
/*     */     //   2227: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   2230: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
/*     */     //   2233: ifne -> 2301
/*     */     //   2236: aload #8
/*     */     //   2238: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   2241: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2244: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2247: if_acmpeq -> 2264
/*     */     //   2250: aload #8
/*     */     //   2252: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   2255: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2258: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2261: if_acmpne -> 2301
/*     */     //   2264: aload #8
/*     */     //   2266: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2269: aload #7
/*     */     //   2271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2274: ldc_w 'skill'
/*     */     //   2277: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2280: invokestatic round : (D)J
/*     */     //   2283: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*     */     //   2288: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2291: ldc2_w 100.0
/*     */     //   2294: dcmpl
/*     */     //   2295: iflt -> 2301
/*     */     //   2298: goto -> 1933
/*     */     //   2301: aload #43
/*     */     //   2303: invokevirtual m_20185_ : ()D
/*     */     //   2306: aload #7
/*     */     //   2308: invokevirtual m_20185_ : ()D
/*     */     //   2311: dsub
/*     */     //   2312: dstore #22
/*     */     //   2314: aload #43
/*     */     //   2316: invokevirtual m_20186_ : ()D
/*     */     //   2319: aload #7
/*     */     //   2321: invokevirtual m_20186_ : ()D
/*     */     //   2324: dsub
/*     */     //   2325: dstore #30
/*     */     //   2327: aload #43
/*     */     //   2329: invokevirtual m_20189_ : ()D
/*     */     //   2332: aload #7
/*     */     //   2334: invokevirtual m_20189_ : ()D
/*     */     //   2337: dsub
/*     */     //   2338: dstore #26
/*     */     //   2340: dload #22
/*     */     //   2342: dload #22
/*     */     //   2344: dmul
/*     */     //   2345: dload #30
/*     */     //   2347: dload #30
/*     */     //   2349: dmul
/*     */     //   2350: dadd
/*     */     //   2351: dload #26
/*     */     //   2353: dload #26
/*     */     //   2355: dmul
/*     */     //   2356: dadd
/*     */     //   2357: invokestatic sqrt : (D)D
/*     */     //   2360: dstore #20
/*     */     //   2362: dload #20
/*     */     //   2364: aload #7
/*     */     //   2366: invokevirtual m_20205_ : ()F
/*     */     //   2369: fconst_1
/*     */     //   2370: invokestatic max : (FF)F
/*     */     //   2373: f2d
/*     */     //   2374: dcmpg
/*     */     //   2375: ifge -> 2786
/*     */     //   2378: dconst_0
/*     */     //   2379: dstore #22
/*     */     //   2381: dconst_0
/*     */     //   2382: dstore #30
/*     */     //   2384: dconst_0
/*     */     //   2385: dstore #26
/*     */     //   2387: aload #43
/*     */     //   2389: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2392: ifne -> 2502
/*     */     //   2395: aload #43
/*     */     //   2397: astore #44
/*     */     //   2399: aload #44
/*     */     //   2401: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2404: invokevirtual m_5776_ : ()Z
/*     */     //   2407: ifne -> 2502
/*     */     //   2410: aload #44
/*     */     //   2412: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2415: ifnull -> 2502
/*     */     //   2418: aload #44
/*     */     //   2420: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2423: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*     */     //   2426: new net/minecraft/commands/CommandSourceStack
/*     */     //   2429: dup
/*     */     //   2430: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*     */     //   2433: aload #44
/*     */     //   2435: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2438: aload #44
/*     */     //   2440: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*     */     //   2443: aload #44
/*     */     //   2445: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2448: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   2451: ifeq -> 2465
/*     */     //   2454: aload #44
/*     */     //   2456: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2459: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   2462: goto -> 2466
/*     */     //   2465: aconst_null
/*     */     //   2466: iconst_4
/*     */     //   2467: aload #44
/*     */     //   2469: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   2472: invokeinterface getString : ()Ljava/lang/String;
/*     */     //   2477: aload #44
/*     */     //   2479: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   2482: aload #44
/*     */     //   2484: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2487: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2490: aload #44
/*     */     //   2492: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   2495: ldc_w 'kill @s'
/*     */     //   2498: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*     */     //   2501: pop
/*     */     //   2502: aload #43
/*     */     //   2504: invokevirtual m_6084_ : ()Z
/*     */     //   2507: ifne -> 3069
/*     */     //   2510: aload #43
/*     */     //   2512: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*     */     //   2515: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   2518: new net/minecraft/resources/ResourceLocation
/*     */     //   2521: dup
/*     */     //   2522: ldc_w 'forge:not_living'
/*     */     //   2525: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2528: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   2531: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   2534: ifne -> 3069
/*     */     //   2537: aload #43
/*     */     //   2539: invokevirtual m_20206_ : ()F
/*     */     //   2542: f2d
/*     */     //   2543: ldc2_w 0.25
/*     */     //   2546: dcmpl
/*     */     //   2547: ifle -> 2660
/*     */     //   2550: aload #43
/*     */     //   2552: astore #44
/*     */     //   2554: aload #44
/*     */     //   2556: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2559: invokevirtual m_5776_ : ()Z
/*     */     //   2562: ifne -> 2657
/*     */     //   2565: aload #44
/*     */     //   2567: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2570: ifnull -> 2657
/*     */     //   2573: aload #44
/*     */     //   2575: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2578: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*     */     //   2581: new net/minecraft/commands/CommandSourceStack
/*     */     //   2584: dup
/*     */     //   2585: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*     */     //   2588: aload #44
/*     */     //   2590: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2593: aload #44
/*     */     //   2595: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*     */     //   2598: aload #44
/*     */     //   2600: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2603: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   2606: ifeq -> 2620
/*     */     //   2609: aload #44
/*     */     //   2611: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2614: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   2617: goto -> 2621
/*     */     //   2620: aconst_null
/*     */     //   2621: iconst_4
/*     */     //   2622: aload #44
/*     */     //   2624: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   2627: invokeinterface getString : ()Ljava/lang/String;
/*     */     //   2632: aload #44
/*     */     //   2634: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   2637: aload #44
/*     */     //   2639: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2642: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2645: aload #44
/*     */     //   2647: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   2650: ldc_w 'scale add pehkui:height -0.025 @s'
/*     */     //   2653: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*     */     //   2656: pop
/*     */     //   2657: iconst_1
/*     */     //   2658: istore #10
/*     */     //   2660: aload #43
/*     */     //   2662: invokevirtual m_20205_ : ()F
/*     */     //   2665: f2d
/*     */     //   2666: ldc2_w 0.25
/*     */     //   2669: dcmpl
/*     */     //   2670: ifle -> 3069
/*     */     //   2673: aload #43
/*     */     //   2675: astore #44
/*     */     //   2677: aload #44
/*     */     //   2679: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2682: invokevirtual m_5776_ : ()Z
/*     */     //   2685: ifne -> 2780
/*     */     //   2688: aload #44
/*     */     //   2690: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2693: ifnull -> 2780
/*     */     //   2696: aload #44
/*     */     //   2698: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2701: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*     */     //   2704: new net/minecraft/commands/CommandSourceStack
/*     */     //   2707: dup
/*     */     //   2708: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*     */     //   2711: aload #44
/*     */     //   2713: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2716: aload #44
/*     */     //   2718: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*     */     //   2721: aload #44
/*     */     //   2723: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2726: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   2729: ifeq -> 2743
/*     */     //   2732: aload #44
/*     */     //   2734: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2737: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   2740: goto -> 2744
/*     */     //   2743: aconst_null
/*     */     //   2744: iconst_4
/*     */     //   2745: aload #44
/*     */     //   2747: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   2750: invokeinterface getString : ()Ljava/lang/String;
/*     */     //   2755: aload #44
/*     */     //   2757: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   2760: aload #44
/*     */     //   2762: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2765: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2768: aload #44
/*     */     //   2770: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   2773: ldc_w 'scale add pehkui:width -0.025 @s'
/*     */     //   2776: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*     */     //   2779: pop
/*     */     //   2780: iconst_1
/*     */     //   2781: istore #10
/*     */     //   2783: goto -> 3069
/*     */     //   2786: dload #22
/*     */     //   2788: dload #20
/*     */     //   2790: ddiv
/*     */     //   2791: aload #7
/*     */     //   2793: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2796: ldc_w 'knockback'
/*     */     //   2799: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2802: dmul
/*     */     //   2803: dstore #22
/*     */     //   2805: dload #30
/*     */     //   2807: dload #20
/*     */     //   2809: ddiv
/*     */     //   2810: aload #7
/*     */     //   2812: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2815: ldc_w 'knockback'
/*     */     //   2818: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2821: dmul
/*     */     //   2822: dstore #30
/*     */     //   2824: dload #26
/*     */     //   2826: dload #20
/*     */     //   2828: ddiv
/*     */     //   2829: aload #7
/*     */     //   2831: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2834: ldc_w 'knockback'
/*     */     //   2837: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2840: dmul
/*     */     //   2841: dstore #26
/*     */     //   2843: dload #22
/*     */     //   2845: ldc2_w 1.1
/*     */     //   2848: dmul
/*     */     //   2849: aload #43
/*     */     //   2851: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2854: invokevirtual m_7096_ : ()D
/*     */     //   2857: dcmpg
/*     */     //   2858: iflt -> 2879
/*     */     //   2861: dload #22
/*     */     //   2863: ldc2_w 0.9
/*     */     //   2866: dmul
/*     */     //   2867: aload #43
/*     */     //   2869: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2872: invokevirtual m_7096_ : ()D
/*     */     //   2875: dcmpl
/*     */     //   2876: ifle -> 2899
/*     */     //   2879: aload #43
/*     */     //   2881: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2884: invokevirtual m_7096_ : ()D
/*     */     //   2887: dload #22
/*     */     //   2889: ldc2_w 0.05
/*     */     //   2892: dmul
/*     */     //   2893: dadd
/*     */     //   2894: dstore #22
/*     */     //   2896: goto -> 2909
/*     */     //   2899: aload #43
/*     */     //   2901: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2904: invokevirtual m_7096_ : ()D
/*     */     //   2907: dstore #22
/*     */     //   2909: dload #30
/*     */     //   2911: ldc2_w 1.1
/*     */     //   2914: dmul
/*     */     //   2915: aload #43
/*     */     //   2917: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2920: invokevirtual m_7098_ : ()D
/*     */     //   2923: dcmpg
/*     */     //   2924: iflt -> 2945
/*     */     //   2927: dload #30
/*     */     //   2929: ldc2_w 0.9
/*     */     //   2932: dmul
/*     */     //   2933: aload #43
/*     */     //   2935: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2938: invokevirtual m_7098_ : ()D
/*     */     //   2941: dcmpl
/*     */     //   2942: ifle -> 2965
/*     */     //   2945: aload #43
/*     */     //   2947: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2950: invokevirtual m_7098_ : ()D
/*     */     //   2953: dload #30
/*     */     //   2955: ldc2_w 0.05
/*     */     //   2958: dmul
/*     */     //   2959: dadd
/*     */     //   2960: dstore #30
/*     */     //   2962: goto -> 2975
/*     */     //   2965: aload #43
/*     */     //   2967: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2970: invokevirtual m_7098_ : ()D
/*     */     //   2973: dstore #30
/*     */     //   2975: dload #26
/*     */     //   2977: ldc2_w 1.1
/*     */     //   2980: dmul
/*     */     //   2981: aload #43
/*     */     //   2983: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2986: invokevirtual m_7094_ : ()D
/*     */     //   2989: dcmpg
/*     */     //   2990: iflt -> 3011
/*     */     //   2993: dload #26
/*     */     //   2995: ldc2_w 0.9
/*     */     //   2998: dmul
/*     */     //   2999: aload #43
/*     */     //   3001: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   3004: invokevirtual m_7094_ : ()D
/*     */     //   3007: dcmpl
/*     */     //   3008: ifle -> 3031
/*     */     //   3011: aload #43
/*     */     //   3013: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   3016: invokevirtual m_7094_ : ()D
/*     */     //   3019: dload #26
/*     */     //   3021: ldc2_w 0.05
/*     */     //   3024: dmul
/*     */     //   3025: dadd
/*     */     //   3026: dstore #26
/*     */     //   3028: goto -> 3041
/*     */     //   3031: aload #43
/*     */     //   3033: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   3036: invokevirtual m_7094_ : ()D
/*     */     //   3039: dstore #26
/*     */     //   3041: aload #43
/*     */     //   3043: invokevirtual m_20096_ : ()Z
/*     */     //   3046: ifeq -> 3069
/*     */     //   3049: dload #30
/*     */     //   3051: ldc2_w 0.5
/*     */     //   3054: ldc2_w 1.2
/*     */     //   3057: dload #18
/*     */     //   3059: dsub
/*     */     //   3060: dmul
/*     */     //   3061: dload #24
/*     */     //   3063: dmul
/*     */     //   3064: invokestatic max : (DD)D
/*     */     //   3067: dstore #30
/*     */     //   3069: aload #43
/*     */     //   3071: dload #22
/*     */     //   3073: dload #30
/*     */     //   3075: ldc2_w 1.5
/*     */     //   3078: invokestatic min : (DD)D
/*     */     //   3081: dload #26
/*     */     //   3083: invokestatic execute : (Lnet/minecraft/world/entity/Entity;DDD)V
/*     */     //   3086: goto -> 1933
/*     */     //   3089: aload #7
/*     */     //   3091: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3094: ldc_w 'knockback'
/*     */     //   3097: dconst_0
/*     */     //   3098: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3101: dload #18
/*     */     //   3103: ldc2_w 0.75
/*     */     //   3106: dmul
/*     */     //   3107: dstore #18
/*     */     //   3109: iinc #39, 1
/*     */     //   3112: goto -> 1805
/*     */     //   3115: aload #7
/*     */     //   3117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3120: ldc_w 'Damage'
/*     */     //   3123: ldc2_w 13.0
/*     */     //   3126: dload #24
/*     */     //   3128: dmul
/*     */     //   3129: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3132: aload #7
/*     */     //   3134: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3137: ldc_w 'Range'
/*     */     //   3140: ldc2_w 4.0
/*     */     //   3143: dload #24
/*     */     //   3145: dmul
/*     */     //   3146: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3149: aload_0
/*     */     //   3150: dload #14
/*     */     //   3152: dload #28
/*     */     //   3154: dload #16
/*     */     //   3156: aload #7
/*     */     //   3158: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   3161: iload #10
/*     */     //   3163: ifeq -> 3269
/*     */     //   3166: aload_0
/*     */     //   3167: instanceof net/minecraft/world/level/Level
/*     */     //   3170: ifeq -> 3269
/*     */     //   3173: aload_0
/*     */     //   3174: checkcast net/minecraft/world/level/Level
/*     */     //   3177: astore #39
/*     */     //   3179: aload #39
/*     */     //   3181: invokevirtual m_5776_ : ()Z
/*     */     //   3184: ifne -> 3231
/*     */     //   3187: aload #39
/*     */     //   3189: aconst_null
/*     */     //   3190: dload_1
/*     */     //   3191: dload_3
/*     */     //   3192: dload #5
/*     */     //   3194: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   3197: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   3200: new net/minecraft/resources/ResourceLocation
/*     */     //   3203: dup
/*     */     //   3204: ldc_w 'jujutsucraft:crush'
/*     */     //   3207: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   3210: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   3215: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   3218: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   3221: ldc_w 0.25
/*     */     //   3224: fconst_1
/*     */     //   3225: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   3228: goto -> 3269
/*     */     //   3231: aload #39
/*     */     //   3233: dload_1
/*     */     //   3234: dload_3
/*     */     //   3235: dload #5
/*     */     //   3237: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   3240: new net/minecraft/resources/ResourceLocation
/*     */     //   3243: dup
/*     */     //   3244: ldc_w 'jujutsucraft:crush'
/*     */     //   3247: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   3250: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   3255: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   3258: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   3261: ldc_w 0.25
/*     */     //   3264: fconst_1
/*     */     //   3265: iconst_0
/*     */     //   3266: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   3269: aload #7
/*     */     //   3271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3274: ldc 'circle'
/*     */     //   3276: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   3279: ifeq -> 3319
/*     */     //   3282: aload #7
/*     */     //   3284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3287: ldc_w 'cnt1'
/*     */     //   3290: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3293: ldc2_w 45.0
/*     */     //   3296: dcmpl
/*     */     //   3297: ifle -> 3573
/*     */     //   3300: aload #7
/*     */     //   3302: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   3305: invokevirtual m_5776_ : ()Z
/*     */     //   3308: ifne -> 3573
/*     */     //   3311: aload #7
/*     */     //   3313: invokevirtual m_146870_ : ()V
/*     */     //   3316: goto -> 3573
/*     */     //   3319: aload #7
/*     */     //   3321: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3324: ldc_w 'cnt1'
/*     */     //   3327: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3330: ldc2_w 30.0
/*     */     //   3333: dconst_1
/*     */     //   3334: aload #7
/*     */     //   3336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3339: ldc_w 'cnt6'
/*     */     //   3342: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3345: ldc2_w 0.1
/*     */     //   3348: dmul
/*     */     //   3349: dadd
/*     */     //   3350: dmul
/*     */     //   3351: dcmpl
/*     */     //   3352: ifle -> 3573
/*     */     //   3355: aload #7
/*     */     //   3357: instanceof net/mcreator/jujutsucraft/entity/BlackHoleEntity
/*     */     //   3360: ifeq -> 3557
/*     */     //   3363: aload #9
/*     */     //   3365: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   3368: ifeq -> 3557
/*     */     //   3371: aload #9
/*     */     //   3373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3376: ldc_w 'skill'
/*     */     //   3379: dconst_0
/*     */     //   3380: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3383: aload #9
/*     */     //   3385: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   3388: ifeq -> 3413
/*     */     //   3391: aload #9
/*     */     //   3393: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   3396: astore #39
/*     */     //   3398: aload #39
/*     */     //   3400: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3403: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3406: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   3409: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   3412: pop
/*     */     //   3413: aload #9
/*     */     //   3415: instanceof net/minecraft/world/entity/player/Player
/*     */     //   3418: ifeq -> 3450
/*     */     //   3421: aload #9
/*     */     //   3423: instanceof net/minecraft/world/entity/player/Player
/*     */     //   3426: ifeq -> 3450
/*     */     //   3429: aload #9
/*     */     //   3431: checkcast net/minecraft/world/entity/player/Player
/*     */     //   3434: astore #39
/*     */     //   3436: aload #39
/*     */     //   3438: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
/*     */     //   3441: getfield f_35937_ : Z
/*     */     //   3444: ifeq -> 3450
/*     */     //   3447: goto -> 3557
/*     */     //   3450: aload #9
/*     */     //   3452: astore #40
/*     */     //   3454: aload #40
/*     */     //   3456: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   3459: invokevirtual m_5776_ : ()Z
/*     */     //   3462: ifne -> 3557
/*     */     //   3465: aload #40
/*     */     //   3467: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   3470: ifnull -> 3557
/*     */     //   3473: aload #40
/*     */     //   3475: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   3478: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*     */     //   3481: new net/minecraft/commands/CommandSourceStack
/*     */     //   3484: dup
/*     */     //   3485: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*     */     //   3488: aload #40
/*     */     //   3490: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   3493: aload #40
/*     */     //   3495: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*     */     //   3498: aload #40
/*     */     //   3500: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   3503: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   3506: ifeq -> 3520
/*     */     //   3509: aload #40
/*     */     //   3511: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   3514: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   3517: goto -> 3521
/*     */     //   3520: aconst_null
/*     */     //   3521: iconst_4
/*     */     //   3522: aload #40
/*     */     //   3524: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   3527: invokeinterface getString : ()Ljava/lang/String;
/*     */     //   3532: aload #40
/*     */     //   3534: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   3537: aload #40
/*     */     //   3539: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   3542: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   3545: aload #40
/*     */     //   3547: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   3550: ldc_w 'kill @s'
/*     */     //   3553: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*     */     //   3556: pop
/*     */     //   3557: aload #7
/*     */     //   3559: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   3562: invokevirtual m_5776_ : ()Z
/*     */     //   3565: ifne -> 3573
/*     */     //   3568: aload #7
/*     */     //   3570: invokevirtual m_146870_ : ()V
/*     */     //   3573: aload #7
/*     */     //   3575: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   3578: dstore #12
/*     */     //   3580: iconst_0
/*     */     //   3581: istore #39
/*     */     //   3583: iload #39
/*     */     //   3585: bipush #8
/*     */     //   3587: if_icmpge -> 3846
/*     */     //   3590: aload #7
/*     */     //   3592: invokevirtual m_20185_ : ()D
/*     */     //   3595: invokestatic random : ()D
/*     */     //   3598: ldc2_w 0.5
/*     */     //   3601: dsub
/*     */     //   3602: ldc2_w 48.0
/*     */     //   3605: dmul
/*     */     //   3606: dload #12
/*     */     //   3608: dmul
/*     */     //   3609: dadd
/*     */     //   3610: dstore #14
/*     */     //   3612: aload #7
/*     */     //   3614: invokevirtual m_20186_ : ()D
/*     */     //   3617: invokestatic random : ()D
/*     */     //   3620: ldc2_w 0.5
/*     */     //   3623: dsub
/*     */     //   3624: ldc2_w 48.0
/*     */     //   3627: dmul
/*     */     //   3628: dload #12
/*     */     //   3630: dmul
/*     */     //   3631: dadd
/*     */     //   3632: dstore #28
/*     */     //   3634: aload #7
/*     */     //   3636: invokevirtual m_20189_ : ()D
/*     */     //   3639: invokestatic random : ()D
/*     */     //   3642: ldc2_w 0.5
/*     */     //   3645: dsub
/*     */     //   3646: ldc2_w 48.0
/*     */     //   3649: dmul
/*     */     //   3650: dload #12
/*     */     //   3652: dmul
/*     */     //   3653: dadd
/*     */     //   3654: dstore #16
/*     */     //   3656: aload #7
/*     */     //   3658: invokevirtual m_20185_ : ()D
/*     */     //   3661: dload #14
/*     */     //   3663: dsub
/*     */     //   3664: dstore #36
/*     */     //   3666: aload #7
/*     */     //   3668: invokevirtual m_20186_ : ()D
/*     */     //   3671: dload #28
/*     */     //   3673: dsub
/*     */     //   3674: dstore #32
/*     */     //   3676: aload #7
/*     */     //   3678: invokevirtual m_20189_ : ()D
/*     */     //   3681: dload #16
/*     */     //   3683: dsub
/*     */     //   3684: dstore #34
/*     */     //   3686: dload #36
/*     */     //   3688: ldc2_w 2.0
/*     */     //   3691: invokestatic pow : (DD)D
/*     */     //   3694: dload #32
/*     */     //   3696: ldc2_w 2.0
/*     */     //   3699: invokestatic pow : (DD)D
/*     */     //   3702: dadd
/*     */     //   3703: dload #34
/*     */     //   3705: ldc2_w 2.0
/*     */     //   3708: invokestatic pow : (DD)D
/*     */     //   3711: dadd
/*     */     //   3712: invokestatic sqrt : (D)D
/*     */     //   3715: dstore #20
/*     */     //   3717: dload #20
/*     */     //   3719: dconst_0
/*     */     //   3720: dcmpl
/*     */     //   3721: ifeq -> 3840
/*     */     //   3724: dload #36
/*     */     //   3726: dload #20
/*     */     //   3728: ddiv
/*     */     //   3729: dstore #36
/*     */     //   3731: dload #32
/*     */     //   3733: dload #20
/*     */     //   3735: ddiv
/*     */     //   3736: dstore #32
/*     */     //   3738: dload #34
/*     */     //   3740: dload #20
/*     */     //   3742: ddiv
/*     */     //   3743: dstore #34
/*     */     //   3745: aload_0
/*     */     //   3746: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   3749: ifeq -> 3840
/*     */     //   3752: aload_0
/*     */     //   3753: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   3756: astore #40
/*     */     //   3758: aload #40
/*     */     //   3760: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   3763: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*     */     //   3766: new net/minecraft/commands/CommandSourceStack
/*     */     //   3769: dup
/*     */     //   3770: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*     */     //   3773: new net/minecraft/world/phys/Vec3
/*     */     //   3776: dup
/*     */     //   3777: dload #14
/*     */     //   3779: dload #28
/*     */     //   3781: dload #16
/*     */     //   3783: invokespecial <init> : (DDD)V
/*     */     //   3786: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
/*     */     //   3789: aload #40
/*     */     //   3791: iconst_4
/*     */     //   3792: ldc_w ''
/*     */     //   3795: ldc_w ''
/*     */     //   3798: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*     */     //   3801: aload #40
/*     */     //   3803: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   3806: aconst_null
/*     */     //   3807: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   3810: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
/*     */     //   3813: dload #36
/*     */     //   3815: ldc2_w 10000.0
/*     */     //   3818: dmul
/*     */     //   3819: dload #32
/*     */     //   3821: ldc2_w 10000.0
/*     */     //   3824: dmul
/*     */     //   3825: dload #34
/*     */     //   3827: ldc2_w 10000.0
/*     */     //   3830: dmul
/*     */     //   3831: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
/*     */     //   3836: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*     */     //   3839: pop
/*     */     //   3840: iinc #39, 1
/*     */     //   3843: goto -> 3583
/*     */     //   3846: aload #7
/*     */     //   3848: invokevirtual m_6084_ : ()Z
/*     */     //   3851: ifne -> 4072
/*     */     //   3854: aload #7
/*     */     //   3856: instanceof net/mcreator/jujutsucraft/entity/BlackHoleEntity
/*     */     //   3859: ifeq -> 4056
/*     */     //   3862: aload #9
/*     */     //   3864: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   3867: ifeq -> 4056
/*     */     //   3870: aload #9
/*     */     //   3872: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3875: ldc_w 'skill'
/*     */     //   3878: dconst_0
/*     */     //   3879: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3882: aload #9
/*     */     //   3884: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   3887: ifeq -> 3912
/*     */     //   3890: aload #9
/*     */     //   3892: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   3895: astore #38
/*     */     //   3897: aload #38
/*     */     //   3899: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3902: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3905: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   3908: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   3911: pop
/*     */     //   3912: aload #9
/*     */     //   3914: instanceof net/minecraft/world/entity/player/Player
/*     */     //   3917: ifeq -> 3949
/*     */     //   3920: aload #9
/*     */     //   3922: instanceof net/minecraft/world/entity/player/Player
/*     */     //   3925: ifeq -> 3949
/*     */     //   3928: aload #9
/*     */     //   3930: checkcast net/minecraft/world/entity/player/Player
/*     */     //   3933: astore #38
/*     */     //   3935: aload #38
/*     */     //   3937: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
/*     */     //   3940: getfield f_35937_ : Z
/*     */     //   3943: ifeq -> 3949
/*     */     //   3946: goto -> 4056
/*     */     //   3949: aload #9
/*     */     //   3951: astore #39
/*     */     //   3953: aload #39
/*     */     //   3955: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   3958: invokevirtual m_5776_ : ()Z
/*     */     //   3961: ifne -> 4056
/*     */     //   3964: aload #39
/*     */     //   3966: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   3969: ifnull -> 4056
/*     */     //   3972: aload #39
/*     */     //   3974: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   3977: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*     */     //   3980: new net/minecraft/commands/CommandSourceStack
/*     */     //   3983: dup
/*     */     //   3984: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*     */     //   3987: aload #39
/*     */     //   3989: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   3992: aload #39
/*     */     //   3994: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*     */     //   3997: aload #39
/*     */     //   3999: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   4002: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   4005: ifeq -> 4019
/*     */     //   4008: aload #39
/*     */     //   4010: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   4013: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   4016: goto -> 4020
/*     */     //   4019: aconst_null
/*     */     //   4020: iconst_4
/*     */     //   4021: aload #39
/*     */     //   4023: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   4026: invokeinterface getString : ()Ljava/lang/String;
/*     */     //   4031: aload #39
/*     */     //   4033: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   4036: aload #39
/*     */     //   4038: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   4041: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   4044: aload #39
/*     */     //   4046: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   4049: ldc_w 'kill @s'
/*     */     //   4052: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*     */     //   4055: pop
/*     */     //   4056: aload #7
/*     */     //   4058: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   4061: invokevirtual m_5776_ : ()Z
/*     */     //   4064: ifne -> 4072
/*     */     //   4067: aload #7
/*     */     //   4069: invokevirtual m_146870_ : ()V
/*     */     //   4072: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #43	-> 0
/*     */     //   #44	-> 5
/*     */     //   #45	-> 6
/*     */     //   #46	-> 11
/*     */     //   #47	-> 14
/*     */     //   #48	-> 17
/*     */     //   #49	-> 20
/*     */     //   #50	-> 23
/*     */     //   #51	-> 26
/*     */     //   #52	-> 29
/*     */     //   #53	-> 32
/*     */     //   #54	-> 35
/*     */     //   #55	-> 38
/*     */     //   #56	-> 41
/*     */     //   #57	-> 44
/*     */     //   #58	-> 47
/*     */     //   #59	-> 50
/*     */     //   #60	-> 53
/*     */     //   #61	-> 56
/*     */     //   #62	-> 59
/*     */     //   #63	-> 65
/*     */     //   #64	-> 74
/*     */     //   #66	-> 90
/*     */     //   #67	-> 98
/*     */     //   #68	-> 161
/*     */     //   #69	-> 196
/*     */     //   #70	-> 210
/*     */     //   #69	-> 273
/*     */     //   #74	-> 279
/*     */     //   #75	-> 341
/*     */     //   #76	-> 354
/*     */     //   #77	-> 396
/*     */     //   #78	-> 409
/*     */     //   #79	-> 451
/*     */     //   #80	-> 459
/*     */     //   #82	-> 474
/*     */     //   #83	-> 478
/*     */     //   #84	-> 487
/*     */     //   #85	-> 502
/*     */     //   #89	-> 524
/*     */     //   #90	-> 567
/*     */     //   #91	-> 580
/*     */     //   #92	-> 595
/*     */     //   #93	-> 603
/*     */     //   #94	-> 627
/*     */     //   #95	-> 629
/*     */     //   #96	-> 678
/*     */     //   #97	-> 684
/*     */     //   #98	-> 733
/*     */     //   #99	-> 739
/*     */     //   #100	-> 788
/*     */     //   #94	-> 794
/*     */     //   #106	-> 797
/*     */     //   #107	-> 801
/*     */     //   #108	-> 815
/*     */     //   #109	-> 825
/*     */     //   #110	-> 835
/*     */     //   #111	-> 845
/*     */     //   #112	-> 855
/*     */     //   #113	-> 865
/*     */     //   #114	-> 880
/*     */     //   #115	-> 890
/*     */     //   #118	-> 900
/*     */     //   #119	-> 912
/*     */     //   #120	-> 914
/*     */     //   #121	-> 971
/*     */     //   #122	-> 1028
/*     */     //   #119	-> 1085
/*     */     //   #123	-> 1088
/*     */     //   #125	-> 1148
/*     */     //   #127	-> 1199
/*     */     //   #128	-> 1218
/*     */     //   #129	-> 1242
/*     */     //   #130	-> 1258
/*     */     //   #131	-> 1270
/*     */     //   #132	-> 1283
/*     */     //   #133	-> 1291
/*     */     //   #135	-> 1339
/*     */     //   #138	-> 1381
/*     */     //   #139	-> 1394
/*     */     //   #140	-> 1402
/*     */     //   #142	-> 1452
/*     */     //   #145	-> 1496
/*     */     //   #146	-> 1510
/*     */     //   #148	-> 1516
/*     */     //   #149	-> 1523
/*     */     //   #150	-> 1530
/*     */     //   #151	-> 1537
/*     */     //   #152	-> 1557
/*     */     //   #153	-> 1610
/*     */     //   #154	-> 1624
/*     */     //   #155	-> 1659
/*     */     //   #156	-> 1683
/*     */     //   #157	-> 1699
/*     */     //   #158	-> 1711
/*     */     //   #159	-> 1744
/*     */     //   #160	-> 1768
/*     */     //   #161	-> 1784
/*     */     //   #163	-> 1796
/*     */     //   #164	-> 1799
/*     */     //   #165	-> 1802
/*     */     //   #166	-> 1811
/*     */     //   #167	-> 1837
/*     */     //   #169	-> 1867
/*     */     //   #170	-> 1880
/*     */     //   #171	-> 1924
/*     */     //   #172	-> 1955
/*     */     //   #173	-> 1962
/*     */     //   #174	-> 1978
/*     */     //   #175	-> 1986
/*     */     //   #185	-> 1995
/*     */     //   #195	-> 2010
/*     */     //   #196	-> 2016
/*     */     //   #199	-> 2019
/*     */     //   #200	-> 2040
/*     */     //   #202	-> 2043
/*     */     //   #203	-> 2067
/*     */     //   #205	-> 2070
/*     */     //   #206	-> 2078
/*     */     //   #207	-> 2085
/*     */     //   #210	-> 2088
/*     */     //   #211	-> 2102
/*     */     //   #212	-> 2134
/*     */     //   #214	-> 2171
/*     */     //   #215	-> 2205
/*     */     //   #216	-> 2236
/*     */     //   #217	-> 2266
/*     */     //   #218	-> 2298
/*     */     //   #222	-> 2301
/*     */     //   #223	-> 2314
/*     */     //   #224	-> 2327
/*     */     //   #225	-> 2340
/*     */     //   #226	-> 2362
/*     */     //   #227	-> 2378
/*     */     //   #228	-> 2381
/*     */     //   #229	-> 2384
/*     */     //   #230	-> 2387
/*     */     //   #232	-> 2395
/*     */     //   #233	-> 2399
/*     */     //   #234	-> 2418
/*     */     //   #235	-> 2443
/*     */     //   #234	-> 2498
/*     */     //   #239	-> 2502
/*     */     //   #240	-> 2537
/*     */     //   #242	-> 2550
/*     */     //   #243	-> 2554
/*     */     //   #244	-> 2573
/*     */     //   #245	-> 2598
/*     */     //   #244	-> 2653
/*     */     //   #249	-> 2657
/*     */     //   #251	-> 2660
/*     */     //   #253	-> 2673
/*     */     //   #254	-> 2677
/*     */     //   #255	-> 2696
/*     */     //   #256	-> 2721
/*     */     //   #255	-> 2776
/*     */     //   #260	-> 2780
/*     */     //   #264	-> 2786
/*     */     //   #265	-> 2805
/*     */     //   #266	-> 2824
/*     */     //   #267	-> 2843
/*     */     //   #268	-> 2879
/*     */     //   #270	-> 2899
/*     */     //   #272	-> 2909
/*     */     //   #273	-> 2945
/*     */     //   #275	-> 2965
/*     */     //   #277	-> 2975
/*     */     //   #278	-> 3011
/*     */     //   #280	-> 3031
/*     */     //   #282	-> 3041
/*     */     //   #283	-> 3049
/*     */     //   #286	-> 3069
/*     */     //   #288	-> 3086
/*     */     //   #290	-> 3089
/*     */     //   #291	-> 3101
/*     */     //   #165	-> 3109
/*     */     //   #293	-> 3115
/*     */     //   #294	-> 3132
/*     */     //   #295	-> 3149
/*     */     //   #296	-> 3161
/*     */     //   #297	-> 3166
/*     */     //   #298	-> 3179
/*     */     //   #299	-> 3187
/*     */     //   #301	-> 3231
/*     */     //   #305	-> 3269
/*     */     //   #306	-> 3282
/*     */     //   #307	-> 3300
/*     */     //   #308	-> 3311
/*     */     //   #311	-> 3319
/*     */     //   #312	-> 3355
/*     */     //   #313	-> 3363
/*     */     //   #314	-> 3371
/*     */     //   #315	-> 3383
/*     */     //   #316	-> 3398
/*     */     //   #317	-> 3413
/*     */     //   #319	-> 3450
/*     */     //   #320	-> 3454
/*     */     //   #321	-> 3473
/*     */     //   #322	-> 3498
/*     */     //   #321	-> 3553
/*     */     //   #328	-> 3557
/*     */     //   #329	-> 3568
/*     */     //   #332	-> 3573
/*     */     //   #333	-> 3580
/*     */     //   #334	-> 3590
/*     */     //   #335	-> 3612
/*     */     //   #336	-> 3634
/*     */     //   #337	-> 3656
/*     */     //   #338	-> 3666
/*     */     //   #339	-> 3676
/*     */     //   #340	-> 3686
/*     */     //   #341	-> 3717
/*     */     //   #342	-> 3724
/*     */     //   #343	-> 3731
/*     */     //   #344	-> 3738
/*     */     //   #345	-> 3745
/*     */     //   #346	-> 3758
/*     */     //   #347	-> 3798
/*     */     //   #346	-> 3836
/*     */     //   #333	-> 3840
/*     */     //   #352	-> 3846
/*     */     //   #353	-> 3854
/*     */     //   #354	-> 3862
/*     */     //   #355	-> 3870
/*     */     //   #356	-> 3882
/*     */     //   #357	-> 3897
/*     */     //   #358	-> 3912
/*     */     //   #360	-> 3949
/*     */     //   #361	-> 3953
/*     */     //   #362	-> 3972
/*     */     //   #363	-> 4023
/*     */     //   #362	-> 4052
/*     */     //   #369	-> 4056
/*     */     //   #370	-> 4067
/*     */     //   #372	-> 4072
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   113	40	38	_livingEntity3	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   225	40	40	_livingEntity4	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   176	103	39	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   294	40	38	_livingEntity6	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   354	42	38	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   409	42	38	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   502	22	39	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
/*     */     //   478	46	38	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   539	20	38	_datEntL12	Lnet/mcreator/jujutsucraft/entity/BlueEntity;
/*     */     //   880	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   801	99	39	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   1283	98	39	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1394	102	39	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1572	25	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2186	11	44	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2220	16	44	_plrCldCheck79	Lnet/minecraft/world/entity/player/Player;
/*     */     //   2399	103	44	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   2554	103	44	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   2677	103	44	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   1955	1131	43	entityiterator	Lnet/minecraft/world/entity/Entity;
/*     */     //   1880	1209	40	_center	Lnet/minecraft/world/phys/Vec3;
/*     */     //   1924	1165	41	_entfound	Ljava/util/List;
/*     */     //   1805	1310	39	index0	I
/*     */     //   3179	90	39	_level	Lnet/minecraft/world/level/Level;
/*     */     //   3398	15	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   3436	14	39	_plr	Lnet/minecraft/world/entity/player/Player;
/*     */     //   3454	103	40	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   3758	82	40	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   3583	263	39	index1	I
/*     */     //   3897	15	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   3935	14	38	_plr	Lnet/minecraft/world/entity/player/Player;
/*     */     //   3953	103	39	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   0	4073	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	4073	1	x	D
/*     */     //   0	4073	3	y	D
/*     */     //   0	4073	5	z	D
/*     */     //   0	4073	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   11	4062	8	old_health	Lnet/minecraft/world/item/ItemStack;
/*     */     //   14	4059	9	entity_a	Lnet/minecraft/world/entity/Entity;
/*     */     //   17	4056	10	logic_b	Z
/*     */     //   20	4053	11	logic_a	Z
/*     */     //   23	4050	12	range	D
/*     */     //   26	4047	14	x_pos	D
/*     */     //   29	4044	16	z_pos	D
/*     */     //   32	4041	18	power_attenuation	D
/*     */     //   35	4038	20	dis	D
/*     */     //   38	4035	22	x_knockback	D
/*     */     //   41	4032	24	CNT6	D
/*     */     //   44	4029	26	z_knockback	D
/*     */     //   47	4026	28	y_pos	D
/*     */     //   50	4023	30	y_knockback	D
/*     */     //   53	4020	32	y_power	D
/*     */     //   56	4017	34	z_power	D
/*     */     //   59	4014	36	x_power	D
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   1924	1165	41	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIBlueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */