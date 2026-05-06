/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.GameType;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class KeySpaceOnKeyPressedProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload #7
/*    */     //   2: ifnonnull -> 6
/*    */     //   5: return
/*    */     //   6: dconst_0
/*    */     //   7: dstore #8
/*    */     //   9: dconst_0
/*    */     //   10: dstore #10
/*    */     //   12: dconst_0
/*    */     //   13: dstore #12
/*    */     //   15: dconst_0
/*    */     //   16: dstore #14
/*    */     //   18: dconst_0
/*    */     //   19: dstore #16
/*    */     //   21: dconst_0
/*    */     //   22: dstore #18
/*    */     //   24: aload #7
/*    */     //   26: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   29: ldc 'PRESS_SPACE'
/*    */     //   31: iconst_1
/*    */     //   32: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   35: aload #7
/*    */     //   37: invokevirtual m_20096_ : ()Z
/*    */     //   40: ifne -> 858
/*    */     //   43: aload #7
/*    */     //   45: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   48: ifeq -> 858
/*    */     //   51: aload #7
/*    */     //   53: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   56: astore #20
/*    */     //   58: aload #20
/*    */     //   60: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   63: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   66: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   69: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   72: ifeq -> 858
/*    */     //   75: aload #7
/*    */     //   77: instanceof net/minecraft/world/entity/player/Player
/*    */     //   80: ifeq -> 113
/*    */     //   83: new net/mcreator/jujutsucraft/procedures/KeySpaceOnKeyPressedProcedure$1
/*    */     //   86: dup
/*    */     //   87: invokespecial <init> : ()V
/*    */     //   90: aload #7
/*    */     //   92: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   95: ifne -> 858
/*    */     //   98: new net/mcreator/jujutsucraft/procedures/KeySpaceOnKeyPressedProcedure$2
/*    */     //   101: dup
/*    */     //   102: invokespecial <init> : ()V
/*    */     //   105: aload #7
/*    */     //   107: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   110: ifne -> 858
/*    */     //   113: aload #7
/*    */     //   115: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   118: ifeq -> 166
/*    */     //   121: aload #7
/*    */     //   123: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   126: astore #21
/*    */     //   128: aload #21
/*    */     //   130: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   133: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   136: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   139: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   142: ifeq -> 166
/*    */     //   145: aload #21
/*    */     //   147: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   150: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   153: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   156: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   159: invokevirtual m_19564_ : ()I
/*    */     //   162: i2d
/*    */     //   163: goto -> 167
/*    */     //   166: dconst_0
/*    */     //   167: dstore #10
/*    */     //   169: aload #7
/*    */     //   171: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   174: ifeq -> 222
/*    */     //   177: aload #7
/*    */     //   179: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   182: astore #21
/*    */     //   184: aload #21
/*    */     //   186: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   189: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   192: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   195: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   198: ifeq -> 222
/*    */     //   201: aload #21
/*    */     //   203: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   206: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   209: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   212: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   215: invokevirtual m_19557_ : ()I
/*    */     //   218: i2d
/*    */     //   219: goto -> 223
/*    */     //   222: dconst_0
/*    */     //   223: dstore #8
/*    */     //   225: aload #7
/*    */     //   227: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   230: ifeq -> 255
/*    */     //   233: aload #7
/*    */     //   235: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   238: astore #21
/*    */     //   240: aload #21
/*    */     //   242: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   245: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   248: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   251: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   254: pop
/*    */     //   255: dload #10
/*    */     //   257: dconst_1
/*    */     //   258: dcmpl
/*    */     //   259: iflt -> 320
/*    */     //   262: aload #7
/*    */     //   264: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   267: ifeq -> 320
/*    */     //   270: aload #7
/*    */     //   272: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   275: astore #21
/*    */     //   277: aload #21
/*    */     //   279: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   282: invokevirtual m_5776_ : ()Z
/*    */     //   285: ifne -> 320
/*    */     //   288: aload #21
/*    */     //   290: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   293: dup
/*    */     //   294: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   297: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   300: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   303: dload #8
/*    */     //   305: d2i
/*    */     //   306: dload #10
/*    */     //   308: dconst_1
/*    */     //   309: dsub
/*    */     //   310: d2i
/*    */     //   311: iconst_0
/*    */     //   312: iconst_0
/*    */     //   313: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   316: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   319: pop
/*    */     //   320: dconst_1
/*    */     //   321: dstore #18
/*    */     //   323: aload #7
/*    */     //   325: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   328: ldc 'PRESS_W'
/*    */     //   330: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   333: ifne -> 379
/*    */     //   336: aload #7
/*    */     //   338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   341: ldc 'PRESS_S'
/*    */     //   343: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   346: ifne -> 379
/*    */     //   349: aload #7
/*    */     //   351: instanceof net/minecraft/world/entity/Mob
/*    */     //   354: ifeq -> 372
/*    */     //   357: aload #7
/*    */     //   359: checkcast net/minecraft/world/entity/Mob
/*    */     //   362: astore #21
/*    */     //   364: aload #21
/*    */     //   366: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   369: goto -> 373
/*    */     //   372: aconst_null
/*    */     //   373: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   376: ifeq -> 488
/*    */     //   379: aload #7
/*    */     //   381: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   384: invokevirtual m_7096_ : ()D
/*    */     //   387: aload #7
/*    */     //   389: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   392: getfield f_82479_ : D
/*    */     //   395: dload #18
/*    */     //   397: dmul
/*    */     //   398: aload #7
/*    */     //   400: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   403: ldc 'PRESS_S'
/*    */     //   405: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   408: ifeq -> 415
/*    */     //   411: iconst_m1
/*    */     //   412: goto -> 416
/*    */     //   415: iconst_1
/*    */     //   416: i2d
/*    */     //   417: dmul
/*    */     //   418: dadd
/*    */     //   419: dstore #12
/*    */     //   421: aload #7
/*    */     //   423: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   426: invokevirtual m_7098_ : ()D
/*    */     //   429: aload #7
/*    */     //   431: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   434: getfield f_82480_ : D
/*    */     //   437: dload #18
/*    */     //   439: dmul
/*    */     //   440: dadd
/*    */     //   441: dstore #14
/*    */     //   443: aload #7
/*    */     //   445: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   448: invokevirtual m_7094_ : ()D
/*    */     //   451: aload #7
/*    */     //   453: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   456: getfield f_82481_ : D
/*    */     //   459: dload #18
/*    */     //   461: dmul
/*    */     //   462: aload #7
/*    */     //   464: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   467: ldc 'PRESS_S'
/*    */     //   469: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   472: ifeq -> 479
/*    */     //   475: iconst_m1
/*    */     //   476: goto -> 480
/*    */     //   479: iconst_1
/*    */     //   480: i2d
/*    */     //   481: dmul
/*    */     //   482: dadd
/*    */     //   483: dstore #16
/*    */     //   485: goto -> 523
/*    */     //   488: aload #7
/*    */     //   490: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   493: invokevirtual m_7096_ : ()D
/*    */     //   496: dstore #12
/*    */     //   498: aload #7
/*    */     //   500: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   503: invokevirtual m_7098_ : ()D
/*    */     //   506: dconst_1
/*    */     //   507: dload #18
/*    */     //   509: dmul
/*    */     //   510: dadd
/*    */     //   511: dstore #14
/*    */     //   513: aload #7
/*    */     //   515: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   518: invokevirtual m_7094_ : ()D
/*    */     //   521: dstore #16
/*    */     //   523: dload #12
/*    */     //   525: dconst_0
/*    */     //   526: dcmpg
/*    */     //   527: ifge -> 555
/*    */     //   530: aload #7
/*    */     //   532: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   535: invokevirtual m_7096_ : ()D
/*    */     //   538: dload #12
/*    */     //   540: dload #18
/*    */     //   542: ldc2_w -1.0
/*    */     //   545: dmul
/*    */     //   546: invokestatic max : (DD)D
/*    */     //   549: invokestatic min : (DD)D
/*    */     //   552: goto -> 575
/*    */     //   555: aload #7
/*    */     //   557: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   560: invokevirtual m_7096_ : ()D
/*    */     //   563: dload #12
/*    */     //   565: dload #18
/*    */     //   567: dconst_1
/*    */     //   568: dmul
/*    */     //   569: invokestatic min : (DD)D
/*    */     //   572: invokestatic max : (DD)D
/*    */     //   575: dstore #12
/*    */     //   577: dload #14
/*    */     //   579: dconst_0
/*    */     //   580: dcmpg
/*    */     //   581: ifge -> 609
/*    */     //   584: aload #7
/*    */     //   586: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   589: invokevirtual m_7098_ : ()D
/*    */     //   592: dload #14
/*    */     //   594: dload #18
/*    */     //   596: ldc2_w -1.0
/*    */     //   599: dmul
/*    */     //   600: invokestatic max : (DD)D
/*    */     //   603: invokestatic min : (DD)D
/*    */     //   606: goto -> 629
/*    */     //   609: aload #7
/*    */     //   611: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   614: invokevirtual m_7098_ : ()D
/*    */     //   617: dload #14
/*    */     //   619: dload #18
/*    */     //   621: dconst_1
/*    */     //   622: dmul
/*    */     //   623: invokestatic min : (DD)D
/*    */     //   626: invokestatic max : (DD)D
/*    */     //   629: dstore #14
/*    */     //   631: dload #16
/*    */     //   633: dconst_0
/*    */     //   634: dcmpg
/*    */     //   635: ifge -> 663
/*    */     //   638: aload #7
/*    */     //   640: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   643: invokevirtual m_7094_ : ()D
/*    */     //   646: dload #16
/*    */     //   648: dload #18
/*    */     //   650: ldc2_w -1.0
/*    */     //   653: dmul
/*    */     //   654: invokestatic max : (DD)D
/*    */     //   657: invokestatic min : (DD)D
/*    */     //   660: goto -> 683
/*    */     //   663: aload #7
/*    */     //   665: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   668: invokevirtual m_7094_ : ()D
/*    */     //   671: dload #16
/*    */     //   673: dload #18
/*    */     //   675: dconst_1
/*    */     //   676: dmul
/*    */     //   677: invokestatic min : (DD)D
/*    */     //   680: invokestatic max : (DD)D
/*    */     //   683: dstore #16
/*    */     //   685: aload #7
/*    */     //   687: new net/minecraft/world/phys/Vec3
/*    */     //   690: dup
/*    */     //   691: dload #12
/*    */     //   693: dload #14
/*    */     //   695: dload #16
/*    */     //   697: invokespecial <init> : (DDD)V
/*    */     //   700: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   703: aload #7
/*    */     //   705: fconst_0
/*    */     //   706: putfield f_19789_ : F
/*    */     //   709: iconst_0
/*    */     //   710: istore #21
/*    */     //   712: iload #21
/*    */     //   714: iconst_3
/*    */     //   715: if_icmpge -> 821
/*    */     //   718: aload_0
/*    */     //   719: instanceof net/minecraft/world/level/Level
/*    */     //   722: ifeq -> 815
/*    */     //   725: aload_0
/*    */     //   726: checkcast net/minecraft/world/level/Level
/*    */     //   729: astore #22
/*    */     //   731: aload #22
/*    */     //   733: invokevirtual m_5776_ : ()Z
/*    */     //   736: ifne -> 780
/*    */     //   739: aload #22
/*    */     //   741: aconst_null
/*    */     //   742: dload_1
/*    */     //   743: dload_3
/*    */     //   744: dload #5
/*    */     //   746: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   749: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   752: new net/minecraft/resources/ResourceLocation
/*    */     //   755: dup
/*    */     //   756: ldc 'block.glass.fall'
/*    */     //   758: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   761: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   766: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   769: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   772: fconst_1
/*    */     //   773: fconst_1
/*    */     //   774: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*    */     //   777: goto -> 815
/*    */     //   780: aload #22
/*    */     //   782: dload_1
/*    */     //   783: dload_3
/*    */     //   784: dload #5
/*    */     //   786: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   789: new net/minecraft/resources/ResourceLocation
/*    */     //   792: dup
/*    */     //   793: ldc 'block.glass.fall'
/*    */     //   795: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   798: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   803: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   806: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   809: fconst_1
/*    */     //   810: fconst_1
/*    */     //   811: iconst_0
/*    */     //   812: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*    */     //   815: iinc #21, 1
/*    */     //   818: goto -> 712
/*    */     //   821: aload_0
/*    */     //   822: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   825: ifeq -> 858
/*    */     //   828: aload_0
/*    */     //   829: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   832: astore #21
/*    */     //   834: aload #21
/*    */     //   836: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_SHOCK_HIT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   839: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   842: checkcast net/minecraft/core/particles/SimpleParticleType
/*    */     //   845: dload_1
/*    */     //   846: dload_3
/*    */     //   847: dload #5
/*    */     //   849: iconst_0
/*    */     //   850: dconst_0
/*    */     //   851: dconst_0
/*    */     //   852: dconst_0
/*    */     //   853: dconst_0
/*    */     //   854: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*    */     //   857: pop
/*    */     //   858: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #27	-> 0
/*    */     //   #28	-> 5
/*    */     //   #29	-> 6
/*    */     //   #30	-> 9
/*    */     //   #31	-> 12
/*    */     //   #32	-> 15
/*    */     //   #33	-> 18
/*    */     //   #34	-> 21
/*    */     //   #35	-> 24
/*    */     //   #36	-> 35
/*    */     //   #37	-> 43
/*    */     //   #38	-> 75
/*    */     //   #48	-> 92
/*    */     //   #58	-> 107
/*    */     //   #59	-> 113
/*    */     //   #60	-> 169
/*    */     //   #61	-> 225
/*    */     //   #62	-> 240
/*    */     //   #63	-> 255
/*    */     //   #64	-> 262
/*    */     //   #65	-> 288
/*    */     //   #67	-> 320
/*    */     //   #68	-> 323
/*    */     //   #69	-> 379
/*    */     //   #70	-> 421
/*    */     //   #71	-> 443
/*    */     //   #73	-> 488
/*    */     //   #74	-> 498
/*    */     //   #75	-> 513
/*    */     //   #77	-> 523
/*    */     //   #78	-> 577
/*    */     //   #79	-> 631
/*    */     //   #80	-> 685
/*    */     //   #81	-> 703
/*    */     //   #82	-> 709
/*    */     //   #83	-> 718
/*    */     //   #84	-> 731
/*    */     //   #85	-> 739
/*    */     //   #87	-> 780
/*    */     //   #82	-> 815
/*    */     //   #91	-> 821
/*    */     //   #92	-> 834
/*    */     //   #96	-> 858
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   128	38	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   184	38	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   240	15	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   277	43	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   364	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   731	84	22	_level	Lnet/minecraft/world/level/Level;
/*    */     //   712	109	21	index0	I
/*    */     //   834	24	21	_level	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   58	800	20	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	859	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	859	1	x	D
/*    */     //   0	859	3	y	D
/*    */     //   0	859	5	z	D
/*    */     //   0	859	7	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   9	850	8	NUM2	D
/*    */     //   12	847	10	NUM1	D
/*    */     //   15	844	12	x_power	D
/*    */     //   18	841	14	y_power	D
/*    */     //   21	838	16	z_power	D
/*    */     //   24	835	18	speed	D
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KeySpaceOnKeyPressedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */