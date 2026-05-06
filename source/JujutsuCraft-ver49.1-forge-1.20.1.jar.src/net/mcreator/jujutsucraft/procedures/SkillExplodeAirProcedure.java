/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.Comparator;
/*     */ import net.mcreator.jujutsucraft.entity.FrameEntity;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class SkillExplodeAirProcedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload_1
/*     */     //   1: ifnonnull -> 5
/*     */     //   4: return
/*     */     //   5: iconst_0
/*     */     //   6: istore_2
/*     */     //   7: iconst_0
/*     */     //   8: istore_3
/*     */     //   9: iconst_0
/*     */     //   10: istore #4
/*     */     //   12: ldc ''
/*     */     //   14: astore #5
/*     */     //   16: dconst_0
/*     */     //   17: dstore #6
/*     */     //   19: dconst_0
/*     */     //   20: dstore #8
/*     */     //   22: dconst_0
/*     */     //   23: dstore #10
/*     */     //   25: dconst_0
/*     */     //   26: dstore #12
/*     */     //   28: dconst_0
/*     */     //   29: dstore #14
/*     */     //   31: dconst_0
/*     */     //   32: dstore #16
/*     */     //   34: dconst_0
/*     */     //   35: dstore #18
/*     */     //   37: dconst_0
/*     */     //   38: dstore #20
/*     */     //   40: dconst_0
/*     */     //   41: dstore #22
/*     */     //   43: dconst_0
/*     */     //   44: dstore #24
/*     */     //   46: dconst_0
/*     */     //   47: dstore #26
/*     */     //   49: dconst_0
/*     */     //   50: dstore #28
/*     */     //   52: dconst_0
/*     */     //   53: dstore #30
/*     */     //   55: dconst_0
/*     */     //   56: dstore #32
/*     */     //   58: aconst_null
/*     */     //   59: astore #34
/*     */     //   61: aload_1
/*     */     //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   65: ldc 'cnt1'
/*     */     //   67: aload_1
/*     */     //   68: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   71: ldc 'cnt1'
/*     */     //   73: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   76: dconst_1
/*     */     //   77: dadd
/*     */     //   78: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   81: aload_1
/*     */     //   82: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   85: ldc 'cnt1'
/*     */     //   87: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   90: dconst_1
/*     */     //   91: dcmpl
/*     */     //   92: ifne -> 114
/*     */     //   95: aload_1
/*     */     //   96: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   99: ldc 'cnt2'
/*     */     //   101: aload_1
/*     */     //   102: invokevirtual m_20205_ : ()F
/*     */     //   105: fconst_1
/*     */     //   106: fadd
/*     */     //   107: f2d
/*     */     //   108: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   111: goto -> 136
/*     */     //   114: aload_1
/*     */     //   115: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   118: ldc 'cnt2'
/*     */     //   120: aload_1
/*     */     //   121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   124: ldc 'cnt2'
/*     */     //   126: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   129: ldc2_w 1.5
/*     */     //   132: dadd
/*     */     //   133: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   136: aload_1
/*     */     //   137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   140: ldc 'cnt2'
/*     */     //   142: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   145: dstore #20
/*     */     //   147: aload_1
/*     */     //   148: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   151: ifeq -> 191
/*     */     //   154: aload_1
/*     */     //   155: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   158: astore #35
/*     */     //   160: aload #35
/*     */     //   162: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   165: invokevirtual m_5776_ : ()Z
/*     */     //   168: ifne -> 191
/*     */     //   171: aload #35
/*     */     //   173: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   176: dup
/*     */     //   177: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   180: iconst_4
/*     */     //   181: iconst_4
/*     */     //   182: iconst_0
/*     */     //   183: iconst_0
/*     */     //   184: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   187: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   190: pop
/*     */     //   191: aload_1
/*     */     //   192: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   195: ldc 'cnt1'
/*     */     //   197: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   200: ldc2_w 10.0
/*     */     //   203: dcmpg
/*     */     //   204: ifgt -> 855
/*     */     //   207: aload_1
/*     */     //   208: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   211: ifeq -> 229
/*     */     //   214: aload_1
/*     */     //   215: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   218: astore #35
/*     */     //   220: aload #35
/*     */     //   222: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*     */     //   225: iconst_1
/*     */     //   226: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
/*     */     //   229: aload_1
/*     */     //   230: invokevirtual m_146908_ : ()F
/*     */     //   233: ldc 90.0
/*     */     //   235: fadd
/*     */     //   236: f2d
/*     */     //   237: invokestatic toRadians : (D)D
/*     */     //   240: dstore #14
/*     */     //   242: aload_1
/*     */     //   243: invokevirtual m_146909_ : ()F
/*     */     //   246: f2d
/*     */     //   247: invokestatic toRadians : (D)D
/*     */     //   250: dstore #16
/*     */     //   252: aload_1
/*     */     //   253: invokevirtual m_20185_ : ()D
/*     */     //   256: dload #14
/*     */     //   258: invokestatic cos : (D)D
/*     */     //   261: dload #16
/*     */     //   263: invokestatic cos : (D)D
/*     */     //   266: dmul
/*     */     //   267: dload #20
/*     */     //   269: dmul
/*     */     //   270: dadd
/*     */     //   271: dstore #6
/*     */     //   273: aload_1
/*     */     //   274: invokevirtual m_20186_ : ()D
/*     */     //   277: aload_1
/*     */     //   278: invokevirtual m_20206_ : ()F
/*     */     //   281: f2d
/*     */     //   282: ldc2_w 0.75
/*     */     //   285: dmul
/*     */     //   286: dadd
/*     */     //   287: dload #16
/*     */     //   289: invokestatic sin : (D)D
/*     */     //   292: ldc2_w -1.0
/*     */     //   295: dmul
/*     */     //   296: dload #20
/*     */     //   298: dmul
/*     */     //   299: dadd
/*     */     //   300: dstore #8
/*     */     //   302: aload_1
/*     */     //   303: invokevirtual m_20189_ : ()D
/*     */     //   306: dload #14
/*     */     //   308: invokestatic sin : (D)D
/*     */     //   311: dload #16
/*     */     //   313: invokestatic cos : (D)D
/*     */     //   316: dmul
/*     */     //   317: dload #20
/*     */     //   319: dmul
/*     */     //   320: dadd
/*     */     //   321: dstore #10
/*     */     //   323: aload_0
/*     */     //   324: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   327: ifeq -> 752
/*     */     //   330: aload_0
/*     */     //   331: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   334: astore #35
/*     */     //   336: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.FRAME : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   339: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   342: checkcast net/minecraft/world/entity/EntityType
/*     */     //   345: aload #35
/*     */     //   347: aconst_null
/*     */     //   348: aconst_null
/*     */     //   349: dload #6
/*     */     //   351: dload #8
/*     */     //   353: dload #10
/*     */     //   355: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   358: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
/*     */     //   361: iconst_0
/*     */     //   362: iconst_0
/*     */     //   363: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
/*     */     //   366: astore #36
/*     */     //   368: aload #36
/*     */     //   370: ifnull -> 752
/*     */     //   373: aload #36
/*     */     //   375: aload_0
/*     */     //   376: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   381: invokeinterface m_188501_ : ()F
/*     */     //   386: ldc 360.0
/*     */     //   388: fmul
/*     */     //   389: invokevirtual m_146922_ : (F)V
/*     */     //   392: aload_1
/*     */     //   393: aload #36
/*     */     //   395: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   398: aload #36
/*     */     //   400: astore #37
/*     */     //   402: aload #37
/*     */     //   404: aload_1
/*     */     //   405: invokevirtual m_146908_ : ()F
/*     */     //   408: invokevirtual m_146922_ : (F)V
/*     */     //   411: aload #37
/*     */     //   413: aload_1
/*     */     //   414: invokevirtual m_146909_ : ()F
/*     */     //   417: invokevirtual m_146926_ : (F)V
/*     */     //   420: aload #37
/*     */     //   422: aload #37
/*     */     //   424: invokevirtual m_146908_ : ()F
/*     */     //   427: invokevirtual m_5618_ : (F)V
/*     */     //   430: aload #37
/*     */     //   432: aload #37
/*     */     //   434: invokevirtual m_146908_ : ()F
/*     */     //   437: invokevirtual m_5616_ : (F)V
/*     */     //   440: aload #37
/*     */     //   442: aload #37
/*     */     //   444: invokevirtual m_146908_ : ()F
/*     */     //   447: putfield f_19859_ : F
/*     */     //   450: aload #37
/*     */     //   452: aload #37
/*     */     //   454: invokevirtual m_146909_ : ()F
/*     */     //   457: putfield f_19860_ : F
/*     */     //   460: aload #37
/*     */     //   462: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   465: ifeq -> 495
/*     */     //   468: aload #37
/*     */     //   470: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   473: astore #38
/*     */     //   475: aload #38
/*     */     //   477: aload #38
/*     */     //   479: invokevirtual m_146908_ : ()F
/*     */     //   482: putfield f_20884_ : F
/*     */     //   485: aload #38
/*     */     //   487: aload #38
/*     */     //   489: invokevirtual m_146908_ : ()F
/*     */     //   492: putfield f_20886_ : F
/*     */     //   495: aload #36
/*     */     //   497: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   500: ldc 'NameRanged_ranged'
/*     */     //   502: dconst_0
/*     */     //   503: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   506: aload #36
/*     */     //   508: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   511: ldc 'friend_num'
/*     */     //   513: dconst_0
/*     */     //   514: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   517: aload #36
/*     */     //   519: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   522: ldc 'OWNER_UUID'
/*     */     //   524: ldc ''
/*     */     //   526: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   529: aload #36
/*     */     //   531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   534: ldc 'NameRanged_ranged_keep'
/*     */     //   536: aload_1
/*     */     //   537: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   540: ldc 'NameRanged'
/*     */     //   542: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   545: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   548: aload #36
/*     */     //   550: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   553: ldc 'friend_num_keep'
/*     */     //   555: aload_1
/*     */     //   556: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   559: ldc 'friend_num'
/*     */     //   561: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   564: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   567: aload #36
/*     */     //   569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   572: ldc 'OWNER_UUID_keep'
/*     */     //   574: aload_1
/*     */     //   575: invokevirtual m_20149_ : ()Ljava/lang/String;
/*     */     //   578: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   581: aload #36
/*     */     //   583: astore #37
/*     */     //   585: aload #37
/*     */     //   587: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   590: invokevirtual m_5776_ : ()Z
/*     */     //   593: ifne -> 688
/*     */     //   596: aload #37
/*     */     //   598: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   601: ifnull -> 688
/*     */     //   604: aload #37
/*     */     //   606: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   609: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*     */     //   612: new net/minecraft/commands/CommandSourceStack
/*     */     //   615: dup
/*     */     //   616: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*     */     //   619: aload #37
/*     */     //   621: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   624: aload #37
/*     */     //   626: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*     */     //   629: aload #37
/*     */     //   631: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   634: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   637: ifeq -> 651
/*     */     //   640: aload #37
/*     */     //   642: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   645: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   648: goto -> 652
/*     */     //   651: aconst_null
/*     */     //   652: iconst_4
/*     */     //   653: aload #37
/*     */     //   655: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   658: invokeinterface getString : ()Ljava/lang/String;
/*     */     //   663: aload #37
/*     */     //   665: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   668: aload #37
/*     */     //   670: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   673: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   676: aload #37
/*     */     //   678: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   681: ldc_w 'data merge entity @s {NoAI:1b}'
/*     */     //   684: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*     */     //   687: pop
/*     */     //   688: aload #36
/*     */     //   690: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   693: ifeq -> 744
/*     */     //   696: aload #36
/*     */     //   698: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   701: astore #37
/*     */     //   703: aload #37
/*     */     //   705: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   708: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   711: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   714: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   717: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   720: ifeq -> 744
/*     */     //   723: aload #37
/*     */     //   725: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   728: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   731: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   734: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   737: aload_1
/*     */     //   738: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   741: invokevirtual m_22100_ : (D)V
/*     */     //   744: aload #35
/*     */     //   746: aload #36
/*     */     //   748: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   751: pop
/*     */     //   752: aload_0
/*     */     //   753: instanceof net/minecraft/world/level/Level
/*     */     //   756: ifeq -> 855
/*     */     //   759: aload_0
/*     */     //   760: checkcast net/minecraft/world/level/Level
/*     */     //   763: astore #35
/*     */     //   765: aload #35
/*     */     //   767: invokevirtual m_5776_ : ()Z
/*     */     //   770: ifne -> 817
/*     */     //   773: aload #35
/*     */     //   775: aconst_null
/*     */     //   776: dload #6
/*     */     //   778: dload #8
/*     */     //   780: dload #10
/*     */     //   782: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   785: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   788: new net/minecraft/resources/ResourceLocation
/*     */     //   791: dup
/*     */     //   792: ldc_w 'jujutsucraft:frame_set'
/*     */     //   795: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   798: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   803: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   806: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   809: fconst_1
/*     */     //   810: fconst_1
/*     */     //   811: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   814: goto -> 855
/*     */     //   817: aload #35
/*     */     //   819: dload #6
/*     */     //   821: dload #8
/*     */     //   823: dload #10
/*     */     //   825: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   828: new net/minecraft/resources/ResourceLocation
/*     */     //   831: dup
/*     */     //   832: ldc_w 'jujutsucraft:frame_set'
/*     */     //   835: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   838: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   843: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   846: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   849: fconst_1
/*     */     //   850: fconst_1
/*     */     //   851: iconst_0
/*     */     //   852: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   855: aload_1
/*     */     //   856: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   859: ldc 'cnt1'
/*     */     //   861: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   864: ldc2_w 10.0
/*     */     //   867: dcmpl
/*     */     //   868: iflt -> 1464
/*     */     //   871: aload_1
/*     */     //   872: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   875: ldc_w 'cnt3'
/*     */     //   878: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   881: dconst_0
/*     */     //   882: dcmpl
/*     */     //   883: ifne -> 1129
/*     */     //   886: aload_1
/*     */     //   887: instanceof net/minecraft/world/entity/Mob
/*     */     //   890: ifeq -> 907
/*     */     //   893: aload_1
/*     */     //   894: checkcast net/minecraft/world/entity/Mob
/*     */     //   897: astore #35
/*     */     //   899: aload #35
/*     */     //   901: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   904: goto -> 908
/*     */     //   907: aconst_null
/*     */     //   908: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   911: ifeq -> 1089
/*     */     //   914: aload_1
/*     */     //   915: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   918: ldc_w 'PRESS_Z'
/*     */     //   921: iconst_0
/*     */     //   922: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   925: aload_1
/*     */     //   926: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   929: ldc2_w 8.0
/*     */     //   932: dcmpl
/*     */     //   933: ifle -> 1089
/*     */     //   936: aload_1
/*     */     //   937: instanceof net/minecraft/world/entity/Mob
/*     */     //   940: ifeq -> 957
/*     */     //   943: aload_1
/*     */     //   944: checkcast net/minecraft/world/entity/Mob
/*     */     //   947: astore #36
/*     */     //   949: aload #36
/*     */     //   951: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   954: goto -> 958
/*     */     //   957: aconst_null
/*     */     //   958: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   961: ldc_w 'skill'
/*     */     //   964: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   967: dconst_0
/*     */     //   968: dcmpl
/*     */     //   969: ifeq -> 1078
/*     */     //   972: aload_1
/*     */     //   973: instanceof net/minecraft/world/entity/Mob
/*     */     //   976: ifeq -> 993
/*     */     //   979: aload_1
/*     */     //   980: checkcast net/minecraft/world/entity/Mob
/*     */     //   983: astore #37
/*     */     //   985: aload #37
/*     */     //   987: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   990: goto -> 994
/*     */     //   993: aconst_null
/*     */     //   994: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   997: ldc_w 'skill'
/*     */     //   1000: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1003: dconst_0
/*     */     //   1004: dcmpl
/*     */     //   1005: ifeq -> 1042
/*     */     //   1008: aload_1
/*     */     //   1009: instanceof net/minecraft/world/entity/Mob
/*     */     //   1012: ifeq -> 1029
/*     */     //   1015: aload_1
/*     */     //   1016: checkcast net/minecraft/world/entity/Mob
/*     */     //   1019: astore #38
/*     */     //   1021: aload #38
/*     */     //   1023: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1026: goto -> 1030
/*     */     //   1029: aconst_null
/*     */     //   1030: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1033: ldc_w 'attack'
/*     */     //   1036: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   1039: ifne -> 1078
/*     */     //   1042: aload_1
/*     */     //   1043: instanceof net/minecraft/world/entity/Mob
/*     */     //   1046: ifeq -> 1063
/*     */     //   1049: aload_1
/*     */     //   1050: checkcast net/minecraft/world/entity/Mob
/*     */     //   1053: astore #39
/*     */     //   1055: aload #39
/*     */     //   1057: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1060: goto -> 1064
/*     */     //   1063: aconst_null
/*     */     //   1064: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1067: ldc_w 'Damage'
/*     */     //   1070: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1073: dconst_0
/*     */     //   1074: dcmpl
/*     */     //   1075: ifne -> 1089
/*     */     //   1078: aload_1
/*     */     //   1079: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1082: ldc_w 'PRESS_Z'
/*     */     //   1085: iconst_1
/*     */     //   1086: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1089: aload_1
/*     */     //   1090: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1093: ldc_w 'PRESS_Z'
/*     */     //   1096: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   1099: ifeq -> 1118
/*     */     //   1102: aload_1
/*     */     //   1103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1106: ldc 'cnt1'
/*     */     //   1108: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1111: ldc2_w 15.0
/*     */     //   1114: dcmpl
/*     */     //   1115: iflt -> 1129
/*     */     //   1118: aload_1
/*     */     //   1119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1122: ldc_w 'cnt3'
/*     */     //   1125: dconst_1
/*     */     //   1126: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1129: aload_1
/*     */     //   1130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1133: ldc_w 'cnt3'
/*     */     //   1136: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1139: dconst_0
/*     */     //   1140: dcmpl
/*     */     //   1141: ifeq -> 1464
/*     */     //   1144: aload_1
/*     */     //   1145: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1148: aload_1
/*     */     //   1149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1152: ldc_w 'skill'
/*     */     //   1155: ldc2_w 1900.0
/*     */     //   1158: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1161: aload_1
/*     */     //   1162: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1165: ifeq -> 1211
/*     */     //   1168: aload_1
/*     */     //   1169: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1172: astore #35
/*     */     //   1174: aload #35
/*     */     //   1176: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1179: invokevirtual m_5776_ : ()Z
/*     */     //   1182: ifne -> 1211
/*     */     //   1185: aload #35
/*     */     //   1187: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   1190: dup
/*     */     //   1191: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1194: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1197: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1200: iconst_5
/*     */     //   1201: iconst_0
/*     */     //   1202: iconst_0
/*     */     //   1203: iconst_0
/*     */     //   1204: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   1207: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   1210: pop
/*     */     //   1211: aload_1
/*     */     //   1212: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1215: ldc 'cnt1'
/*     */     //   1217: ldc2_w 2.0
/*     */     //   1220: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1223: aload_1
/*     */     //   1224: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1227: ifne -> 1464
/*     */     //   1230: aload_0
/*     */     //   1231: ldc_w net/mcreator/jujutsucraft/entity/FrameEntity
/*     */     //   1234: new net/minecraft/world/phys/Vec3
/*     */     //   1237: dup
/*     */     //   1238: aload_1
/*     */     //   1239: invokevirtual m_20185_ : ()D
/*     */     //   1242: aload_1
/*     */     //   1243: invokevirtual m_20186_ : ()D
/*     */     //   1246: aload_1
/*     */     //   1247: invokevirtual m_20206_ : ()F
/*     */     //   1250: f2d
/*     */     //   1251: ldc2_w 0.75
/*     */     //   1254: dmul
/*     */     //   1255: dadd
/*     */     //   1256: aload_1
/*     */     //   1257: invokevirtual m_20189_ : ()D
/*     */     //   1260: invokespecial <init> : (DDD)V
/*     */     //   1263: ldc2_w 8.0
/*     */     //   1266: aload_1
/*     */     //   1267: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   1270: dmul
/*     */     //   1271: ldc2_w 8.0
/*     */     //   1274: aload_1
/*     */     //   1275: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   1278: dmul
/*     */     //   1279: ldc2_w 8.0
/*     */     //   1282: aload_1
/*     */     //   1283: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   1286: dmul
/*     */     //   1287: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*     */     //   1290: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   1295: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   1300: invokeinterface isEmpty : ()Z
/*     */     //   1305: ifne -> 1464
/*     */     //   1308: aload_0
/*     */     //   1309: ldc_w net/mcreator/jujutsucraft/entity/FrameEntity
/*     */     //   1312: new net/minecraft/world/phys/Vec3
/*     */     //   1315: dup
/*     */     //   1316: aload_1
/*     */     //   1317: invokevirtual m_20185_ : ()D
/*     */     //   1320: aload_1
/*     */     //   1321: invokevirtual m_20186_ : ()D
/*     */     //   1324: aload_1
/*     */     //   1325: invokevirtual m_20206_ : ()F
/*     */     //   1328: f2d
/*     */     //   1329: ldc2_w 0.75
/*     */     //   1332: dmul
/*     */     //   1333: dadd
/*     */     //   1334: aload_1
/*     */     //   1335: invokevirtual m_20189_ : ()D
/*     */     //   1338: invokespecial <init> : (DDD)V
/*     */     //   1341: ldc2_w 8.0
/*     */     //   1344: aload_1
/*     */     //   1345: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   1348: dmul
/*     */     //   1349: ldc2_w 8.0
/*     */     //   1352: aload_1
/*     */     //   1353: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   1356: dmul
/*     */     //   1357: ldc2_w 8.0
/*     */     //   1360: aload_1
/*     */     //   1361: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   1364: dmul
/*     */     //   1365: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*     */     //   1368: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   1373: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   1378: invokeinterface stream : ()Ljava/util/stream/Stream;
/*     */     //   1383: new net/mcreator/jujutsucraft/procedures/SkillExplodeAirProcedure$1
/*     */     //   1386: dup
/*     */     //   1387: invokespecial <init> : ()V
/*     */     //   1390: aload_1
/*     */     //   1391: invokevirtual m_20185_ : ()D
/*     */     //   1394: aload_1
/*     */     //   1395: invokevirtual m_20186_ : ()D
/*     */     //   1398: aload_1
/*     */     //   1399: invokevirtual m_20206_ : ()F
/*     */     //   1402: f2d
/*     */     //   1403: ldc2_w 0.75
/*     */     //   1406: dmul
/*     */     //   1407: dadd
/*     */     //   1408: aload_1
/*     */     //   1409: invokevirtual m_20189_ : ()D
/*     */     //   1412: invokevirtual compareDistOf : (DDD)Ljava/util/Comparator;
/*     */     //   1415: invokeinterface sorted : (Ljava/util/Comparator;)Ljava/util/stream/Stream;
/*     */     //   1420: invokeinterface findFirst : ()Ljava/util/Optional;
/*     */     //   1425: aconst_null
/*     */     //   1426: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   1429: checkcast net/minecraft/world/entity/Entity
/*     */     //   1432: astore #34
/*     */     //   1434: aload #34
/*     */     //   1436: invokevirtual m_20185_ : ()D
/*     */     //   1439: aload #34
/*     */     //   1441: invokevirtual m_20186_ : ()D
/*     */     //   1444: aload #34
/*     */     //   1446: invokevirtual m_20206_ : ()F
/*     */     //   1449: f2d
/*     */     //   1450: ldc2_w 0.5
/*     */     //   1453: dmul
/*     */     //   1454: dadd
/*     */     //   1455: aload #34
/*     */     //   1457: invokevirtual m_20189_ : ()D
/*     */     //   1460: aload_1
/*     */     //   1461: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   1464: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #33	-> 0
/*     */     //   #34	-> 4
/*     */     //   #35	-> 5
/*     */     //   #36	-> 7
/*     */     //   #37	-> 9
/*     */     //   #38	-> 12
/*     */     //   #39	-> 16
/*     */     //   #40	-> 19
/*     */     //   #41	-> 22
/*     */     //   #42	-> 25
/*     */     //   #43	-> 28
/*     */     //   #44	-> 31
/*     */     //   #45	-> 34
/*     */     //   #46	-> 37
/*     */     //   #47	-> 40
/*     */     //   #48	-> 43
/*     */     //   #49	-> 46
/*     */     //   #50	-> 49
/*     */     //   #51	-> 52
/*     */     //   #52	-> 55
/*     */     //   #53	-> 58
/*     */     //   #54	-> 61
/*     */     //   #55	-> 81
/*     */     //   #56	-> 95
/*     */     //   #58	-> 114
/*     */     //   #60	-> 136
/*     */     //   #61	-> 147
/*     */     //   #62	-> 171
/*     */     //   #63	-> 191
/*     */     //   #64	-> 207
/*     */     //   #65	-> 220
/*     */     //   #66	-> 229
/*     */     //   #67	-> 242
/*     */     //   #68	-> 252
/*     */     //   #69	-> 273
/*     */     //   #70	-> 302
/*     */     //   #71	-> 323
/*     */     //   #72	-> 336
/*     */     //   #73	-> 368
/*     */     //   #74	-> 373
/*     */     //   #75	-> 392
/*     */     //   #77	-> 398
/*     */     //   #78	-> 402
/*     */     //   #79	-> 411
/*     */     //   #80	-> 420
/*     */     //   #81	-> 430
/*     */     //   #82	-> 440
/*     */     //   #83	-> 450
/*     */     //   #84	-> 460
/*     */     //   #85	-> 475
/*     */     //   #86	-> 485
/*     */     //   #89	-> 495
/*     */     //   #90	-> 506
/*     */     //   #91	-> 517
/*     */     //   #92	-> 529
/*     */     //   #93	-> 548
/*     */     //   #94	-> 567
/*     */     //   #96	-> 581
/*     */     //   #97	-> 585
/*     */     //   #98	-> 604
/*     */     //   #99	-> 655
/*     */     //   #98	-> 684
/*     */     //   #102	-> 688
/*     */     //   #103	-> 723
/*     */     //   #104	-> 744
/*     */     //   #107	-> 752
/*     */     //   #108	-> 765
/*     */     //   #109	-> 773
/*     */     //   #111	-> 817
/*     */     //   #115	-> 855
/*     */     //   #116	-> 871
/*     */     //   #117	-> 886
/*     */     //   #118	-> 914
/*     */     //   #119	-> 925
/*     */     //   #120	-> 936
/*     */     //   #121	-> 972
/*     */     //   #122	-> 1008
/*     */     //   #123	-> 1042
/*     */     //   #124	-> 1078
/*     */     //   #128	-> 1089
/*     */     //   #129	-> 1118
/*     */     //   #132	-> 1129
/*     */     //   #133	-> 1144
/*     */     //   #134	-> 1148
/*     */     //   #135	-> 1161
/*     */     //   #136	-> 1185
/*     */     //   #137	-> 1211
/*     */     //   #138	-> 1223
/*     */     //   #139	-> 1230
/*     */     //   #140	-> 1275
/*     */     //   #139	-> 1287
/*     */     //   #140	-> 1300
/*     */     //   #141	-> 1308
/*     */     //   #142	-> 1353
/*     */     //   #141	-> 1365
/*     */     //   #142	-> 1378
/*     */     //   #146	-> 1391
/*     */     //   #142	-> 1415
/*     */     //   #146	-> 1420
/*     */     //   #147	-> 1434
/*     */     //   #152	-> 1464
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   160	31	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   220	9	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   475	20	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   402	93	37	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   585	103	37	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   703	41	37	_livingEntity40	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   368	384	36	entityinstance	Lnet/minecraft/world/entity/Entity;
/*     */     //   336	416	35	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   765	90	35	_level	Lnet/minecraft/world/level/Level;
/*     */     //   899	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   949	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   985	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1021	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1055	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1174	37	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   0	1465	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	1465	1	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   7	1458	2	logic_a	Z
/*     */     //   9	1456	3	SUCCESS	Z
/*     */     //   12	1453	4	move_flag	Z
/*     */     //   16	1449	5	STR1	Ljava/lang/String;
/*     */     //   19	1446	6	x_pos	D
/*     */     //   22	1443	8	y_pos	D
/*     */     //   25	1440	10	z_pos	D
/*     */     //   28	1437	12	HP	D
/*     */     //   31	1434	14	yaw	D
/*     */     //   34	1431	16	pitch	D
/*     */     //   37	1428	18	size	D
/*     */     //   40	1425	20	dis	D
/*     */     //   43	1422	22	x_power	D
/*     */     //   46	1419	24	y_power	D
/*     */     //   49	1416	26	z_power	D
/*     */     //   52	1413	28	max_num	D
/*     */     //   55	1410	30	strength	D
/*     */     //   58	1407	32	distance	D
/*     */     //   61	1404	34	entity_	Lnet/minecraft/world/entity/Entity;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillExplodeAirProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */