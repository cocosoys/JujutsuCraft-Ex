package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class OpenProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: dconst_0
    //   13: dstore #7
    //   15: dconst_0
    //   16: dstore #9
    //   18: dconst_0
    //   19: dstore #11
    //   21: dconst_0
    //   22: dstore #13
    //   24: dconst_0
    //   25: dstore #15
    //   27: dconst_0
    //   28: dstore #17
    //   30: dconst_0
    //   31: dstore #19
    //   33: dconst_0
    //   34: dstore #21
    //   36: dconst_0
    //   37: dstore #23
    //   39: dconst_0
    //   40: dstore #25
    //   42: dconst_0
    //   43: dstore #27
    //   45: dconst_0
    //   46: dstore #29
    //   48: aload_1
    //   49: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   52: ldc 'cnt1'
    //   54: aload_1
    //   55: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   58: ldc 'cnt1'
    //   60: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   63: dconst_1
    //   64: dadd
    //   65: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   68: aload_1
    //   69: instanceof net/minecraft/world/entity/LivingEntity
    //   72: ifeq -> 127
    //   75: aload_1
    //   76: checkcast net/minecraft/world/entity/LivingEntity
    //   79: astore #31
    //   81: aload #31
    //   83: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   86: invokevirtual m_5776_ : ()Z
    //   89: ifne -> 127
    //   92: aload #31
    //   94: new net/minecraft/world/effect/MobEffectInstance
    //   97: dup
    //   98: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   101: invokevirtual get : ()Ljava/lang/Object;
    //   104: checkcast net/minecraft/world/effect/MobEffect
    //   107: aload_1
    //   108: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   111: ldc 'COOLDOWN_TICKS'
    //   113: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   116: d2i
    //   117: iconst_0
    //   118: iconst_0
    //   119: iconst_0
    //   120: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   123: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   126: pop
    //   127: aload_1
    //   128: instanceof net/minecraft/world/entity/LivingEntity
    //   131: ifeq -> 173
    //   134: aload_1
    //   135: checkcast net/minecraft/world/entity/LivingEntity
    //   138: astore #31
    //   140: aload #31
    //   142: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   145: invokevirtual m_5776_ : ()Z
    //   148: ifne -> 173
    //   151: aload #31
    //   153: new net/minecraft/world/effect/MobEffectInstance
    //   156: dup
    //   157: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   160: bipush #10
    //   162: bipush #9
    //   164: iconst_0
    //   165: iconst_0
    //   166: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   169: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   172: pop
    //   173: aload_1
    //   174: instanceof net/minecraft/world/entity/Mob
    //   177: ifeq -> 194
    //   180: aload_1
    //   181: checkcast net/minecraft/world/entity/Mob
    //   184: astore #31
    //   186: aload #31
    //   188: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   191: goto -> 195
    //   194: aconst_null
    //   195: instanceof net/minecraft/world/entity/LivingEntity
    //   198: ifeq -> 311
    //   201: aload_1
    //   202: instanceof net/minecraft/world/entity/Mob
    //   205: ifeq -> 222
    //   208: aload_1
    //   209: checkcast net/minecraft/world/entity/Mob
    //   212: astore #32
    //   214: aload #32
    //   216: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   219: goto -> 223
    //   222: aconst_null
    //   223: invokevirtual m_20185_ : ()D
    //   226: aload_1
    //   227: instanceof net/minecraft/world/entity/Mob
    //   230: ifeq -> 247
    //   233: aload_1
    //   234: checkcast net/minecraft/world/entity/Mob
    //   237: astore #33
    //   239: aload #33
    //   241: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   244: goto -> 248
    //   247: aconst_null
    //   248: invokevirtual m_20186_ : ()D
    //   251: aload_1
    //   252: instanceof net/minecraft/world/entity/Mob
    //   255: ifeq -> 272
    //   258: aload_1
    //   259: checkcast net/minecraft/world/entity/Mob
    //   262: astore #32
    //   264: aload #32
    //   266: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   269: goto -> 273
    //   272: aconst_null
    //   273: invokevirtual m_20206_ : ()F
    //   276: f2d
    //   277: ldc2_w 0.5
    //   280: dmul
    //   281: dadd
    //   282: aload_1
    //   283: instanceof net/minecraft/world/entity/Mob
    //   286: ifeq -> 303
    //   289: aload_1
    //   290: checkcast net/minecraft/world/entity/Mob
    //   293: astore #32
    //   295: aload #32
    //   297: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   300: goto -> 304
    //   303: aconst_null
    //   304: invokevirtual m_20189_ : ()D
    //   307: aload_1
    //   308: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   311: aload_1
    //   312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   315: ldc 'x_power'
    //   317: aload_1
    //   318: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   321: getfield f_82479_ : D
    //   324: ldc2_w 3.0
    //   327: dmul
    //   328: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   331: aload_1
    //   332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   335: ldc 'y_power'
    //   337: aload_1
    //   338: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   341: getfield f_82480_ : D
    //   344: ldc2_w 3.0
    //   347: dmul
    //   348: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   351: aload_1
    //   352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   355: ldc 'z_power'
    //   357: aload_1
    //   358: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   361: getfield f_82481_ : D
    //   364: ldc2_w 3.0
    //   367: dmul
    //   368: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   371: aload_1
    //   372: invokevirtual m_146908_ : ()F
    //   375: ldc 90.0
    //   377: fadd
    //   378: f2d
    //   379: invokestatic toRadians : (D)D
    //   382: dstore #11
    //   384: aload_1
    //   385: invokevirtual m_146909_ : ()F
    //   388: f2d
    //   389: invokestatic toRadians : (D)D
    //   392: dstore #13
    //   394: aload_1
    //   395: invokevirtual m_20185_ : ()D
    //   398: dload #11
    //   400: invokestatic cos : (D)D
    //   403: dload #13
    //   405: invokestatic cos : (D)D
    //   408: dmul
    //   409: fconst_1
    //   410: aload_1
    //   411: invokevirtual m_20205_ : ()F
    //   414: fadd
    //   415: f2d
    //   416: dmul
    //   417: dadd
    //   418: dstore_3
    //   419: aload_1
    //   420: invokevirtual m_20186_ : ()D
    //   423: aload_1
    //   424: invokevirtual m_20206_ : ()F
    //   427: f2d
    //   428: ldc2_w 0.6
    //   431: dmul
    //   432: dadd
    //   433: dload #13
    //   435: invokestatic sin : (D)D
    //   438: ldc2_w -1.0
    //   441: dmul
    //   442: fconst_1
    //   443: aload_1
    //   444: invokevirtual m_20205_ : ()F
    //   447: fadd
    //   448: f2d
    //   449: dmul
    //   450: dadd
    //   451: dstore #5
    //   453: aload_1
    //   454: invokevirtual m_20189_ : ()D
    //   457: dload #11
    //   459: invokestatic sin : (D)D
    //   462: dload #13
    //   464: invokestatic cos : (D)D
    //   467: dmul
    //   468: fconst_1
    //   469: aload_1
    //   470: invokevirtual m_20205_ : ()F
    //   473: fadd
    //   474: f2d
    //   475: dmul
    //   476: dadd
    //   477: dstore #7
    //   479: aload_1
    //   480: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   483: ldc 'x_pos'
    //   485: dload_3
    //   486: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   489: aload_1
    //   490: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   493: ldc 'y_pos'
    //   495: dload #5
    //   497: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   500: aload_1
    //   501: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   504: ldc 'z_pos'
    //   506: dload #7
    //   508: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   511: aload_1
    //   512: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   515: ldc 'cnt1'
    //   517: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   520: ldc2_w 31.0
    //   523: dcmpg
    //   524: ifgt -> 1841
    //   527: aload_1
    //   528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   531: ldc 'cnt1'
    //   533: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   536: ldc2_w 15.0
    //   539: dcmpg
    //   540: ifgt -> 1269
    //   543: aload_1
    //   544: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   547: ldc 'cnt1'
    //   549: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   552: dconst_1
    //   553: dcmpl
    //   554: ifne -> 726
    //   557: aload_0
    //   558: instanceof net/minecraft/server/level/ServerLevel
    //   561: ifeq -> 622
    //   564: aload_0
    //   565: checkcast net/minecraft/server/level/ServerLevel
    //   568: astore #31
    //   570: aload #31
    //   572: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   575: dload_3
    //   576: dload #5
    //   578: dload #7
    //   580: ldc 10.0
    //   582: aload_1
    //   583: invokevirtual m_20205_ : ()F
    //   586: fmul
    //   587: f2i
    //   588: ldc2_w 0.1
    //   591: aload_1
    //   592: invokevirtual m_20205_ : ()F
    //   595: f2d
    //   596: dmul
    //   597: ldc2_w 0.1
    //   600: aload_1
    //   601: invokevirtual m_20205_ : ()F
    //   604: f2d
    //   605: dmul
    //   606: ldc2_w 0.1
    //   609: aload_1
    //   610: invokevirtual m_20205_ : ()F
    //   613: f2d
    //   614: dmul
    //   615: ldc2_w 0.05
    //   618: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   621: pop
    //   622: aload_0
    //   623: instanceof net/minecraft/world/level/Level
    //   626: ifeq -> 721
    //   629: aload_0
    //   630: checkcast net/minecraft/world/level/Level
    //   633: astore #31
    //   635: aload #31
    //   637: invokevirtual m_5776_ : ()Z
    //   640: ifne -> 685
    //   643: aload #31
    //   645: aconst_null
    //   646: dload_3
    //   647: dload #5
    //   649: dload #7
    //   651: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   654: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   657: new net/minecraft/resources/ResourceLocation
    //   660: dup
    //   661: ldc 'block.fire.ambient'
    //   663: invokespecial <init> : (Ljava/lang/String;)V
    //   666: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   671: checkcast net/minecraft/sounds/SoundEvent
    //   674: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   677: fconst_1
    //   678: fconst_1
    //   679: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   682: goto -> 721
    //   685: aload #31
    //   687: dload_3
    //   688: dload #5
    //   690: dload #7
    //   692: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   695: new net/minecraft/resources/ResourceLocation
    //   698: dup
    //   699: ldc 'block.fire.ambient'
    //   701: invokespecial <init> : (Ljava/lang/String;)V
    //   704: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   709: checkcast net/minecraft/sounds/SoundEvent
    //   712: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   715: fconst_1
    //   716: fconst_1
    //   717: iconst_0
    //   718: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   721: aload_0
    //   722: aload_1
    //   723: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   726: aload_1
    //   727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   730: ldc 'cnt1'
    //   732: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   735: ldc2_w 15.0
    //   738: dcmpl
    //   739: ifne -> 1841
    //   742: aload_1
    //   743: instanceof net/minecraft/world/entity/LivingEntity
    //   746: ifeq -> 764
    //   749: aload_1
    //   750: checkcast net/minecraft/world/entity/LivingEntity
    //   753: astore #31
    //   755: aload #31
    //   757: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   760: iconst_1
    //   761: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   764: sipush #200
    //   767: aload_1
    //   768: instanceof net/minecraft/world/entity/LivingEntity
    //   771: ifeq -> 805
    //   774: aload_1
    //   775: checkcast net/minecraft/world/entity/LivingEntity
    //   778: astore #31
    //   780: aload #31
    //   782: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   785: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   788: ifeq -> 805
    //   791: aload #31
    //   793: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   796: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   799: invokevirtual m_19564_ : ()I
    //   802: goto -> 806
    //   805: iconst_0
    //   806: bipush #20
    //   808: imul
    //   809: iadd
    //   810: i2d
    //   811: dstore #9
    //   813: aload_0
    //   814: instanceof net/minecraft/server/level/ServerLevel
    //   817: ifeq -> 1165
    //   820: aload_0
    //   821: checkcast net/minecraft/server/level/ServerLevel
    //   824: astore #31
    //   826: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.FLAME_ARROW : Lnet/minecraftforge/registries/RegistryObject;
    //   829: invokevirtual get : ()Ljava/lang/Object;
    //   832: checkcast net/minecraft/world/entity/EntityType
    //   835: aload #31
    //   837: aconst_null
    //   838: aconst_null
    //   839: dload_3
    //   840: dload #5
    //   842: dload #7
    //   844: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   847: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   850: iconst_0
    //   851: iconst_0
    //   852: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   855: astore #32
    //   857: aload #32
    //   859: ifnull -> 1165
    //   862: aload #32
    //   864: aload_0
    //   865: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   870: invokeinterface m_188501_ : ()F
    //   875: ldc_w 360.0
    //   878: fmul
    //   879: invokevirtual m_146922_ : (F)V
    //   882: aload_1
    //   883: aload #32
    //   885: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   888: aload #32
    //   890: astore #33
    //   892: aload #33
    //   894: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   897: invokevirtual m_5776_ : ()Z
    //   900: ifne -> 995
    //   903: aload #33
    //   905: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   908: ifnull -> 995
    //   911: aload #33
    //   913: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   916: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   919: new net/minecraft/commands/CommandSourceStack
    //   922: dup
    //   923: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   926: aload #33
    //   928: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   931: aload #33
    //   933: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   936: aload #33
    //   938: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   941: instanceof net/minecraft/server/level/ServerLevel
    //   944: ifeq -> 958
    //   947: aload #33
    //   949: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   952: checkcast net/minecraft/server/level/ServerLevel
    //   955: goto -> 959
    //   958: aconst_null
    //   959: iconst_4
    //   960: aload #33
    //   962: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   965: invokeinterface getString : ()Ljava/lang/String;
    //   970: aload #33
    //   972: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   975: aload #33
    //   977: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   980: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   983: aload #33
    //   985: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   988: ldc_w 'data merge entity @s {NoAI:1b}'
    //   991: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   994: pop
    //   995: aload #32
    //   997: astore #33
    //   999: aload #33
    //   1001: aload_1
    //   1002: invokevirtual m_146908_ : ()F
    //   1005: invokevirtual m_146922_ : (F)V
    //   1008: aload #33
    //   1010: aload_1
    //   1011: invokevirtual m_146909_ : ()F
    //   1014: invokevirtual m_146926_ : (F)V
    //   1017: aload #33
    //   1019: aload #33
    //   1021: invokevirtual m_146908_ : ()F
    //   1024: invokevirtual m_5618_ : (F)V
    //   1027: aload #33
    //   1029: aload #33
    //   1031: invokevirtual m_146908_ : ()F
    //   1034: invokevirtual m_5616_ : (F)V
    //   1037: aload #33
    //   1039: aload #33
    //   1041: invokevirtual m_146908_ : ()F
    //   1044: putfield f_19859_ : F
    //   1047: aload #33
    //   1049: aload #33
    //   1051: invokevirtual m_146909_ : ()F
    //   1054: putfield f_19860_ : F
    //   1057: aload #33
    //   1059: instanceof net/minecraft/world/entity/LivingEntity
    //   1062: ifeq -> 1092
    //   1065: aload #33
    //   1067: checkcast net/minecraft/world/entity/LivingEntity
    //   1070: astore #34
    //   1072: aload #34
    //   1074: aload #34
    //   1076: invokevirtual m_146908_ : ()F
    //   1079: putfield f_20884_ : F
    //   1082: aload #34
    //   1084: aload #34
    //   1086: invokevirtual m_146908_ : ()F
    //   1089: putfield f_20886_ : F
    //   1092: aload #32
    //   1094: instanceof net/minecraft/world/entity/LivingEntity
    //   1097: ifeq -> 1134
    //   1100: aload #32
    //   1102: checkcast net/minecraft/world/entity/LivingEntity
    //   1105: astore #33
    //   1107: aload #33
    //   1109: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1112: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1115: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1118: ifeq -> 1134
    //   1121: aload #33
    //   1123: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1126: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1129: dload #9
    //   1131: invokevirtual m_22100_ : (D)V
    //   1134: aload #32
    //   1136: instanceof net/minecraft/world/entity/LivingEntity
    //   1139: ifeq -> 1157
    //   1142: aload #32
    //   1144: checkcast net/minecraft/world/entity/LivingEntity
    //   1147: astore #33
    //   1149: aload #33
    //   1151: dload #9
    //   1153: d2f
    //   1154: invokevirtual m_21153_ : (F)V
    //   1157: aload #31
    //   1159: aload #32
    //   1161: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1164: pop
    //   1165: aload_0
    //   1166: instanceof net/minecraft/world/level/Level
    //   1169: ifeq -> 1266
    //   1172: aload_0
    //   1173: checkcast net/minecraft/world/level/Level
    //   1176: astore #31
    //   1178: aload #31
    //   1180: invokevirtual m_5776_ : ()Z
    //   1183: ifne -> 1229
    //   1186: aload #31
    //   1188: aconst_null
    //   1189: dload_3
    //   1190: dload #5
    //   1192: dload #7
    //   1194: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1197: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1200: new net/minecraft/resources/ResourceLocation
    //   1203: dup
    //   1204: ldc_w 'entity.blaze.shoot'
    //   1207: invokespecial <init> : (Ljava/lang/String;)V
    //   1210: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1215: checkcast net/minecraft/sounds/SoundEvent
    //   1218: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1221: fconst_1
    //   1222: fconst_1
    //   1223: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1226: goto -> 1266
    //   1229: aload #31
    //   1231: dload_3
    //   1232: dload #5
    //   1234: dload #7
    //   1236: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1239: new net/minecraft/resources/ResourceLocation
    //   1242: dup
    //   1243: ldc_w 'entity.blaze.shoot'
    //   1246: invokespecial <init> : (Ljava/lang/String;)V
    //   1249: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1254: checkcast net/minecraft/sounds/SoundEvent
    //   1257: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1260: fconst_1
    //   1261: fconst_1
    //   1262: iconst_0
    //   1263: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1266: goto -> 1841
    //   1269: aload_1
    //   1270: instanceof net/minecraft/world/entity/Mob
    //   1273: ifeq -> 1290
    //   1276: aload_1
    //   1277: checkcast net/minecraft/world/entity/Mob
    //   1280: astore #31
    //   1282: aload #31
    //   1284: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1287: goto -> 1291
    //   1290: aconst_null
    //   1291: instanceof net/minecraft/world/entity/LivingEntity
    //   1294: ifeq -> 1734
    //   1297: aload_1
    //   1298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1301: ldc_w 'PRESS_Z'
    //   1304: iconst_0
    //   1305: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1308: aload_0
    //   1309: aload_1
    //   1310: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   1313: ldc2_w 8.0
    //   1316: dcmpl
    //   1317: ifle -> 1473
    //   1320: aload_1
    //   1321: instanceof net/minecraft/world/entity/Mob
    //   1324: ifeq -> 1341
    //   1327: aload_1
    //   1328: checkcast net/minecraft/world/entity/Mob
    //   1331: astore #32
    //   1333: aload #32
    //   1335: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1338: goto -> 1342
    //   1341: aconst_null
    //   1342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1345: ldc_w 'skill'
    //   1348: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1351: dconst_0
    //   1352: dcmpl
    //   1353: ifeq -> 1462
    //   1356: aload_1
    //   1357: instanceof net/minecraft/world/entity/Mob
    //   1360: ifeq -> 1377
    //   1363: aload_1
    //   1364: checkcast net/minecraft/world/entity/Mob
    //   1367: astore #33
    //   1369: aload #33
    //   1371: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1374: goto -> 1378
    //   1377: aconst_null
    //   1378: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1381: ldc_w 'skill'
    //   1384: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1387: dconst_0
    //   1388: dcmpl
    //   1389: ifeq -> 1426
    //   1392: aload_1
    //   1393: instanceof net/minecraft/world/entity/Mob
    //   1396: ifeq -> 1413
    //   1399: aload_1
    //   1400: checkcast net/minecraft/world/entity/Mob
    //   1403: astore #34
    //   1405: aload #34
    //   1407: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1410: goto -> 1414
    //   1413: aconst_null
    //   1414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1417: ldc_w 'attack'
    //   1420: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1423: ifne -> 1462
    //   1426: aload_1
    //   1427: instanceof net/minecraft/world/entity/Mob
    //   1430: ifeq -> 1447
    //   1433: aload_1
    //   1434: checkcast net/minecraft/world/entity/Mob
    //   1437: astore #35
    //   1439: aload #35
    //   1441: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1444: goto -> 1448
    //   1447: aconst_null
    //   1448: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1451: ldc_w 'Damage'
    //   1454: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1457: dconst_0
    //   1458: dcmpl
    //   1459: ifne -> 1473
    //   1462: aload_1
    //   1463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1466: ldc_w 'PRESS_Z'
    //   1469: iconst_1
    //   1470: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1473: aload_1
    //   1474: instanceof net/minecraft/world/entity/Mob
    //   1477: ifeq -> 1494
    //   1480: aload_1
    //   1481: checkcast net/minecraft/world/entity/Mob
    //   1484: astore #32
    //   1486: aload #32
    //   1488: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1491: goto -> 1495
    //   1494: aconst_null
    //   1495: instanceof net/mcreator/jujutsucraft/entity/JogoEntity
    //   1498: ifeq -> 1650
    //   1501: aload_1
    //   1502: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1505: ldc_w 'cnt6'
    //   1508: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1511: ldc2_w 5.0
    //   1514: dcmpg
    //   1515: ifge -> 1650
    //   1518: aload_1
    //   1519: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1522: ldc_w 'PRESS_Z'
    //   1525: iconst_1
    //   1526: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1529: aload_1
    //   1530: instanceof net/minecraft/world/entity/Mob
    //   1533: ifeq -> 1550
    //   1536: aload_1
    //   1537: checkcast net/minecraft/world/entity/Mob
    //   1540: astore #33
    //   1542: aload #33
    //   1544: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1547: goto -> 1551
    //   1550: aconst_null
    //   1551: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1554: ldc_w 'skill'
    //   1557: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1560: ldc2_w 405.0
    //   1563: dcmpl
    //   1564: ifne -> 1650
    //   1567: aload_1
    //   1568: instanceof net/minecraft/world/entity/Mob
    //   1571: ifeq -> 1588
    //   1574: aload_1
    //   1575: checkcast net/minecraft/world/entity/Mob
    //   1578: astore #34
    //   1580: aload #34
    //   1582: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1585: goto -> 1589
    //   1588: aconst_null
    //   1589: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1592: ldc_w 'cnt6'
    //   1595: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1598: ldc2_w 5.0
    //   1601: dcmpl
    //   1602: ifge -> 1639
    //   1605: aload_1
    //   1606: instanceof net/minecraft/world/entity/Mob
    //   1609: ifeq -> 1626
    //   1612: aload_1
    //   1613: checkcast net/minecraft/world/entity/Mob
    //   1616: astore #35
    //   1618: aload #35
    //   1620: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1623: goto -> 1627
    //   1626: aconst_null
    //   1627: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1630: ldc_w 'PRESS_Z'
    //   1633: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1636: ifne -> 1650
    //   1639: aload_1
    //   1640: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1643: ldc_w 'PRESS_Z'
    //   1646: iconst_0
    //   1647: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1650: aload_1
    //   1651: instanceof net/minecraft/world/entity/Mob
    //   1654: ifeq -> 1671
    //   1657: aload_1
    //   1658: checkcast net/minecraft/world/entity/Mob
    //   1661: astore #32
    //   1663: aload #32
    //   1665: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1668: goto -> 1672
    //   1671: aconst_null
    //   1672: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   1675: ifeq -> 1706
    //   1678: aload_1
    //   1679: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1682: ldc_w 'cnt6'
    //   1685: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1688: ldc2_w 5.0
    //   1691: dcmpg
    //   1692: ifge -> 1706
    //   1695: aload_1
    //   1696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1699: ldc_w 'PRESS_Z'
    //   1702: iconst_1
    //   1703: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1706: aload_1
    //   1707: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1710: ldc_w 'cnt6'
    //   1713: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1716: ldc2_w 5.0
    //   1719: dcmpl
    //   1720: iflt -> 1734
    //   1723: aload_1
    //   1724: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1727: ldc_w 'PRESS_Z'
    //   1730: iconst_0
    //   1731: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1734: aload_1
    //   1735: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1738: ldc_w 'PRESS_Z'
    //   1741: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1744: ifeq -> 1841
    //   1747: aload_1
    //   1748: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1751: ldc 'cnt1'
    //   1753: aload_1
    //   1754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1757: ldc 'cnt1'
    //   1759: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1762: ldc2_w 30.0
    //   1765: invokestatic min : (DD)D
    //   1768: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1771: aload_1
    //   1772: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1775: ldc 'cnt1'
    //   1777: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1780: ldc2_w 30.0
    //   1783: dcmpl
    //   1784: iflt -> 1841
    //   1787: aload_1
    //   1788: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1791: ldc_w 'cnt6'
    //   1794: aload_1
    //   1795: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1798: ldc_w 'cnt6'
    //   1801: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1804: ldc2_w 0.1
    //   1807: dadd
    //   1808: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1811: aload_1
    //   1812: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1815: ldc_w 'cnt6'
    //   1818: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1821: ldc2_w 5.0
    //   1824: dcmpl
    //   1825: iflt -> 1841
    //   1828: aload_1
    //   1829: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1832: ldc_w 'cnt6'
    //   1835: ldc2_w 5.0
    //   1838: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1841: aload_1
    //   1842: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1845: ldc 'cnt1'
    //   1847: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1850: ldc2_w 31.0
    //   1853: dcmpl
    //   1854: iflt -> 1997
    //   1857: aload_1
    //   1858: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1861: ldc 'cnt1'
    //   1863: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1866: ldc2_w 31.0
    //   1869: dcmpl
    //   1870: ifne -> 1970
    //   1873: dconst_1
    //   1874: aload_1
    //   1875: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1878: ldc_w 'cnt6'
    //   1881: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1884: ldc2_w 0.1
    //   1887: dmul
    //   1888: dadd
    //   1889: dstore #15
    //   1891: aload_1
    //   1892: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1895: ldc_w 'Damage'
    //   1898: ldc2_w 17.5
    //   1901: dload #15
    //   1903: dmul
    //   1904: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1907: aload_1
    //   1908: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1911: ldc_w 'Range'
    //   1914: ldc2_w 12.0
    //   1917: dload #15
    //   1919: dmul
    //   1920: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1923: aload_1
    //   1924: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1927: ldc_w 'projectile_type'
    //   1930: dconst_1
    //   1931: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1934: aload_1
    //   1935: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1938: ldc_w 'knockback'
    //   1941: ldc2_w 0.5
    //   1944: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1947: aload_1
    //   1948: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1951: ldc_w 'effect'
    //   1954: ldc2_w 3.0
    //   1957: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1960: aload_0
    //   1961: dload_3
    //   1962: dload #5
    //   1964: dload #7
    //   1966: aload_1
    //   1967: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1970: aload_1
    //   1971: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1974: ldc 'cnt1'
    //   1976: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1979: ldc2_w 45.0
    //   1982: dcmpl
    //   1983: ifle -> 1997
    //   1986: aload_1
    //   1987: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1990: ldc_w 'skill'
    //   1993: dconst_0
    //   1994: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1997: aload_1
    //   1998: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2001: ldc 'cnt1'
    //   2003: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2006: ldc2_w 15.0
    //   2009: dcmpl
    //   2010: iflt -> 2897
    //   2013: aload_1
    //   2014: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2017: ldc 'cnt1'
    //   2019: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2022: ldc2_w 31.0
    //   2025: dcmpg
    //   2026: ifgt -> 2897
    //   2029: dconst_1
    //   2030: aload_1
    //   2031: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2034: ldc_w 'cnt6'
    //   2037: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2040: ldc2_w 0.2
    //   2043: dmul
    //   2044: dadd
    //   2045: dstore #15
    //   2047: aload_1
    //   2048: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2051: ldc 'cnt1'
    //   2053: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2056: ldc2_w 0.5
    //   2059: dmul
    //   2060: ldc2_w 4.0
    //   2063: invokestatic min : (DD)D
    //   2066: dload #15
    //   2068: dmul
    //   2069: dstore #17
    //   2071: invokestatic random : ()D
    //   2074: dconst_1
    //   2075: dcmpg
    //   2076: ifge -> 2229
    //   2079: iconst_0
    //   2080: istore #31
    //   2082: iload #31
    //   2084: iconst_4
    //   2085: if_icmpge -> 2218
    //   2088: aload_1
    //   2089: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2092: ldc_w 'BlockRange'
    //   2095: dload #17
    //   2097: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2100: aload_1
    //   2101: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2104: ldc_w 'BlockDamage'
    //   2107: ldc2_w 5.0
    //   2110: dload #15
    //   2112: dmul
    //   2113: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2116: aload_1
    //   2117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2120: ldc_w 'noParticle'
    //   2123: iconst_1
    //   2124: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2127: aload_0
    //   2128: dload_3
    //   2129: dload #5
    //   2131: dload #17
    //   2133: dadd
    //   2134: ldc2_w 0.5
    //   2137: dsub
    //   2138: dload #7
    //   2140: aload_1
    //   2141: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2144: ldc2_w 720.0
    //   2147: invokestatic random : ()D
    //   2150: dmul
    //   2151: invokestatic toRadians : (D)D
    //   2154: dstore #19
    //   2156: dload #17
    //   2158: invokestatic random : ()D
    //   2161: ldc2_w 0.5
    //   2164: dmul
    //   2165: ldc2_w 0.5
    //   2168: dadd
    //   2169: dmul
    //   2170: dstore #21
    //   2172: aload_1
    //   2173: invokevirtual m_20185_ : ()D
    //   2176: dload #19
    //   2178: invokestatic cos : (D)D
    //   2181: dload #21
    //   2183: dmul
    //   2184: dadd
    //   2185: dstore_3
    //   2186: aload_1
    //   2187: invokevirtual m_20189_ : ()D
    //   2190: dload #19
    //   2192: invokestatic sin : (D)D
    //   2195: dload #21
    //   2197: dmul
    //   2198: dadd
    //   2199: dstore #7
    //   2201: aload_1
    //   2202: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2205: ldc_w 'noEffect'
    //   2208: iconst_1
    //   2209: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2212: iinc #31, 1
    //   2215: goto -> 2082
    //   2218: aload_1
    //   2219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2222: ldc_w 'noEffect'
    //   2225: iconst_0
    //   2226: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2229: aload_1
    //   2230: invokevirtual m_20186_ : ()D
    //   2233: dstore #5
    //   2235: iconst_0
    //   2236: istore #31
    //   2238: iload #31
    //   2240: bipush #36
    //   2242: if_icmpge -> 2560
    //   2245: dload #19
    //   2247: ldc2_w 20.0
    //   2250: invokestatic random : ()D
    //   2253: dmul
    //   2254: invokestatic toRadians : (D)D
    //   2257: dadd
    //   2258: dstore #19
    //   2260: aload_1
    //   2261: invokevirtual m_20185_ : ()D
    //   2264: dload #19
    //   2266: invokestatic cos : (D)D
    //   2269: dload #17
    //   2271: dmul
    //   2272: dadd
    //   2273: dstore_3
    //   2274: aload_1
    //   2275: invokevirtual m_20189_ : ()D
    //   2278: dload #19
    //   2280: invokestatic sin : (D)D
    //   2283: dload #17
    //   2285: dmul
    //   2286: dadd
    //   2287: dstore #7
    //   2289: invokestatic random : ()D
    //   2292: ldc2_w 0.1
    //   2295: dload #15
    //   2297: dmul
    //   2298: dcmpg
    //   2299: ifge -> 2432
    //   2302: aload_0
    //   2303: instanceof net/minecraft/server/level/ServerLevel
    //   2306: ifeq -> 2350
    //   2309: aload_0
    //   2310: checkcast net/minecraft/server/level/ServerLevel
    //   2313: astore #32
    //   2315: aload #32
    //   2317: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2320: dload_3
    //   2321: dload #5
    //   2323: dload #7
    //   2325: iconst_1
    //   2326: dload #17
    //   2328: ldc2_w 0.05
    //   2331: dmul
    //   2332: dload #17
    //   2334: ldc2_w 0.05
    //   2337: dmul
    //   2338: dload #17
    //   2340: ldc2_w 0.05
    //   2343: dmul
    //   2344: dload #29
    //   2346: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2349: pop
    //   2350: invokestatic random : ()D
    //   2353: ldc2_w 0.1
    //   2356: dcmpg
    //   2357: ifge -> 2432
    //   2360: aload_1
    //   2361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2364: ldc_w 'cnt6'
    //   2367: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2370: ldc2_w 2.5
    //   2373: dcmpl
    //   2374: ifle -> 2432
    //   2377: aload_0
    //   2378: instanceof net/minecraft/server/level/ServerLevel
    //   2381: ifeq -> 2432
    //   2384: aload_0
    //   2385: checkcast net/minecraft/server/level/ServerLevel
    //   2388: astore #32
    //   2390: aload #32
    //   2392: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_MAGMA : Lnet/minecraftforge/registries/RegistryObject;
    //   2395: invokevirtual get : ()Ljava/lang/Object;
    //   2398: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2401: dload_3
    //   2402: dload #5
    //   2404: dload #7
    //   2406: iconst_1
    //   2407: dload #17
    //   2409: ldc2_w 0.5
    //   2412: dmul
    //   2413: dload #17
    //   2415: ldc2_w 0.05
    //   2418: dmul
    //   2419: dload #17
    //   2421: ldc2_w 0.5
    //   2424: dmul
    //   2425: ldc2_w 0.05
    //   2428: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2431: pop
    //   2432: invokestatic random : ()D
    //   2435: ldc2_w 0.005
    //   2438: dload #15
    //   2440: dmul
    //   2441: dcmpg
    //   2442: ifge -> 2493
    //   2445: aload_0
    //   2446: instanceof net/minecraft/server/level/ServerLevel
    //   2449: ifeq -> 2493
    //   2452: aload_0
    //   2453: checkcast net/minecraft/server/level/ServerLevel
    //   2456: astore #32
    //   2458: aload #32
    //   2460: getstatic net/minecraft/core/particles/ParticleTypes.f_123745_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2463: dload_3
    //   2464: dload #5
    //   2466: dload #7
    //   2468: iconst_1
    //   2469: dload #17
    //   2471: ldc2_w 0.05
    //   2474: dmul
    //   2475: dload #17
    //   2477: ldc2_w 0.05
    //   2480: dmul
    //   2481: dload #17
    //   2483: ldc2_w 0.05
    //   2486: dmul
    //   2487: dload #29
    //   2489: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2492: pop
    //   2493: invokestatic random : ()D
    //   2496: ldc2_w 0.05
    //   2499: dload #15
    //   2501: dmul
    //   2502: dcmpg
    //   2503: ifge -> 2554
    //   2506: aload_0
    //   2507: instanceof net/minecraft/server/level/ServerLevel
    //   2510: ifeq -> 2554
    //   2513: aload_0
    //   2514: checkcast net/minecraft/server/level/ServerLevel
    //   2517: astore #32
    //   2519: aload #32
    //   2521: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2524: dload_3
    //   2525: dload #5
    //   2527: dload #7
    //   2529: iconst_1
    //   2530: dload #17
    //   2532: ldc2_w 0.05
    //   2535: dmul
    //   2536: dload #17
    //   2538: ldc2_w 0.05
    //   2541: dmul
    //   2542: dload #17
    //   2544: ldc2_w 0.05
    //   2547: dmul
    //   2548: dload #29
    //   2550: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2553: pop
    //   2554: iinc #31, 1
    //   2557: goto -> 2238
    //   2560: aload_1
    //   2561: invokevirtual m_20185_ : ()D
    //   2564: dload #11
    //   2566: invokestatic cos : (D)D
    //   2569: dload #13
    //   2571: invokestatic cos : (D)D
    //   2574: dmul
    //   2575: fconst_1
    //   2576: aload_1
    //   2577: invokevirtual m_20205_ : ()F
    //   2580: fadd
    //   2581: f2d
    //   2582: dmul
    //   2583: dadd
    //   2584: dstore_3
    //   2585: aload_1
    //   2586: invokevirtual m_20186_ : ()D
    //   2589: aload_1
    //   2590: invokevirtual m_20206_ : ()F
    //   2593: f2d
    //   2594: ldc2_w 0.6
    //   2597: dmul
    //   2598: dadd
    //   2599: dload #13
    //   2601: invokestatic sin : (D)D
    //   2604: ldc2_w -1.0
    //   2607: dmul
    //   2608: fconst_1
    //   2609: aload_1
    //   2610: invokevirtual m_20205_ : ()F
    //   2613: fadd
    //   2614: f2d
    //   2615: dmul
    //   2616: dadd
    //   2617: dstore #5
    //   2619: aload_1
    //   2620: invokevirtual m_20189_ : ()D
    //   2623: dload #11
    //   2625: invokestatic sin : (D)D
    //   2628: dload #13
    //   2630: invokestatic cos : (D)D
    //   2633: dmul
    //   2634: fconst_1
    //   2635: aload_1
    //   2636: invokevirtual m_20205_ : ()F
    //   2639: fadd
    //   2640: f2d
    //   2641: dmul
    //   2642: dadd
    //   2643: dstore #7
    //   2645: aload_1
    //   2646: invokevirtual m_20185_ : ()D
    //   2649: dload #11
    //   2651: invokestatic cos : (D)D
    //   2654: dload #13
    //   2656: invokestatic cos : (D)D
    //   2659: dmul
    //   2660: ldc2_w 0.9
    //   2663: aload_1
    //   2664: invokevirtual m_20205_ : ()F
    //   2667: f2d
    //   2668: dadd
    //   2669: dmul
    //   2670: dadd
    //   2671: dload_3
    //   2672: dsub
    //   2673: dstore #23
    //   2675: aload_1
    //   2676: invokevirtual m_20186_ : ()D
    //   2679: aload_1
    //   2680: invokevirtual m_20206_ : ()F
    //   2683: f2d
    //   2684: ldc2_w 0.6
    //   2687: dmul
    //   2688: dadd
    //   2689: dload #13
    //   2691: invokestatic sin : (D)D
    //   2694: ldc2_w -1.0
    //   2697: dmul
    //   2698: ldc2_w 0.9
    //   2701: aload_1
    //   2702: invokevirtual m_20205_ : ()F
    //   2705: f2d
    //   2706: dadd
    //   2707: dmul
    //   2708: dadd
    //   2709: dload #5
    //   2711: dsub
    //   2712: dstore #25
    //   2714: aload_1
    //   2715: invokevirtual m_20189_ : ()D
    //   2718: dload #11
    //   2720: invokestatic sin : (D)D
    //   2723: dload #13
    //   2725: invokestatic cos : (D)D
    //   2728: dmul
    //   2729: ldc2_w 0.9
    //   2732: aload_1
    //   2733: invokevirtual m_20205_ : ()F
    //   2736: f2d
    //   2737: dadd
    //   2738: dmul
    //   2739: dadd
    //   2740: dload #7
    //   2742: dsub
    //   2743: dstore #27
    //   2745: dconst_0
    //   2746: dstore #17
    //   2748: iconst_0
    //   2749: istore #31
    //   2751: iload #31
    //   2753: fconst_1
    //   2754: aload_1
    //   2755: invokevirtual m_20205_ : ()F
    //   2758: fadd
    //   2759: ldc_w 3.0
    //   2762: fmul
    //   2763: ldc 10.0
    //   2765: fmul
    //   2766: invokestatic round : (F)I
    //   2769: if_icmpge -> 2897
    //   2772: invokestatic random : ()D
    //   2775: ldc2_w 0.05
    //   2778: dcmpg
    //   2779: ifge -> 2818
    //   2782: aload_0
    //   2783: instanceof net/minecraft/server/level/ServerLevel
    //   2786: ifeq -> 2818
    //   2789: aload_0
    //   2790: checkcast net/minecraft/server/level/ServerLevel
    //   2793: astore #32
    //   2795: aload #32
    //   2797: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2800: dload_3
    //   2801: dload #5
    //   2803: dload #7
    //   2805: iconst_1
    //   2806: dload #17
    //   2808: dload #17
    //   2810: dload #17
    //   2812: dload #17
    //   2814: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2817: pop
    //   2818: invokestatic random : ()D
    //   2821: ldc2_w 0.0025
    //   2824: dcmpg
    //   2825: ifge -> 2864
    //   2828: aload_0
    //   2829: instanceof net/minecraft/server/level/ServerLevel
    //   2832: ifeq -> 2864
    //   2835: aload_0
    //   2836: checkcast net/minecraft/server/level/ServerLevel
    //   2839: astore #32
    //   2841: aload #32
    //   2843: getstatic net/minecraft/core/particles/ParticleTypes.f_123745_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2846: dload_3
    //   2847: dload #5
    //   2849: dload #7
    //   2851: iconst_1
    //   2852: dload #17
    //   2854: dload #17
    //   2856: dload #17
    //   2858: dload #17
    //   2860: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2863: pop
    //   2864: dload_3
    //   2865: dload #23
    //   2867: dadd
    //   2868: dstore_3
    //   2869: dload #5
    //   2871: dload #25
    //   2873: dadd
    //   2874: dstore #5
    //   2876: dload #7
    //   2878: dload #27
    //   2880: dadd
    //   2881: dstore #7
    //   2883: dload #17
    //   2885: ldc2_w 0.001
    //   2888: dadd
    //   2889: dstore #17
    //   2891: iinc #31, 1
    //   2894: goto -> 2751
    //   2897: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #32	-> 0
    //   #33	-> 4
    //   #34	-> 5
    //   #35	-> 7
    //   #36	-> 9
    //   #37	-> 12
    //   #38	-> 15
    //   #39	-> 18
    //   #40	-> 21
    //   #41	-> 24
    //   #42	-> 27
    //   #43	-> 30
    //   #44	-> 33
    //   #45	-> 36
    //   #46	-> 39
    //   #47	-> 42
    //   #48	-> 45
    //   #49	-> 48
    //   #50	-> 68
    //   #51	-> 92
    //   #52	-> 127
    //   #53	-> 151
    //   #54	-> 173
    //   #55	-> 201
    //   #56	-> 226
    //   #57	-> 282
    //   #55	-> 308
    //   #59	-> 311
    //   #60	-> 331
    //   #61	-> 351
    //   #62	-> 371
    //   #63	-> 384
    //   #64	-> 394
    //   #65	-> 419
    //   #66	-> 453
    //   #67	-> 479
    //   #68	-> 489
    //   #69	-> 500
    //   #70	-> 511
    //   #71	-> 527
    //   #72	-> 543
    //   #73	-> 557
    //   #74	-> 570
    //   #75	-> 622
    //   #76	-> 635
    //   #77	-> 643
    //   #79	-> 685
    //   #82	-> 721
    //   #84	-> 726
    //   #85	-> 742
    //   #86	-> 755
    //   #87	-> 764
    //   #88	-> 813
    //   #89	-> 826
    //   #90	-> 857
    //   #91	-> 862
    //   #92	-> 882
    //   #94	-> 888
    //   #95	-> 892
    //   #96	-> 911
    //   #97	-> 962
    //   #96	-> 991
    //   #101	-> 995
    //   #102	-> 999
    //   #103	-> 1008
    //   #104	-> 1017
    //   #105	-> 1027
    //   #106	-> 1037
    //   #107	-> 1047
    //   #108	-> 1057
    //   #109	-> 1072
    //   #110	-> 1082
    //   #113	-> 1092
    //   #114	-> 1121
    //   #115	-> 1134
    //   #116	-> 1149
    //   #117	-> 1157
    //   #120	-> 1165
    //   #121	-> 1178
    //   #122	-> 1186
    //   #124	-> 1229
    //   #129	-> 1269
    //   #130	-> 1297
    //   #131	-> 1308
    //   #132	-> 1320
    //   #133	-> 1356
    //   #134	-> 1392
    //   #135	-> 1426
    //   #136	-> 1462
    //   #139	-> 1473
    //   #140	-> 1501
    //   #141	-> 1518
    //   #142	-> 1529
    //   #143	-> 1567
    //   #144	-> 1605
    //   #145	-> 1639
    //   #149	-> 1650
    //   #150	-> 1678
    //   #151	-> 1695
    //   #154	-> 1706
    //   #155	-> 1723
    //   #158	-> 1734
    //   #159	-> 1747
    //   #160	-> 1771
    //   #161	-> 1787
    //   #162	-> 1811
    //   #163	-> 1828
    //   #169	-> 1841
    //   #170	-> 1857
    //   #171	-> 1873
    //   #172	-> 1891
    //   #173	-> 1907
    //   #174	-> 1923
    //   #175	-> 1934
    //   #176	-> 1947
    //   #177	-> 1960
    //   #179	-> 1970
    //   #180	-> 1986
    //   #183	-> 1997
    //   #184	-> 2029
    //   #185	-> 2047
    //   #186	-> 2071
    //   #187	-> 2079
    //   #188	-> 2088
    //   #189	-> 2100
    //   #190	-> 2116
    //   #191	-> 2127
    //   #192	-> 2144
    //   #193	-> 2156
    //   #194	-> 2172
    //   #195	-> 2186
    //   #196	-> 2201
    //   #187	-> 2212
    //   #198	-> 2218
    //   #200	-> 2229
    //   #201	-> 2235
    //   #202	-> 2245
    //   #203	-> 2260
    //   #204	-> 2274
    //   #205	-> 2289
    //   #206	-> 2302
    //   #207	-> 2315
    //   #208	-> 2350
    //   #209	-> 2360
    //   #210	-> 2377
    //   #211	-> 2390
    //   #215	-> 2432
    //   #216	-> 2445
    //   #217	-> 2458
    //   #219	-> 2493
    //   #220	-> 2506
    //   #221	-> 2519
    //   #201	-> 2554
    //   #224	-> 2560
    //   #225	-> 2585
    //   #226	-> 2619
    //   #227	-> 2645
    //   #228	-> 2675
    //   #229	-> 2714
    //   #230	-> 2745
    //   #231	-> 2748
    //   #232	-> 2772
    //   #233	-> 2782
    //   #234	-> 2795
    //   #236	-> 2818
    //   #237	-> 2828
    //   #238	-> 2841
    //   #240	-> 2864
    //   #241	-> 2869
    //   #242	-> 2876
    //   #243	-> 2883
    //   #231	-> 2891
    //   #246	-> 2897
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   81	46	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   140	33	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   186	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   214	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   239	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   264	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   295	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   570	52	31	_level	Lnet/minecraft/server/level/ServerLevel;
    //   635	86	31	_level	Lnet/minecraft/world/level/Level;
    //   755	9	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   780	25	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   892	103	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1072	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   999	93	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1107	27	33	_livingEntity53	Lnet/minecraft/world/entity/LivingEntity;
    //   1149	8	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   857	308	32	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   826	339	31	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1178	88	31	_level	Lnet/minecraft/world/level/Level;
    //   1282	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1333	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1369	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1405	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1439	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1486	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1542	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1580	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1618	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1663	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2082	136	31	index0	I
    //   2315	35	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2390	42	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2458	35	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2519	35	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2238	322	31	index1	I
    //   2795	23	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2841	23	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2751	146	31	index2	I
    //   0	2898	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2898	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2891	2	rotate	Z
    //   9	2889	3	x_pos	D
    //   12	2886	5	y_pos	D
    //   15	2883	7	z_pos	D
    //   18	2880	9	HP	D
    //   21	2877	11	yaw	D
    //   24	2874	13	pitch	D
    //   27	2871	15	CNT6	D
    //   30	2868	17	distance	D
    //   33	2865	19	rad1	D
    //   36	2862	21	width	D
    //   39	2859	23	x_power	D
    //   42	2856	25	y_power	D
    //   45	2853	27	z_power	D
    //   48	2850	29	speed	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OpenProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */