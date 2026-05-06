/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.DomainExpansionEntityEntity;
/*     */ import net.minecraft.commands.arguments.blocks.BlockStateParser;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DomainExpansionBattleProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload #7
/*     */     //   2: ifnonnull -> 6
/*     */     //   5: return
/*     */     //   6: iconst_0
/*     */     //   7: istore #8
/*     */     //   9: iconst_0
/*     */     //   10: istore #9
/*     */     //   12: iconst_0
/*     */     //   13: istore #10
/*     */     //   15: aconst_null
/*     */     //   16: astore #11
/*     */     //   18: dconst_0
/*     */     //   19: dstore #12
/*     */     //   21: dconst_0
/*     */     //   22: dstore #14
/*     */     //   24: dconst_0
/*     */     //   25: dstore #16
/*     */     //   27: dconst_0
/*     */     //   28: dstore #18
/*     */     //   30: dconst_0
/*     */     //   31: dstore #20
/*     */     //   33: dconst_0
/*     */     //   34: dstore #22
/*     */     //   36: dconst_0
/*     */     //   37: dstore #24
/*     */     //   39: dconst_0
/*     */     //   40: dstore #26
/*     */     //   42: dconst_0
/*     */     //   43: dstore #28
/*     */     //   45: dconst_0
/*     */     //   46: dstore #30
/*     */     //   48: dconst_0
/*     */     //   49: dstore #32
/*     */     //   51: dconst_0
/*     */     //   52: dstore #34
/*     */     //   54: dconst_0
/*     */     //   55: dstore #36
/*     */     //   57: dconst_0
/*     */     //   58: dstore #38
/*     */     //   60: dconst_0
/*     */     //   61: dstore #40
/*     */     //   63: dconst_0
/*     */     //   64: dstore #42
/*     */     //   66: dconst_0
/*     */     //   67: dstore #44
/*     */     //   69: dconst_0
/*     */     //   70: dstore #46
/*     */     //   72: ldc ''
/*     */     //   74: astore #48
/*     */     //   76: ldc ''
/*     */     //   78: astore #49
/*     */     //   80: ldc ''
/*     */     //   82: astore #50
/*     */     //   84: ldc ''
/*     */     //   86: astore #51
/*     */     //   88: ldc ''
/*     */     //   90: astore #52
/*     */     //   92: getstatic net/minecraft/world/level/block/Blocks.f_50016_ : Lnet/minecraft/world/level/block/Block;
/*     */     //   95: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
/*     */     //   98: astore #53
/*     */     //   100: aload #7
/*     */     //   102: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   105: ldc 'skill_domain'
/*     */     //   107: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   110: dconst_0
/*     */     //   111: dcmpl
/*     */     //   112: ifle -> 128
/*     */     //   115: aload #7
/*     */     //   117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   120: ldc 'skill_domain'
/*     */     //   122: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   125: goto -> 138
/*     */     //   128: aload #7
/*     */     //   130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   133: ldc 'select'
/*     */     //   135: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   138: dstore #24
/*     */     //   140: aload #7
/*     */     //   142: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   145: ifeq -> 229
/*     */     //   148: aload #7
/*     */     //   150: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   153: astore #55
/*     */     //   155: aload #55
/*     */     //   157: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   160: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   163: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   166: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   169: ifeq -> 229
/*     */     //   172: aload #7
/*     */     //   174: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   177: ifeq -> 225
/*     */     //   180: aload #7
/*     */     //   182: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   185: astore #54
/*     */     //   187: aload #54
/*     */     //   189: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   192: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   195: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   198: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   201: ifeq -> 225
/*     */     //   204: aload #54
/*     */     //   206: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   209: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   212: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   215: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   218: invokevirtual m_19564_ : ()I
/*     */     //   221: i2d
/*     */     //   222: goto -> 239
/*     */     //   225: dconst_0
/*     */     //   226: goto -> 239
/*     */     //   229: aload #7
/*     */     //   231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   234: ldc 'cnt2'
/*     */     //   236: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   239: dstore #44
/*     */     //   241: aload #7
/*     */     //   243: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*     */     //   246: aload #7
/*     */     //   248: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   251: ldc 'domain_outside'
/*     */     //   253: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   256: astore #49
/*     */     //   258: aload #7
/*     */     //   260: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   263: ldc 'domain_inside'
/*     */     //   265: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   268: astore #48
/*     */     //   270: aload #7
/*     */     //   272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   275: ldc 'domain_floor'
/*     */     //   277: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   280: astore #51
/*     */     //   282: dload #44
/*     */     //   284: dconst_0
/*     */     //   285: dcmpl
/*     */     //   286: ifle -> 293
/*     */     //   289: iconst_1
/*     */     //   290: goto -> 294
/*     */     //   293: iconst_0
/*     */     //   294: istore #10
/*     */     //   296: aload #7
/*     */     //   298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   301: ldc 'Failed'
/*     */     //   303: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   306: ifeq -> 326
/*     */     //   309: aload #7
/*     */     //   311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   314: ldc 'Cover'
/*     */     //   316: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   319: ifne -> 326
/*     */     //   322: iconst_1
/*     */     //   323: goto -> 327
/*     */     //   326: iconst_0
/*     */     //   327: istore #9
/*     */     //   329: iload #9
/*     */     //   331: ifeq -> 757
/*     */     //   334: aload #7
/*     */     //   336: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   339: ifeq -> 757
/*     */     //   342: aload #7
/*     */     //   344: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   347: astore #56
/*     */     //   349: aload #56
/*     */     //   351: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   354: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   357: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   360: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   363: ifeq -> 757
/*     */     //   366: ldc2_w 5.0
/*     */     //   369: dstore #18
/*     */     //   371: dload_1
/*     */     //   372: dload #18
/*     */     //   374: dsub
/*     */     //   375: invokestatic round : (D)J
/*     */     //   378: l2d
/*     */     //   379: dstore #20
/*     */     //   381: iconst_0
/*     */     //   382: istore #57
/*     */     //   384: iload #57
/*     */     //   386: dload #18
/*     */     //   388: ldc2_w 2.0
/*     */     //   391: dmul
/*     */     //   392: invokestatic round : (D)J
/*     */     //   395: l2i
/*     */     //   396: if_icmpge -> 757
/*     */     //   399: dload_1
/*     */     //   400: invokestatic round : (D)J
/*     */     //   403: l2d
/*     */     //   404: dload #20
/*     */     //   406: dsub
/*     */     //   407: dstore #12
/*     */     //   409: dload #12
/*     */     //   411: dload #12
/*     */     //   413: dmul
/*     */     //   414: dstore #12
/*     */     //   416: dload_3
/*     */     //   417: dload #18
/*     */     //   419: dsub
/*     */     //   420: invokestatic round : (D)J
/*     */     //   423: l2d
/*     */     //   424: dstore #38
/*     */     //   426: iconst_0
/*     */     //   427: istore #58
/*     */     //   429: iload #58
/*     */     //   431: dload #18
/*     */     //   433: ldc2_w 2.0
/*     */     //   436: dmul
/*     */     //   437: invokestatic round : (D)J
/*     */     //   440: l2i
/*     */     //   441: if_icmpge -> 737
/*     */     //   444: dload_3
/*     */     //   445: invokestatic round : (D)J
/*     */     //   448: l2d
/*     */     //   449: dload #38
/*     */     //   451: dsub
/*     */     //   452: dstore #40
/*     */     //   454: dload #40
/*     */     //   456: dload #40
/*     */     //   458: dmul
/*     */     //   459: dstore #40
/*     */     //   461: dload #5
/*     */     //   463: dload #18
/*     */     //   465: dsub
/*     */     //   466: invokestatic round : (D)J
/*     */     //   469: l2d
/*     */     //   470: dstore #26
/*     */     //   472: iconst_0
/*     */     //   473: istore #59
/*     */     //   475: iload #59
/*     */     //   477: dload #18
/*     */     //   479: ldc2_w 2.0
/*     */     //   482: dmul
/*     */     //   483: invokestatic round : (D)J
/*     */     //   486: l2i
/*     */     //   487: if_icmpge -> 717
/*     */     //   490: dload #5
/*     */     //   492: invokestatic round : (D)J
/*     */     //   495: l2d
/*     */     //   496: dload #26
/*     */     //   498: dsub
/*     */     //   499: dstore #22
/*     */     //   501: dload #22
/*     */     //   503: dload #22
/*     */     //   505: dmul
/*     */     //   506: dstore #22
/*     */     //   508: invokestatic random : ()D
/*     */     //   511: ldc2_w 0.1
/*     */     //   514: dcmpg
/*     */     //   515: ifge -> 705
/*     */     //   518: dload #20
/*     */     //   520: dload #38
/*     */     //   522: dload #26
/*     */     //   524: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   527: astore #54
/*     */     //   529: aload_0
/*     */     //   530: aload #54
/*     */     //   532: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
/*     */     //   537: astore #53
/*     */     //   539: aload #53
/*     */     //   541: new net/minecraft/resources/ResourceLocation
/*     */     //   544: dup
/*     */     //   545: ldc 'jujutsucraft:barrier'
/*     */     //   547: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   550: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   553: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   556: ifeq -> 705
/*     */     //   559: aload #53
/*     */     //   561: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
/*     */     //   564: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModBlocks.IN_BARRIER : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   567: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   570: if_acmpeq -> 705
/*     */     //   573: aload #53
/*     */     //   575: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
/*     */     //   578: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModBlocks.JUJUTSU_BARRIER : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   581: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   584: if_acmpeq -> 705
/*     */     //   587: aload #53
/*     */     //   589: invokestatic valueOf : (Ljava/lang/Object;)Ljava/lang/String;
/*     */     //   592: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   597: ldc '}'
/*     */     //   599: ldc ''
/*     */     //   601: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*     */     //   604: ldc 'Block{'
/*     */     //   606: ldc ''
/*     */     //   608: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*     */     //   611: astore #49
/*     */     //   613: aload #51
/*     */     //   615: aload #49
/*     */     //   617: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   620: ifne -> 705
/*     */     //   623: iconst_1
/*     */     //   624: istore #8
/*     */     //   626: aload_0
/*     */     //   627: invokeinterface m_5776_ : ()Z
/*     */     //   632: ifne -> 717
/*     */     //   635: aload_0
/*     */     //   636: aload #54
/*     */     //   638: invokeinterface m_7702_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;
/*     */     //   643: astore #55
/*     */     //   645: aload #55
/*     */     //   647: ifnull -> 663
/*     */     //   650: aload #55
/*     */     //   652: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   655: ldc 'old_block'
/*     */     //   657: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   660: goto -> 665
/*     */     //   663: ldc ''
/*     */     //   665: astore #50
/*     */     //   667: aload_0
/*     */     //   668: aload #54
/*     */     //   670: aload #51
/*     */     //   672: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   675: aload_0
/*     */     //   676: aload #54
/*     */     //   678: invokeinterface m_7702_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;
/*     */     //   683: astore #60
/*     */     //   685: aload #60
/*     */     //   687: ifnull -> 702
/*     */     //   690: aload #60
/*     */     //   692: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   695: ldc 'old_block'
/*     */     //   697: aload #50
/*     */     //   699: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   702: goto -> 717
/*     */     //   705: dload #26
/*     */     //   707: dconst_1
/*     */     //   708: dadd
/*     */     //   709: dstore #26
/*     */     //   711: iinc #59, 1
/*     */     //   714: goto -> 475
/*     */     //   717: dload #38
/*     */     //   719: dconst_1
/*     */     //   720: dadd
/*     */     //   721: dstore #38
/*     */     //   723: iload #8
/*     */     //   725: ifeq -> 731
/*     */     //   728: goto -> 737
/*     */     //   731: iinc #58, 1
/*     */     //   734: goto -> 429
/*     */     //   737: dload #20
/*     */     //   739: dconst_1
/*     */     //   740: dadd
/*     */     //   741: dstore #20
/*     */     //   743: iload #8
/*     */     //   745: ifeq -> 751
/*     */     //   748: goto -> 757
/*     */     //   751: iinc #57, 1
/*     */     //   754: goto -> 384
/*     */     //   757: iload #9
/*     */     //   759: ifne -> 2855
/*     */     //   762: aload #7
/*     */     //   764: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   767: ldc 'x_pos_doma'
/*     */     //   769: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   772: dstore #20
/*     */     //   774: aload #7
/*     */     //   776: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   779: ldc 'y_pos_doma'
/*     */     //   781: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   784: dstore #38
/*     */     //   786: aload #7
/*     */     //   788: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   791: ldc 'z_pos_doma'
/*     */     //   793: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   796: dstore #26
/*     */     //   798: dload #44
/*     */     //   800: dconst_0
/*     */     //   801: dcmpg
/*     */     //   802: ifgt -> 1012
/*     */     //   805: aload #7
/*     */     //   807: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   810: ldc 'cnt1'
/*     */     //   812: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   815: dconst_1
/*     */     //   816: dcmpg
/*     */     //   817: ifle -> 835
/*     */     //   820: aload #7
/*     */     //   822: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   825: ldc 'cnt_cover'
/*     */     //   827: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   830: dconst_1
/*     */     //   831: dcmpg
/*     */     //   832: ifgt -> 1012
/*     */     //   835: aload_0
/*     */     //   836: ldc net/mcreator/jujutsucraft/entity/DomainExpansionEntityEntity
/*     */     //   838: new net/minecraft/world/phys/AABB
/*     */     //   841: dup
/*     */     //   842: dload #20
/*     */     //   844: ldc2_w 0.1
/*     */     //   847: dsub
/*     */     //   848: dload #38
/*     */     //   850: ldc2_w 0.1
/*     */     //   853: dsub
/*     */     //   854: dload #26
/*     */     //   856: ldc2_w 0.1
/*     */     //   859: dsub
/*     */     //   860: dload #20
/*     */     //   862: ldc2_w 0.1
/*     */     //   865: dadd
/*     */     //   866: dload #38
/*     */     //   868: ldc2_w 0.1
/*     */     //   871: dadd
/*     */     //   872: dload #26
/*     */     //   874: ldc2_w 0.1
/*     */     //   877: dadd
/*     */     //   878: invokespecial <init> : (DDDDDD)V
/*     */     //   881: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   886: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   891: astore #56
/*     */     //   893: aload #56
/*     */     //   895: invokeinterface isEmpty : ()Z
/*     */     //   900: ifne -> 946
/*     */     //   903: aload #56
/*     */     //   905: iconst_0
/*     */     //   906: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   911: checkcast net/mcreator/jujutsucraft/entity/DomainExpansionEntityEntity
/*     */     //   914: astore #57
/*     */     //   916: aload #57
/*     */     //   918: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   921: ldc_w 'Break'
/*     */     //   924: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   927: ifne -> 946
/*     */     //   930: aload #57
/*     */     //   932: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   935: invokevirtual m_5776_ : ()Z
/*     */     //   938: ifne -> 946
/*     */     //   941: aload #57
/*     */     //   943: invokevirtual m_146870_ : ()V
/*     */     //   946: aload_0
/*     */     //   947: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   950: ifeq -> 1012
/*     */     //   953: aload_0
/*     */     //   954: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   957: astore #57
/*     */     //   959: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.DOMAIN_EXPANSION_ENTITY : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   962: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   965: checkcast net/minecraft/world/entity/EntityType
/*     */     //   968: aload #57
/*     */     //   970: dload #20
/*     */     //   972: dload #38
/*     */     //   974: dload #26
/*     */     //   976: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   979: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
/*     */     //   982: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
/*     */     //   985: astore #58
/*     */     //   987: aload #58
/*     */     //   989: ifnull -> 1012
/*     */     //   992: aload #58
/*     */     //   994: aload_0
/*     */     //   995: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   1000: invokeinterface m_188501_ : ()F
/*     */     //   1005: ldc_w 360.0
/*     */     //   1008: fmul
/*     */     //   1009: invokevirtual m_146922_ : (F)V
/*     */     //   1012: dload #24
/*     */     //   1014: ldc2_w 29.0
/*     */     //   1017: dcmpl
/*     */     //   1018: ifne -> 1026
/*     */     //   1021: bipush #10
/*     */     //   1023: goto -> 1063
/*     */     //   1026: aload #7
/*     */     //   1028: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1031: ifeq -> 1062
/*     */     //   1034: aload #7
/*     */     //   1036: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1039: astore #56
/*     */     //   1041: aload #56
/*     */     //   1043: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1046: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1049: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1052: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1055: ifeq -> 1062
/*     */     //   1058: iconst_3
/*     */     //   1059: goto -> 1063
/*     */     //   1062: iconst_1
/*     */     //   1063: i2d
/*     */     //   1064: dstore #46
/*     */     //   1066: aload_0
/*     */     //   1067: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*     */     //   1070: getfield DomainExpansionRadius : D
/*     */     //   1073: dstore #18
/*     */     //   1075: dload #18
/*     */     //   1077: ldc2_w 2.0
/*     */     //   1080: dmul
/*     */     //   1081: dconst_1
/*     */     //   1082: dadd
/*     */     //   1083: invokestatic round : (D)J
/*     */     //   1086: l2d
/*     */     //   1087: dstore #32
/*     */     //   1089: aload #7
/*     */     //   1091: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1094: ldc 'Cover'
/*     */     //   1096: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   1099: ifeq -> 1107
/*     */     //   1102: ldc 'cnt_cover'
/*     */     //   1104: goto -> 1109
/*     */     //   1107: ldc 'cnt1'
/*     */     //   1109: astore #52
/*     */     //   1111: aload #7
/*     */     //   1113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1116: aload #52
/*     */     //   1118: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1121: dload #46
/*     */     //   1123: dmul
/*     */     //   1124: dstore #16
/*     */     //   1126: dload #16
/*     */     //   1128: dload #46
/*     */     //   1130: dsub
/*     */     //   1131: dconst_1
/*     */     //   1132: dadd
/*     */     //   1133: dload #32
/*     */     //   1135: dcmpg
/*     */     //   1136: ifgt -> 2807
/*     */     //   1139: aload #7
/*     */     //   1141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1144: ldc 'y_pos_doma'
/*     */     //   1146: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1149: dconst_1
/*     */     //   1150: dsub
/*     */     //   1151: dstore #34
/*     */     //   1153: dload_1
/*     */     //   1154: invokestatic round : (D)J
/*     */     //   1157: l2d
/*     */     //   1158: dload #18
/*     */     //   1160: dsub
/*     */     //   1161: dstore #20
/*     */     //   1163: iconst_0
/*     */     //   1164: istore #56
/*     */     //   1166: iload #56
/*     */     //   1168: dload #32
/*     */     //   1170: d2i
/*     */     //   1171: if_icmpge -> 2804
/*     */     //   1174: dload_1
/*     */     //   1175: invokestatic round : (D)J
/*     */     //   1178: l2d
/*     */     //   1179: dload #20
/*     */     //   1181: dsub
/*     */     //   1182: dstore #12
/*     */     //   1184: dload #12
/*     */     //   1186: dload #12
/*     */     //   1188: dmul
/*     */     //   1189: dstore #12
/*     */     //   1191: dload #20
/*     */     //   1193: aload #7
/*     */     //   1195: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1198: ldc_w 'x_pos_doma2'
/*     */     //   1201: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1204: invokestatic round : (D)J
/*     */     //   1207: l2d
/*     */     //   1208: dsub
/*     */     //   1209: dstore #14
/*     */     //   1211: dload #14
/*     */     //   1213: dload #14
/*     */     //   1215: dmul
/*     */     //   1216: dstore #14
/*     */     //   1218: dload #14
/*     */     //   1220: dload #16
/*     */     //   1222: dload #16
/*     */     //   1224: dmul
/*     */     //   1225: dcmpg
/*     */     //   1226: ifgt -> 2792
/*     */     //   1229: dload_3
/*     */     //   1230: invokestatic round : (D)J
/*     */     //   1233: l2d
/*     */     //   1234: dload #18
/*     */     //   1236: dsub
/*     */     //   1237: dstore #38
/*     */     //   1239: iconst_0
/*     */     //   1240: istore #57
/*     */     //   1242: iload #57
/*     */     //   1244: dload #32
/*     */     //   1246: d2i
/*     */     //   1247: if_icmpge -> 2792
/*     */     //   1250: dload_3
/*     */     //   1251: invokestatic round : (D)J
/*     */     //   1254: l2d
/*     */     //   1255: dload #38
/*     */     //   1257: dsub
/*     */     //   1258: dstore #40
/*     */     //   1260: dload #40
/*     */     //   1262: dload #40
/*     */     //   1264: dmul
/*     */     //   1265: dstore #40
/*     */     //   1267: dload #38
/*     */     //   1269: aload #7
/*     */     //   1271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1274: ldc_w 'y_pos_doma2'
/*     */     //   1277: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1280: invokestatic round : (D)J
/*     */     //   1283: l2d
/*     */     //   1284: dsub
/*     */     //   1285: dstore #36
/*     */     //   1287: dload #36
/*     */     //   1289: dload #36
/*     */     //   1291: dmul
/*     */     //   1292: dstore #36
/*     */     //   1294: dload #36
/*     */     //   1296: dload #16
/*     */     //   1298: dload #16
/*     */     //   1300: dmul
/*     */     //   1301: dcmpg
/*     */     //   1302: ifgt -> 2780
/*     */     //   1305: dload #38
/*     */     //   1307: ldc2_w -64.0
/*     */     //   1310: dcmpl
/*     */     //   1311: iflt -> 2780
/*     */     //   1314: dload #38
/*     */     //   1316: ldc2_w 319.0
/*     */     //   1319: dcmpg
/*     */     //   1320: ifgt -> 2780
/*     */     //   1323: dload #5
/*     */     //   1325: invokestatic round : (D)J
/*     */     //   1328: l2d
/*     */     //   1329: dload #18
/*     */     //   1331: dsub
/*     */     //   1332: dstore #26
/*     */     //   1334: iconst_0
/*     */     //   1335: istore #58
/*     */     //   1337: iload #58
/*     */     //   1339: dload #32
/*     */     //   1341: d2i
/*     */     //   1342: if_icmpge -> 2780
/*     */     //   1345: dload #5
/*     */     //   1347: invokestatic round : (D)J
/*     */     //   1350: l2d
/*     */     //   1351: dload #26
/*     */     //   1353: dsub
/*     */     //   1354: dstore #22
/*     */     //   1356: dload #22
/*     */     //   1358: dload #22
/*     */     //   1360: dmul
/*     */     //   1361: dstore #22
/*     */     //   1363: dload #26
/*     */     //   1365: aload #7
/*     */     //   1367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1370: ldc_w 'z_pos_doma2'
/*     */     //   1373: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1376: invokestatic round : (D)J
/*     */     //   1379: l2d
/*     */     //   1380: dsub
/*     */     //   1381: dstore #42
/*     */     //   1383: dload #42
/*     */     //   1385: dload #42
/*     */     //   1387: dmul
/*     */     //   1388: dstore #42
/*     */     //   1390: dload #42
/*     */     //   1392: dload #16
/*     */     //   1394: dload #16
/*     */     //   1396: dmul
/*     */     //   1397: dcmpg
/*     */     //   1398: ifgt -> 2768
/*     */     //   1401: dload #14
/*     */     //   1403: dload #36
/*     */     //   1405: dadd
/*     */     //   1406: dload #42
/*     */     //   1408: dadd
/*     */     //   1409: dstore #28
/*     */     //   1411: dload #28
/*     */     //   1413: dload #16
/*     */     //   1415: dload #16
/*     */     //   1417: dmul
/*     */     //   1418: dcmpg
/*     */     //   1419: ifgt -> 2768
/*     */     //   1422: dload #28
/*     */     //   1424: dload #16
/*     */     //   1426: dload #46
/*     */     //   1428: dsub
/*     */     //   1429: dload #16
/*     */     //   1431: dload #46
/*     */     //   1433: dsub
/*     */     //   1434: dmul
/*     */     //   1435: dcmpl
/*     */     //   1436: iflt -> 2768
/*     */     //   1439: dload #12
/*     */     //   1441: dload #22
/*     */     //   1443: dadd
/*     */     //   1444: dload #40
/*     */     //   1446: dadd
/*     */     //   1447: dstore #30
/*     */     //   1449: dload #30
/*     */     //   1451: dload #18
/*     */     //   1453: ldc2_w 0.5
/*     */     //   1456: dadd
/*     */     //   1457: dload #18
/*     */     //   1459: ldc2_w 0.5
/*     */     //   1462: dadd
/*     */     //   1463: dmul
/*     */     //   1464: dcmpg
/*     */     //   1465: ifge -> 2768
/*     */     //   1468: dload #20
/*     */     //   1470: dload #38
/*     */     //   1472: dload #26
/*     */     //   1474: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   1477: astore #54
/*     */     //   1479: aload_0
/*     */     //   1480: aload #54
/*     */     //   1482: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
/*     */     //   1487: astore #53
/*     */     //   1489: aload #53
/*     */     //   1491: new net/minecraft/resources/ResourceLocation
/*     */     //   1494: dup
/*     */     //   1495: ldc 'jujutsucraft:barrier'
/*     */     //   1497: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1500: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   1503: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   1506: ifeq -> 1544
/*     */     //   1509: aload_0
/*     */     //   1510: aload #54
/*     */     //   1512: invokeinterface m_7702_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;
/*     */     //   1517: astore #55
/*     */     //   1519: aload #55
/*     */     //   1521: ifnull -> 1537
/*     */     //   1524: aload #55
/*     */     //   1526: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1529: ldc 'old_block'
/*     */     //   1531: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1534: goto -> 1539
/*     */     //   1537: ldc ''
/*     */     //   1539: astore #50
/*     */     //   1541: goto -> 1570
/*     */     //   1544: aload #53
/*     */     //   1546: invokestatic valueOf : (Ljava/lang/Object;)Ljava/lang/String;
/*     */     //   1549: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1554: ldc '}'
/*     */     //   1556: ldc ''
/*     */     //   1558: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*     */     //   1561: ldc 'Block{'
/*     */     //   1563: ldc ''
/*     */     //   1565: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*     */     //   1568: astore #50
/*     */     //   1570: iload #10
/*     */     //   1572: ifeq -> 1632
/*     */     //   1575: aload #7
/*     */     //   1577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1580: ldc 'Cover'
/*     */     //   1582: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   1585: ifeq -> 2768
/*     */     //   1588: aload #53
/*     */     //   1590: new net/minecraft/resources/ResourceLocation
/*     */     //   1593: dup
/*     */     //   1594: ldc 'jujutsucraft:barrier'
/*     */     //   1596: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1599: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   1602: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   1605: ifeq -> 2768
/*     */     //   1608: aload_0
/*     */     //   1609: aload #54
/*     */     //   1611: dload #38
/*     */     //   1613: dload #34
/*     */     //   1615: dcmpg
/*     */     //   1616: ifgt -> 1624
/*     */     //   1619: aload #50
/*     */     //   1621: goto -> 1626
/*     */     //   1624: aload #48
/*     */     //   1626: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   1629: goto -> 2768
/*     */     //   1632: iconst_0
/*     */     //   1633: istore #8
/*     */     //   1635: aload #53
/*     */     //   1637: new net/minecraft/resources/ResourceLocation
/*     */     //   1640: dup
/*     */     //   1641: ldc 'jujutsucraft:barrier'
/*     */     //   1643: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1646: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   1649: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   1652: ifeq -> 1661
/*     */     //   1655: iconst_1
/*     */     //   1656: istore #8
/*     */     //   1658: goto -> 1861
/*     */     //   1661: dload #38
/*     */     //   1663: dload #34
/*     */     //   1665: dload #24
/*     */     //   1667: ldc2_w 8.0
/*     */     //   1670: dcmpl
/*     */     //   1671: ifeq -> 1683
/*     */     //   1674: dload #24
/*     */     //   1676: ldc2_w 21.0
/*     */     //   1679: dcmpl
/*     */     //   1680: ifne -> 1687
/*     */     //   1683: iconst_2
/*     */     //   1684: goto -> 1688
/*     */     //   1687: iconst_1
/*     */     //   1688: i2d
/*     */     //   1689: dsub
/*     */     //   1690: dcmpl
/*     */     //   1691: ifgt -> 1724
/*     */     //   1694: dload #30
/*     */     //   1696: dload #18
/*     */     //   1698: dconst_0
/*     */     //   1699: dadd
/*     */     //   1700: dload #18
/*     */     //   1702: dconst_0
/*     */     //   1703: dadd
/*     */     //   1704: dmul
/*     */     //   1705: dcmpg
/*     */     //   1706: ifge -> 1730
/*     */     //   1709: dload #30
/*     */     //   1711: dload #18
/*     */     //   1713: dconst_1
/*     */     //   1714: dsub
/*     */     //   1715: dload #18
/*     */     //   1717: dconst_1
/*     */     //   1718: dsub
/*     */     //   1719: dmul
/*     */     //   1720: dcmpl
/*     */     //   1721: iflt -> 1730
/*     */     //   1724: iconst_1
/*     */     //   1725: istore #8
/*     */     //   1727: goto -> 1861
/*     */     //   1730: aload #53
/*     */     //   1732: invokevirtual m_60815_ : ()Z
/*     */     //   1735: ifne -> 1744
/*     */     //   1738: iconst_1
/*     */     //   1739: istore #8
/*     */     //   1741: goto -> 1861
/*     */     //   1744: aload_0
/*     */     //   1745: aload #54
/*     */     //   1747: invokevirtual m_122029_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1750: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
/*     */     //   1755: invokevirtual m_60815_ : ()Z
/*     */     //   1758: ifeq -> 1778
/*     */     //   1761: aload_0
/*     */     //   1762: aload #54
/*     */     //   1764: invokevirtual m_122024_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1767: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
/*     */     //   1772: invokevirtual m_60815_ : ()Z
/*     */     //   1775: ifne -> 1784
/*     */     //   1778: iconst_1
/*     */     //   1779: istore #8
/*     */     //   1781: goto -> 1861
/*     */     //   1784: aload_0
/*     */     //   1785: aload #54
/*     */     //   1787: invokevirtual m_7494_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1790: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
/*     */     //   1795: invokevirtual m_60815_ : ()Z
/*     */     //   1798: ifeq -> 1818
/*     */     //   1801: aload_0
/*     */     //   1802: aload #54
/*     */     //   1804: invokevirtual m_7495_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1807: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
/*     */     //   1812: invokevirtual m_60815_ : ()Z
/*     */     //   1815: ifne -> 1824
/*     */     //   1818: iconst_1
/*     */     //   1819: istore #8
/*     */     //   1821: goto -> 1861
/*     */     //   1824: aload_0
/*     */     //   1825: aload #54
/*     */     //   1827: invokevirtual m_122019_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1830: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
/*     */     //   1835: invokevirtual m_60815_ : ()Z
/*     */     //   1838: ifeq -> 1858
/*     */     //   1841: aload_0
/*     */     //   1842: aload #54
/*     */     //   1844: invokevirtual m_122012_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1847: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
/*     */     //   1852: invokevirtual m_60815_ : ()Z
/*     */     //   1855: ifne -> 1861
/*     */     //   1858: iconst_1
/*     */     //   1859: istore #8
/*     */     //   1861: iload #8
/*     */     //   1863: ifeq -> 2479
/*     */     //   1866: dload #30
/*     */     //   1868: dload #18
/*     */     //   1870: dload #18
/*     */     //   1872: dmul
/*     */     //   1873: dcmpg
/*     */     //   1874: ifge -> 2476
/*     */     //   1877: dload #30
/*     */     //   1879: dload #18
/*     */     //   1881: dconst_1
/*     */     //   1882: dsub
/*     */     //   1883: dload #18
/*     */     //   1885: dconst_1
/*     */     //   1886: dsub
/*     */     //   1887: dmul
/*     */     //   1888: dcmpl
/*     */     //   1889: iflt -> 1903
/*     */     //   1892: aload_0
/*     */     //   1893: aload #54
/*     */     //   1895: aload #49
/*     */     //   1897: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   1900: goto -> 2479
/*     */     //   1903: dload #30
/*     */     //   1905: dload #18
/*     */     //   1907: ldc2_w 2.0
/*     */     //   1910: dsub
/*     */     //   1911: dload #18
/*     */     //   1913: ldc2_w 2.0
/*     */     //   1916: dsub
/*     */     //   1917: dmul
/*     */     //   1918: dcmpl
/*     */     //   1919: iflt -> 2100
/*     */     //   1922: dload #24
/*     */     //   1924: dconst_1
/*     */     //   1925: dcmpl
/*     */     //   1926: ifne -> 1982
/*     */     //   1929: dload #38
/*     */     //   1931: dload #34
/*     */     //   1933: dcmpl
/*     */     //   1934: ifeq -> 1959
/*     */     //   1937: dload #20
/*     */     //   1939: dload_1
/*     */     //   1940: invokestatic round : (D)J
/*     */     //   1943: l2d
/*     */     //   1944: dsub
/*     */     //   1945: invokestatic abs : (D)D
/*     */     //   1948: ldc2_w 5.0
/*     */     //   1951: drem
/*     */     //   1952: ldc2_w 2.0
/*     */     //   1955: dcmpl
/*     */     //   1956: ifne -> 1970
/*     */     //   1959: aload_0
/*     */     //   1960: aload #54
/*     */     //   1962: aload #48
/*     */     //   1964: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   1967: goto -> 2479
/*     */     //   1970: aload_0
/*     */     //   1971: aload #54
/*     */     //   1973: ldc_w 'jujutsucraft:in_barrier'
/*     */     //   1976: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   1979: goto -> 2479
/*     */     //   1982: dload #24
/*     */     //   1984: ldc2_w 15.0
/*     */     //   1987: dcmpl
/*     */     //   1988: ifne -> 2089
/*     */     //   1991: dload #38
/*     */     //   1993: dload #34
/*     */     //   1995: dcmpl
/*     */     //   1996: ifeq -> 2066
/*     */     //   1999: dload #20
/*     */     //   2001: dload_1
/*     */     //   2002: invokestatic round : (D)J
/*     */     //   2005: l2d
/*     */     //   2006: dsub
/*     */     //   2007: invokestatic abs : (D)D
/*     */     //   2010: ldc2_w 5.0
/*     */     //   2013: drem
/*     */     //   2014: ldc2_w 2.0
/*     */     //   2017: dcmpl
/*     */     //   2018: ifeq -> 2066
/*     */     //   2021: dload #38
/*     */     //   2023: dload_3
/*     */     //   2024: invokestatic round : (D)J
/*     */     //   2027: l2d
/*     */     //   2028: dsub
/*     */     //   2029: invokestatic abs : (D)D
/*     */     //   2032: ldc2_w 5.0
/*     */     //   2035: drem
/*     */     //   2036: ldc2_w 2.0
/*     */     //   2039: dcmpl
/*     */     //   2040: ifeq -> 2066
/*     */     //   2043: dload #26
/*     */     //   2045: dload #5
/*     */     //   2047: invokestatic round : (D)J
/*     */     //   2050: l2d
/*     */     //   2051: dsub
/*     */     //   2052: invokestatic abs : (D)D
/*     */     //   2055: ldc2_w 5.0
/*     */     //   2058: drem
/*     */     //   2059: ldc2_w 4.0
/*     */     //   2062: dcmpl
/*     */     //   2063: ifne -> 2077
/*     */     //   2066: aload_0
/*     */     //   2067: aload #54
/*     */     //   2069: aload #48
/*     */     //   2071: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   2074: goto -> 2479
/*     */     //   2077: aload_0
/*     */     //   2078: aload #54
/*     */     //   2080: ldc_w 'jujutsucraft:in_barrier'
/*     */     //   2083: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   2086: goto -> 2479
/*     */     //   2089: aload_0
/*     */     //   2090: aload #54
/*     */     //   2092: aload #48
/*     */     //   2094: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   2097: goto -> 2479
/*     */     //   2100: dload #38
/*     */     //   2102: dload #34
/*     */     //   2104: dcmpg
/*     */     //   2105: ifgt -> 2403
/*     */     //   2108: dload #38
/*     */     //   2110: dload #34
/*     */     //   2112: ldc2_w 4.0
/*     */     //   2115: dsub
/*     */     //   2116: dcmpl
/*     */     //   2117: iflt -> 2397
/*     */     //   2120: dload #24
/*     */     //   2122: ldc2_w 8.0
/*     */     //   2125: dcmpl
/*     */     //   2126: ifne -> 2215
/*     */     //   2129: dload #28
/*     */     //   2131: dload #18
/*     */     //   2133: ldc2_w 0.675
/*     */     //   2136: dmul
/*     */     //   2137: dload #18
/*     */     //   2139: ldc2_w 0.675
/*     */     //   2142: dmul
/*     */     //   2143: dmul
/*     */     //   2144: dcmpg
/*     */     //   2145: ifge -> 2160
/*     */     //   2148: aload_0
/*     */     //   2149: aload #54
/*     */     //   2151: ldc_w 'jujutsucraft:domain_grass'
/*     */     //   2154: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   2157: goto -> 2479
/*     */     //   2160: dload #28
/*     */     //   2162: dload #18
/*     */     //   2164: ldc2_w 0.9
/*     */     //   2167: dmul
/*     */     //   2168: dload #18
/*     */     //   2170: ldc2_w 0.9
/*     */     //   2173: dmul
/*     */     //   2174: dmul
/*     */     //   2175: dcmpg
/*     */     //   2176: iflt -> 2191
/*     */     //   2179: dload #38
/*     */     //   2181: dload #34
/*     */     //   2183: ldc2_w 0.5
/*     */     //   2186: dsub
/*     */     //   2187: dcmpg
/*     */     //   2188: ifge -> 2203
/*     */     //   2191: aload_0
/*     */     //   2192: aload #54
/*     */     //   2194: ldc_w 'jujutsucraft:domain_sand'
/*     */     //   2197: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   2200: goto -> 2479
/*     */     //   2203: aload_0
/*     */     //   2204: aload #54
/*     */     //   2206: ldc_w 'jujutsucraft:domain_water'
/*     */     //   2209: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   2212: goto -> 2479
/*     */     //   2215: dload #24
/*     */     //   2217: ldc2_w 21.0
/*     */     //   2220: dcmpl
/*     */     //   2221: ifne -> 2341
/*     */     //   2224: dload #38
/*     */     //   2226: dload #34
/*     */     //   2228: ldc2_w 0.5
/*     */     //   2231: dsub
/*     */     //   2232: dcmpg
/*     */     //   2233: ifge -> 2285
/*     */     //   2236: dload #20
/*     */     //   2238: dload_1
/*     */     //   2239: dload #18
/*     */     //   2241: ldc2_w 0.5
/*     */     //   2244: dmul
/*     */     //   2245: dadd
/*     */     //   2246: dcmpl
/*     */     //   2247: ifle -> 2274
/*     */     //   2250: dload #38
/*     */     //   2252: dload #34
/*     */     //   2254: ldc2_w 1.5
/*     */     //   2257: dsub
/*     */     //   2258: dcmpl
/*     */     //   2259: iflt -> 2274
/*     */     //   2262: aload_0
/*     */     //   2263: aload #54
/*     */     //   2265: ldc_w 'jujutsucraft:domain_water'
/*     */     //   2268: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   2271: goto -> 2479
/*     */     //   2274: aload_0
/*     */     //   2275: aload #54
/*     */     //   2277: aload #51
/*     */     //   2279: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   2282: goto -> 2479
/*     */     //   2285: dload #20
/*     */     //   2287: dload_1
/*     */     //   2288: dload #18
/*     */     //   2290: ldc2_w 0.5
/*     */     //   2293: dmul
/*     */     //   2294: dadd
/*     */     //   2295: dconst_0
/*     */     //   2296: dsub
/*     */     //   2297: dcmpg
/*     */     //   2298: ifge -> 2329
/*     */     //   2301: dload #20
/*     */     //   2303: dload_1
/*     */     //   2304: dload #18
/*     */     //   2306: ldc2_w 0.5
/*     */     //   2309: dmul
/*     */     //   2310: dadd
/*     */     //   2311: dconst_1
/*     */     //   2312: dsub
/*     */     //   2313: dcmpl
/*     */     //   2314: iflt -> 2329
/*     */     //   2317: aload_0
/*     */     //   2318: aload #54
/*     */     //   2320: ldc_w 'jujutsucraft:domain_fence'
/*     */     //   2323: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   2326: goto -> 2479
/*     */     //   2329: aload_0
/*     */     //   2330: aload #54
/*     */     //   2332: ldc_w 'jujutsucraft:in_barrier'
/*     */     //   2335: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   2338: goto -> 2479
/*     */     //   2341: dload #24
/*     */     //   2343: ldc2_w 27.0
/*     */     //   2346: dcmpl
/*     */     //   2347: ifne -> 2386
/*     */     //   2350: aload_0
/*     */     //   2351: aload #54
/*     */     //   2353: dload #30
/*     */     //   2355: dload #18
/*     */     //   2357: ldc2_w 0.5
/*     */     //   2360: dmul
/*     */     //   2361: dload #18
/*     */     //   2363: dmul
/*     */     //   2364: ldc2_w 0.5
/*     */     //   2367: dmul
/*     */     //   2368: dcmpg
/*     */     //   2369: ifge -> 2377
/*     */     //   2372: aload #51
/*     */     //   2374: goto -> 2380
/*     */     //   2377: ldc_w 'jujutsucraft:domain_stone_bricks'
/*     */     //   2380: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   2383: goto -> 2479
/*     */     //   2386: aload_0
/*     */     //   2387: aload #54
/*     */     //   2389: aload #51
/*     */     //   2391: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   2394: goto -> 2479
/*     */     //   2397: iconst_0
/*     */     //   2398: istore #8
/*     */     //   2400: goto -> 2479
/*     */     //   2403: aload_0
/*     */     //   2404: aload #54
/*     */     //   2406: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
/*     */     //   2411: ifne -> 2470
/*     */     //   2414: dload #44
/*     */     //   2416: dconst_0
/*     */     //   2417: dcmpg
/*     */     //   2418: ifge -> 2458
/*     */     //   2421: aload #7
/*     */     //   2423: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2426: ldc 'Cover'
/*     */     //   2428: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   2431: ifne -> 2458
/*     */     //   2434: aload #7
/*     */     //   2436: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2439: ldc 'Failed'
/*     */     //   2441: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   2444: ifne -> 2458
/*     */     //   2447: aload_0
/*     */     //   2448: aload #54
/*     */     //   2450: aload #51
/*     */     //   2452: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   2455: goto -> 2479
/*     */     //   2458: aload_0
/*     */     //   2459: aload #54
/*     */     //   2461: ldc_w 'jujutsucraft:in_barrier'
/*     */     //   2464: invokestatic placeBlockSafe : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Ljava/lang/String;)V
/*     */     //   2467: goto -> 2479
/*     */     //   2470: iconst_0
/*     */     //   2471: istore #8
/*     */     //   2473: goto -> 2479
/*     */     //   2476: iconst_0
/*     */     //   2477: istore #8
/*     */     //   2479: dload #38
/*     */     //   2481: dload #34
/*     */     //   2483: dcmpg
/*     */     //   2484: ifle -> 2517
/*     */     //   2487: dload #30
/*     */     //   2489: dload #18
/*     */     //   2491: dload #18
/*     */     //   2493: dmul
/*     */     //   2494: dcmpg
/*     */     //   2495: ifge -> 2701
/*     */     //   2498: dload #30
/*     */     //   2500: dload #18
/*     */     //   2502: ldc2_w 2.0
/*     */     //   2505: dsub
/*     */     //   2506: dload #18
/*     */     //   2508: ldc2_w 2.0
/*     */     //   2511: dsub
/*     */     //   2512: dmul
/*     */     //   2513: dcmpl
/*     */     //   2514: iflt -> 2701
/*     */     //   2517: aload_0
/*     */     //   2518: invokeinterface m_5776_ : ()Z
/*     */     //   2523: ifne -> 2701
/*     */     //   2526: aload_0
/*     */     //   2527: ldc net/minecraft/world/entity/Entity
/*     */     //   2529: new net/minecraft/world/phys/AABB
/*     */     //   2532: dup
/*     */     //   2533: dload #20
/*     */     //   2535: dload #38
/*     */     //   2537: dload #26
/*     */     //   2539: dload #20
/*     */     //   2541: dconst_1
/*     */     //   2542: dadd
/*     */     //   2543: dload #38
/*     */     //   2545: dconst_1
/*     */     //   2546: dadd
/*     */     //   2547: dload #26
/*     */     //   2549: dconst_1
/*     */     //   2550: dadd
/*     */     //   2551: invokespecial <init> : (DDDDDD)V
/*     */     //   2554: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   2559: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   2564: astore #59
/*     */     //   2566: aload #59
/*     */     //   2568: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   2573: astore #60
/*     */     //   2575: aload #60
/*     */     //   2577: invokeinterface hasNext : ()Z
/*     */     //   2582: ifeq -> 2701
/*     */     //   2585: aload #60
/*     */     //   2587: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   2592: checkcast net/minecraft/world/entity/Entity
/*     */     //   2595: astore #61
/*     */     //   2597: aload #61
/*     */     //   2599: invokevirtual m_20147_ : ()Z
/*     */     //   2602: ifne -> 2698
/*     */     //   2605: aload #61
/*     */     //   2607: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*     */     //   2610: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   2613: new net/minecraft/resources/ResourceLocation
/*     */     //   2616: dup
/*     */     //   2617: ldc_w 'forge:not_living'
/*     */     //   2620: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2623: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   2626: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   2629: ifne -> 2698
/*     */     //   2632: aload #61
/*     */     //   2634: aload #61
/*     */     //   2636: invokevirtual m_20185_ : ()D
/*     */     //   2639: dload #34
/*     */     //   2641: dconst_1
/*     */     //   2642: dadd
/*     */     //   2643: aload #61
/*     */     //   2645: invokevirtual m_20189_ : ()D
/*     */     //   2648: invokevirtual m_6021_ : (DDD)V
/*     */     //   2651: aload #61
/*     */     //   2653: instanceof net/minecraft/server/level/ServerPlayer
/*     */     //   2656: ifeq -> 2698
/*     */     //   2659: aload #61
/*     */     //   2661: checkcast net/minecraft/server/level/ServerPlayer
/*     */     //   2664: astore #62
/*     */     //   2666: aload #62
/*     */     //   2668: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
/*     */     //   2671: aload #61
/*     */     //   2673: invokevirtual m_20185_ : ()D
/*     */     //   2676: dload #34
/*     */     //   2678: dconst_1
/*     */     //   2679: dadd
/*     */     //   2680: aload #61
/*     */     //   2682: invokevirtual m_20189_ : ()D
/*     */     //   2685: aload #61
/*     */     //   2687: invokevirtual m_146908_ : ()F
/*     */     //   2690: aload #61
/*     */     //   2692: invokevirtual m_146909_ : ()F
/*     */     //   2695: invokevirtual m_9774_ : (DDDFF)V
/*     */     //   2698: goto -> 2575
/*     */     //   2701: iload #8
/*     */     //   2703: ifeq -> 2768
/*     */     //   2706: aload_0
/*     */     //   2707: aload #54
/*     */     //   2709: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
/*     */     //   2714: new net/minecraft/resources/ResourceLocation
/*     */     //   2717: dup
/*     */     //   2718: ldc 'jujutsucraft:barrier'
/*     */     //   2720: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2723: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   2726: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   2729: ifeq -> 2768
/*     */     //   2732: aload_0
/*     */     //   2733: invokeinterface m_5776_ : ()Z
/*     */     //   2738: ifne -> 2768
/*     */     //   2741: aload_0
/*     */     //   2742: aload #54
/*     */     //   2744: invokeinterface m_7702_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;
/*     */     //   2749: astore #59
/*     */     //   2751: aload #59
/*     */     //   2753: ifnull -> 2768
/*     */     //   2756: aload #59
/*     */     //   2758: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2761: ldc 'old_block'
/*     */     //   2763: aload #50
/*     */     //   2765: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2768: dload #26
/*     */     //   2770: dconst_1
/*     */     //   2771: dadd
/*     */     //   2772: dstore #26
/*     */     //   2774: iinc #58, 1
/*     */     //   2777: goto -> 1337
/*     */     //   2780: dload #38
/*     */     //   2782: dconst_1
/*     */     //   2783: dadd
/*     */     //   2784: dstore #38
/*     */     //   2786: iinc #57, 1
/*     */     //   2789: goto -> 1242
/*     */     //   2792: dload #20
/*     */     //   2794: dconst_1
/*     */     //   2795: dadd
/*     */     //   2796: dstore #20
/*     */     //   2798: iinc #56, 1
/*     */     //   2801: goto -> 1166
/*     */     //   2804: goto -> 2855
/*     */     //   2807: aload #7
/*     */     //   2809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2812: aload #52
/*     */     //   2814: aload #7
/*     */     //   2816: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2819: aload #52
/*     */     //   2821: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2824: ldc2_w 34.0
/*     */     //   2827: dcmpg
/*     */     //   2828: ifge -> 2837
/*     */     //   2831: ldc2_w 34.0
/*     */     //   2834: goto -> 2852
/*     */     //   2837: aload #7
/*     */     //   2839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2842: aload #52
/*     */     //   2844: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2847: dload #32
/*     */     //   2849: invokestatic max : (DD)D
/*     */     //   2852: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2855: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #48	-> 0
/*     */     //   #49	-> 5
/*     */     //   #51	-> 6
/*     */     //   #52	-> 9
/*     */     //   #53	-> 12
/*     */     //   #54	-> 15
/*     */     //   #55	-> 18
/*     */     //   #56	-> 36
/*     */     //   #57	-> 54
/*     */     //   #58	-> 72
/*     */     //   #60	-> 92
/*     */     //   #62	-> 100
/*     */     //   #63	-> 140
/*     */     //   #64	-> 172
/*     */     //   #65	-> 229
/*     */     //   #67	-> 241
/*     */     //   #68	-> 246
/*     */     //   #69	-> 258
/*     */     //   #70	-> 270
/*     */     //   #71	-> 282
/*     */     //   #72	-> 296
/*     */     //   #77	-> 329
/*     */     //   #78	-> 366
/*     */     //   #79	-> 371
/*     */     //   #80	-> 381
/*     */     //   #81	-> 399
/*     */     //   #82	-> 409
/*     */     //   #83	-> 416
/*     */     //   #84	-> 426
/*     */     //   #85	-> 444
/*     */     //   #86	-> 454
/*     */     //   #87	-> 461
/*     */     //   #88	-> 472
/*     */     //   #89	-> 490
/*     */     //   #90	-> 501
/*     */     //   #91	-> 508
/*     */     //   #92	-> 518
/*     */     //   #93	-> 529
/*     */     //   #95	-> 539
/*     */     //   #96	-> 561
/*     */     //   #97	-> 575
/*     */     //   #100	-> 587
/*     */     //   #102	-> 613
/*     */     //   #103	-> 623
/*     */     //   #104	-> 626
/*     */     //   #105	-> 635
/*     */     //   #106	-> 645
/*     */     //   #108	-> 667
/*     */     //   #110	-> 675
/*     */     //   #111	-> 685
/*     */     //   #112	-> 702
/*     */     //   #117	-> 705
/*     */     //   #88	-> 711
/*     */     //   #119	-> 717
/*     */     //   #120	-> 723
/*     */     //   #84	-> 731
/*     */     //   #122	-> 737
/*     */     //   #123	-> 743
/*     */     //   #80	-> 751
/*     */     //   #127	-> 757
/*     */     //   #128	-> 762
/*     */     //   #129	-> 774
/*     */     //   #130	-> 786
/*     */     //   #132	-> 798
/*     */     //   #133	-> 805
/*     */     //   #134	-> 835
/*     */     //   #135	-> 893
/*     */     //   #136	-> 903
/*     */     //   #137	-> 916
/*     */     //   #138	-> 941
/*     */     //   #141	-> 946
/*     */     //   #142	-> 959
/*     */     //   #143	-> 987
/*     */     //   #148	-> 1012
/*     */     //   #149	-> 1066
/*     */     //   #150	-> 1075
/*     */     //   #151	-> 1089
/*     */     //   #152	-> 1111
/*     */     //   #154	-> 1126
/*     */     //   #155	-> 1139
/*     */     //   #156	-> 1153
/*     */     //   #158	-> 1163
/*     */     //   #159	-> 1174
/*     */     //   #160	-> 1184
/*     */     //   #161	-> 1191
/*     */     //   #162	-> 1211
/*     */     //   #164	-> 1218
/*     */     //   #165	-> 1229
/*     */     //   #166	-> 1239
/*     */     //   #167	-> 1250
/*     */     //   #168	-> 1260
/*     */     //   #169	-> 1267
/*     */     //   #170	-> 1287
/*     */     //   #172	-> 1294
/*     */     //   #173	-> 1323
/*     */     //   #174	-> 1334
/*     */     //   #175	-> 1345
/*     */     //   #176	-> 1356
/*     */     //   #177	-> 1363
/*     */     //   #178	-> 1383
/*     */     //   #180	-> 1390
/*     */     //   #181	-> 1401
/*     */     //   #182	-> 1411
/*     */     //   #183	-> 1439
/*     */     //   #185	-> 1449
/*     */     //   #186	-> 1468
/*     */     //   #187	-> 1479
/*     */     //   #189	-> 1489
/*     */     //   #190	-> 1509
/*     */     //   #191	-> 1519
/*     */     //   #194	-> 1544
/*     */     //   #197	-> 1570
/*     */     //   #198	-> 1575
/*     */     //   #199	-> 1588
/*     */     //   #200	-> 1608
/*     */     //   #204	-> 1632
/*     */     //   #205	-> 1635
/*     */     //   #206	-> 1655
/*     */     //   #207	-> 1661
/*     */     //   #208	-> 1724
/*     */     //   #210	-> 1730
/*     */     //   #211	-> 1744
/*     */     //   #212	-> 1784
/*     */     //   #213	-> 1824
/*     */     //   #216	-> 1861
/*     */     //   #217	-> 1866
/*     */     //   #218	-> 1877
/*     */     //   #219	-> 1892
/*     */     //   #220	-> 1903
/*     */     //   #221	-> 1922
/*     */     //   #222	-> 1929
/*     */     //   #223	-> 1970
/*     */     //   #224	-> 1982
/*     */     //   #225	-> 1991
/*     */     //   #226	-> 2077
/*     */     //   #228	-> 2089
/*     */     //   #230	-> 2100
/*     */     //   #231	-> 2108
/*     */     //   #232	-> 2120
/*     */     //   #233	-> 2129
/*     */     //   #234	-> 2160
/*     */     //   #235	-> 2203
/*     */     //   #236	-> 2215
/*     */     //   #237	-> 2224
/*     */     //   #238	-> 2236
/*     */     //   #239	-> 2274
/*     */     //   #241	-> 2285
/*     */     //   #242	-> 2329
/*     */     //   #244	-> 2341
/*     */     //   #245	-> 2350
/*     */     //   #247	-> 2386
/*     */     //   #250	-> 2397
/*     */     //   #252	-> 2403
/*     */     //   #253	-> 2414
/*     */     //   #254	-> 2447
/*     */     //   #256	-> 2458
/*     */     //   #259	-> 2470
/*     */     //   #262	-> 2476
/*     */     //   #266	-> 2479
/*     */     //   #267	-> 2517
/*     */     //   #268	-> 2526
/*     */     //   #269	-> 2566
/*     */     //   #270	-> 2597
/*     */     //   #271	-> 2632
/*     */     //   #272	-> 2651
/*     */     //   #273	-> 2666
/*     */     //   #275	-> 2698
/*     */     //   #279	-> 2701
/*     */     //   #280	-> 2706
/*     */     //   #281	-> 2732
/*     */     //   #282	-> 2741
/*     */     //   #283	-> 2751
/*     */     //   #291	-> 2768
/*     */     //   #174	-> 2774
/*     */     //   #294	-> 2780
/*     */     //   #166	-> 2786
/*     */     //   #297	-> 2792
/*     */     //   #158	-> 2798
/*     */     //   #300	-> 2807
/*     */     //   #303	-> 2855
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   187	38	54	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   155	74	55	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   685	17	60	newBe	Lnet/minecraft/world/level/block/entity/BlockEntity;
/*     */     //   529	176	54	currentPos	Lnet/minecraft/core/BlockPos;
/*     */     //   645	60	55	be	Lnet/minecraft/world/level/block/entity/BlockEntity;
/*     */     //   475	242	59	index2	I
/*     */     //   429	308	58	index1	I
/*     */     //   384	373	57	index0	I
/*     */     //   349	408	56	_livEnt11	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   916	30	57	d_ent	Lnet/mcreator/jujutsucraft/entity/DomainExpansionEntityEntity;
/*     */     //   987	25	58	entityToSpawn	Lnet/minecraft/world/entity/Entity;
/*     */     //   959	53	57	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   893	119	56	domainEntities	Ljava/util/List;
/*     */     //   1041	21	56	le	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1519	25	55	be	Lnet/minecraft/world/level/block/entity/BlockEntity;
/*     */     //   2666	32	62	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
/*     */     //   2597	101	61	ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   2566	135	59	_entfound	Ljava/util/List;
/*     */     //   2751	17	59	_blockEntity	Lnet/minecraft/world/level/block/entity/BlockEntity;
/*     */     //   1479	1289	54	currentPos	Lnet/minecraft/core/BlockPos;
/*     */     //   1337	1443	58	index5	I
/*     */     //   1242	1550	57	index4	I
/*     */     //   1166	1638	56	index3	I
/*     */     //   0	2856	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	2856	1	x	D
/*     */     //   0	2856	3	y	D
/*     */     //   0	2856	5	z	D
/*     */     //   0	2856	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   9	2847	8	logic_a	Z
/*     */     //   12	2844	9	failed	Z
/*     */     //   15	2841	10	noBarrier	Z
/*     */     //   18	2838	11	entity_a	Lnet/minecraft/world/entity/Entity;
/*     */     //   21	2835	12	x_dis	D
/*     */     //   24	2832	14	x_dis_p	D
/*     */     //   27	2829	16	cnt2	D
/*     */     //   30	2826	18	range	D
/*     */     //   33	2823	20	x_pos	D
/*     */     //   36	2820	22	z_dis	D
/*     */     //   39	2817	24	domain_num	D
/*     */     //   42	2814	26	z_pos	D
/*     */     //   45	2811	28	dis_p	D
/*     */     //   48	2808	30	dis	D
/*     */     //   51	2805	32	loop_num	D
/*     */     //   54	2802	34	y_floor	D
/*     */     //   57	2799	36	y_dis_p	D
/*     */     //   60	2796	38	y_pos	D
/*     */     //   63	2793	40	y_dis	D
/*     */     //   66	2790	42	z_dis_p	D
/*     */     //   69	2787	44	close_type	D
/*     */     //   72	2784	46	speed	D
/*     */     //   76	2780	48	inside	Ljava/lang/String;
/*     */     //   80	2776	49	outside	Ljava/lang/String;
/*     */     //   84	2772	50	old_block	Ljava/lang/String;
/*     */     //   88	2768	51	floor	Ljava/lang/String;
/*     */     //   92	2764	52	cnt_type	Ljava/lang/String;
/*     */     //   100	2756	53	blockstate1	Lnet/minecraft/world/level/block/state/BlockState;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   893	119	56	domainEntities	Ljava/util/List<Lnet/mcreator/jujutsucraft/entity/DomainExpansionEntityEntity;>;
/*     */     //   2566	135	59	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*     */   }
/*     */   
/*     */   private static void placeBlockSafe(LevelAccessor world, BlockPos pos, String blockName) {
/* 306 */     if (!world.m_5776_() && blockName != null && !blockName.isEmpty())
/*     */       
/*     */       try {
/*     */ 
/*     */         
/* 311 */         BlockStateParser.BlockResult result = BlockStateParser.m_245437_(world
/* 312 */             .m_246945_(Registries.f_256747_), blockName, true);
/*     */ 
/*     */ 
/*     */         
/* 316 */         world.m_7731_(pos, result.f_234748_(), 3);
/* 317 */       } catch (Exception e) {
/* 318 */         String cleanName = blockName.contains("[") ? blockName.substring(0, blockName.indexOf("[")) : blockName;
/* 319 */         ResourceLocation res = new ResourceLocation(cleanName.contains(":") ? cleanName : ("minecraft:" + cleanName));
/* 320 */         Block block = (Block)ForgeRegistries.BLOCKS.getValue(res);
/* 321 */         if (block != null)
/* 322 */           world.m_7731_(pos, block.m_49966_(), 3); 
/*     */       }  
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DomainExpansionBattleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */