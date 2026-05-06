package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class ZonbaFallProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: aconst_null
    //   10: astore #4
    //   12: dconst_0
    //   13: dstore #5
    //   15: dconst_0
    //   16: dstore #7
    //   18: dconst_0
    //   19: dstore #9
    //   21: dconst_0
    //   22: dstore #11
    //   24: dconst_0
    //   25: dstore #13
    //   27: dconst_0
    //   28: dstore #15
    //   30: dconst_0
    //   31: dstore #17
    //   33: dconst_0
    //   34: dstore #19
    //   36: dconst_0
    //   37: dstore #21
    //   39: dconst_0
    //   40: dstore #23
    //   42: dconst_0
    //   43: dstore #25
    //   45: dconst_0
    //   46: dstore #27
    //   48: dconst_0
    //   49: dstore #29
    //   51: dconst_0
    //   52: dstore #31
    //   54: aload_1
    //   55: instanceof net/minecraft/world/entity/LivingEntity
    //   58: ifeq -> 92
    //   61: aload_1
    //   62: checkcast net/minecraft/world/entity/LivingEntity
    //   65: astore #33
    //   67: aload #33
    //   69: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   72: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   75: ifeq -> 92
    //   78: aload #33
    //   80: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   83: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   86: invokevirtual m_19564_ : ()I
    //   89: goto -> 93
    //   92: iconst_0
    //   93: bipush #50
    //   95: invokestatic min : (II)I
    //   98: i2d
    //   99: dstore #5
    //   101: aload_1
    //   102: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   105: dstore #11
    //   107: dconst_1
    //   108: aload_1
    //   109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   112: ldc 'cnt6'
    //   114: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   117: ldc2_w 0.1
    //   120: dmul
    //   121: dadd
    //   122: dstore #21
    //   124: aload_1
    //   125: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   128: ldc 'x_pos'
    //   130: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   133: dstore #13
    //   135: aload_1
    //   136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   139: ldc 'y_pos'
    //   141: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   144: dstore #29
    //   146: aload_1
    //   147: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   150: ldc 'z_pos'
    //   152: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   155: dstore #15
    //   157: aload_1
    //   158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   161: ldc 'cnt1'
    //   163: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   166: ldc2_w 15.0
    //   169: dcmpg
    //   170: ifge -> 810
    //   173: aload_1
    //   174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   177: ldc 'cnt1'
    //   179: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   182: ldc2_w 10.0
    //   185: dcmpl
    //   186: ifne -> 709
    //   189: aload_1
    //   190: instanceof net/minecraft/world/entity/Mob
    //   193: ifeq -> 210
    //   196: aload_1
    //   197: checkcast net/minecraft/world/entity/Mob
    //   200: astore #33
    //   202: aload #33
    //   204: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   207: goto -> 211
    //   210: aconst_null
    //   211: astore #4
    //   213: aload #4
    //   215: instanceof net/minecraft/world/entity/LivingEntity
    //   218: ifeq -> 273
    //   221: aload_1
    //   222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   225: ldc 'x_pos'
    //   227: aload #4
    //   229: invokevirtual m_20185_ : ()D
    //   232: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   235: aload_1
    //   236: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   239: ldc 'y_pos'
    //   241: aload #4
    //   243: invokevirtual m_20186_ : ()D
    //   246: aload #4
    //   248: invokevirtual m_20206_ : ()F
    //   251: f2d
    //   252: dadd
    //   253: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   256: aload_1
    //   257: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   260: ldc 'z_pos'
    //   262: aload #4
    //   264: invokevirtual m_20189_ : ()D
    //   267: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   270: goto -> 684
    //   273: ldc2_w 6.0
    //   276: dstore #19
    //   278: aload_1
    //   279: invokevirtual m_146908_ : ()F
    //   282: ldc 90.0
    //   284: fadd
    //   285: f2d
    //   286: invokestatic toRadians : (D)D
    //   289: dstore #17
    //   291: aload_1
    //   292: invokevirtual m_146909_ : ()F
    //   295: f2d
    //   296: invokestatic toRadians : (D)D
    //   299: dstore #31
    //   301: iconst_0
    //   302: istore #33
    //   304: iload #33
    //   306: bipush #8
    //   308: if_icmpge -> 651
    //   311: aload_1
    //   312: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   315: new net/minecraft/world/level/ClipContext
    //   318: dup
    //   319: aload_1
    //   320: fconst_1
    //   321: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   324: aload_1
    //   325: fconst_1
    //   326: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   329: aload_1
    //   330: fconst_1
    //   331: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   334: dload #19
    //   336: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   339: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   342: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   345: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   348: aload_1
    //   349: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   352: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   355: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   358: invokevirtual m_123341_ : ()I
    //   361: i2d
    //   362: dstore #13
    //   364: aload_1
    //   365: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   368: new net/minecraft/world/level/ClipContext
    //   371: dup
    //   372: aload_1
    //   373: fconst_1
    //   374: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   377: aload_1
    //   378: fconst_1
    //   379: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   382: aload_1
    //   383: fconst_1
    //   384: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   387: dload #19
    //   389: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   392: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   395: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   398: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   401: aload_1
    //   402: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   405: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   408: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   411: invokevirtual m_123342_ : ()I
    //   414: i2d
    //   415: dstore #29
    //   417: aload_1
    //   418: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   421: new net/minecraft/world/level/ClipContext
    //   424: dup
    //   425: aload_1
    //   426: fconst_1
    //   427: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   430: aload_1
    //   431: fconst_1
    //   432: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   435: aload_1
    //   436: fconst_1
    //   437: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   440: dload #19
    //   442: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   445: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   448: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   451: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   454: aload_1
    //   455: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   458: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   461: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   464: invokevirtual m_123343_ : ()I
    //   467: i2d
    //   468: dstore #15
    //   470: new net/minecraft/world/phys/Vec3
    //   473: dup
    //   474: dload #13
    //   476: dload #29
    //   478: dload #15
    //   480: invokespecial <init> : (DDD)V
    //   483: astore #34
    //   485: aload_0
    //   486: ldc net/minecraft/world/entity/Entity
    //   488: new net/minecraft/world/phys/AABB
    //   491: dup
    //   492: aload #34
    //   494: aload #34
    //   496: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   499: ldc2_w 6.0
    //   502: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   505: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   510: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   515: astore #35
    //   517: aload #35
    //   519: invokeinterface iterator : ()Ljava/util/Iterator;
    //   524: astore #36
    //   526: aload #36
    //   528: invokeinterface hasNext : ()Z
    //   533: ifeq -> 630
    //   536: aload #36
    //   538: invokeinterface next : ()Ljava/lang/Object;
    //   543: checkcast net/minecraft/world/entity/Entity
    //   546: astore #37
    //   548: aload_1
    //   549: aload #37
    //   551: if_acmpeq -> 627
    //   554: aload_0
    //   555: aload_1
    //   556: aload #37
    //   558: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   561: ifeq -> 627
    //   564: aload #37
    //   566: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   569: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   572: new net/minecraft/resources/ResourceLocation
    //   575: dup
    //   576: ldc 'forge:ranged_ammo'
    //   578: invokespecial <init> : (Ljava/lang/String;)V
    //   581: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   584: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   587: ifne -> 627
    //   590: iconst_1
    //   591: istore_2
    //   592: aload #37
    //   594: invokevirtual m_20185_ : ()D
    //   597: dstore #13
    //   599: aload #37
    //   601: invokevirtual m_20186_ : ()D
    //   604: aload #37
    //   606: invokevirtual m_20206_ : ()F
    //   609: f2d
    //   610: ldc2_w 0.5
    //   613: dmul
    //   614: dadd
    //   615: dstore #29
    //   617: aload #37
    //   619: invokevirtual m_20189_ : ()D
    //   622: dstore #15
    //   624: goto -> 630
    //   627: goto -> 526
    //   630: iload_2
    //   631: ifeq -> 637
    //   634: goto -> 651
    //   637: dload #19
    //   639: ldc2_w 6.0
    //   642: dadd
    //   643: dstore #19
    //   645: iinc #33, 1
    //   648: goto -> 304
    //   651: aload_1
    //   652: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   655: ldc 'x_pos'
    //   657: dload #13
    //   659: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   662: aload_1
    //   663: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   666: ldc 'y_pos'
    //   668: dload #29
    //   670: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   673: aload_1
    //   674: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   677: ldc 'z_pos'
    //   679: dload #15
    //   681: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   684: aload_1
    //   685: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   688: ldc 'y_pos'
    //   690: aload_1
    //   691: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   694: ldc 'y_pos'
    //   696: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   699: ldc2_w 24.0
    //   702: dadd
    //   703: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   706: goto -> 1964
    //   709: aload_0
    //   710: instanceof net/minecraft/server/level/ServerLevel
    //   713: ifeq -> 807
    //   716: aload_0
    //   717: checkcast net/minecraft/server/level/ServerLevel
    //   720: astore #33
    //   722: aload #33
    //   724: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   727: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   730: new net/minecraft/commands/CommandSourceStack
    //   733: dup
    //   734: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   737: new net/minecraft/world/phys/Vec3
    //   740: dup
    //   741: dload #13
    //   743: dload #29
    //   745: ldc2_w 8.0
    //   748: dsub
    //   749: dload #15
    //   751: invokespecial <init> : (DDD)V
    //   754: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   757: aload #33
    //   759: iconst_4
    //   760: ldc_w ''
    //   763: ldc_w ''
    //   766: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   769: aload #33
    //   771: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   774: aconst_null
    //   775: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   778: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   781: dload #11
    //   783: dconst_1
    //   784: dmul
    //   785: dload #11
    //   787: dconst_1
    //   788: dmul
    //   789: ldc2_w 10.0
    //   792: dload #11
    //   794: dmul
    //   795: invokestatic round : (D)J
    //   798: <illegal opcode> makeConcatWithConstants : (DDJ)Ljava/lang/String;
    //   803: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   806: pop
    //   807: goto -> 1964
    //   810: aload_1
    //   811: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   814: ldc_w 'cnt3'
    //   817: aload_1
    //   818: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   821: ldc_w 'cnt3'
    //   824: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   827: dconst_1
    //   828: dadd
    //   829: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   832: aload_1
    //   833: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   836: ldc 'cnt1'
    //   838: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   841: ldc2_w 15.0
    //   844: dcmpg
    //   845: ifgt -> 1101
    //   848: aload_0
    //   849: instanceof net/minecraft/world/level/Level
    //   852: ifeq -> 955
    //   855: aload_0
    //   856: checkcast net/minecraft/world/level/Level
    //   859: astore #33
    //   861: aload #33
    //   863: invokevirtual m_5776_ : ()Z
    //   866: ifne -> 915
    //   869: aload #33
    //   871: aconst_null
    //   872: dload #13
    //   874: dload #29
    //   876: dload #15
    //   878: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   881: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   884: new net/minecraft/resources/ResourceLocation
    //   887: dup
    //   888: ldc_w 'entity.lightning_bolt.thunder'
    //   891: invokespecial <init> : (Ljava/lang/String;)V
    //   894: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   899: checkcast net/minecraft/sounds/SoundEvent
    //   902: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   905: ldc_w 4.0
    //   908: fconst_1
    //   909: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   912: goto -> 955
    //   915: aload #33
    //   917: dload #13
    //   919: dload #29
    //   921: dload #15
    //   923: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   926: new net/minecraft/resources/ResourceLocation
    //   929: dup
    //   930: ldc_w 'entity.lightning_bolt.thunder'
    //   933: invokespecial <init> : (Ljava/lang/String;)V
    //   936: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   941: checkcast net/minecraft/sounds/SoundEvent
    //   944: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   947: ldc_w 4.0
    //   950: fconst_1
    //   951: iconst_0
    //   952: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   955: aload_0
    //   956: instanceof net/minecraft/world/level/Level
    //   959: ifeq -> 1066
    //   962: aload_0
    //   963: checkcast net/minecraft/world/level/Level
    //   966: astore #33
    //   968: aload #33
    //   970: invokevirtual m_5776_ : ()Z
    //   973: ifne -> 1024
    //   976: aload #33
    //   978: aconst_null
    //   979: dload #13
    //   981: dload #29
    //   983: dload #15
    //   985: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   988: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   991: new net/minecraft/resources/ResourceLocation
    //   994: dup
    //   995: ldc_w 'jujutsucraft:thunder_impact'
    //   998: invokespecial <init> : (Ljava/lang/String;)V
    //   1001: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1006: checkcast net/minecraft/sounds/SoundEvent
    //   1009: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1012: ldc_w 4.0
    //   1015: ldc_w 0.5
    //   1018: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1021: goto -> 1066
    //   1024: aload #33
    //   1026: dload #13
    //   1028: dload #29
    //   1030: dload #15
    //   1032: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1035: new net/minecraft/resources/ResourceLocation
    //   1038: dup
    //   1039: ldc_w 'jujutsucraft:thunder_impact'
    //   1042: invokespecial <init> : (Ljava/lang/String;)V
    //   1045: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1050: checkcast net/minecraft/sounds/SoundEvent
    //   1053: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1056: ldc_w 4.0
    //   1059: ldc_w 0.5
    //   1062: iconst_0
    //   1063: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1066: aload_1
    //   1067: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1070: ldc_w 'x_power'
    //   1073: dconst_0
    //   1074: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1077: aload_1
    //   1078: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1081: ldc_w 'y_power'
    //   1084: ldc2_w -1.0
    //   1087: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1090: aload_1
    //   1091: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1094: ldc_w 'z_power'
    //   1097: dconst_0
    //   1098: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1101: aload_1
    //   1102: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1105: ldc 'cnt1'
    //   1107: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1110: ldc2_w 20.0
    //   1113: dcmpg
    //   1114: ifge -> 1964
    //   1117: aload_1
    //   1118: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1121: ldc 'x_pos'
    //   1123: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1126: dstore #13
    //   1128: aload_1
    //   1129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1132: ldc 'y_pos'
    //   1134: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1137: dstore #29
    //   1139: aload_1
    //   1140: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1143: ldc 'z_pos'
    //   1145: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1148: dstore #15
    //   1150: aload_1
    //   1151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1154: ldc_w 'x_power'
    //   1157: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1160: dstore #27
    //   1162: aload_1
    //   1163: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1166: ldc_w 'y_power'
    //   1169: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1172: dstore #23
    //   1174: aload_1
    //   1175: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1178: ldc_w 'z_power'
    //   1181: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1184: dstore #25
    //   1186: aload_1
    //   1187: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1190: dload #21
    //   1192: dmul
    //   1193: dload #21
    //   1195: dmul
    //   1196: dload #21
    //   1198: dmul
    //   1199: dstore #11
    //   1201: iconst_0
    //   1202: istore #33
    //   1204: iload #33
    //   1206: dload #11
    //   1208: ldc2_w 12.0
    //   1211: dmul
    //   1212: d2i
    //   1213: if_icmpge -> 1268
    //   1216: aload_0
    //   1217: dload #11
    //   1219: dconst_1
    //   1220: dmul
    //   1221: ldc2_w 5.0
    //   1224: dconst_1
    //   1225: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1228: dconst_0
    //   1229: ldc2_w 6.0
    //   1232: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1235: dload #13
    //   1237: dload #13
    //   1239: dload #27
    //   1241: dadd
    //   1242: dload #29
    //   1244: dload #29
    //   1246: dload #23
    //   1248: dadd
    //   1249: dload #15
    //   1251: dload #15
    //   1253: dload #25
    //   1255: dadd
    //   1256: ldc_w 'end_rod'
    //   1259: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1262: iinc #33, 1
    //   1265: goto -> 1204
    //   1268: aload_1
    //   1269: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1272: ldc2_w 0.5
    //   1275: dmul
    //   1276: dstore #11
    //   1278: iconst_0
    //   1279: istore #33
    //   1281: iload #33
    //   1283: aload_1
    //   1284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1287: ldc_w 'cnt3'
    //   1290: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1293: ldc2_w 12.0
    //   1296: dmul
    //   1297: ldc2_w 48.0
    //   1300: invokestatic min : (DD)D
    //   1303: d2i
    //   1304: if_icmpge -> 1964
    //   1307: dload #7
    //   1309: dconst_0
    //   1310: dcmpl
    //   1311: ifle -> 1503
    //   1314: ldc2_w 2.0
    //   1317: dload #11
    //   1319: dmul
    //   1320: ldc2_w -0.5
    //   1323: dmul
    //   1324: dstore #7
    //   1326: aload_1
    //   1327: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1330: ldc_w 'Damage'
    //   1333: ldc2_w 15.0
    //   1336: dload #21
    //   1338: dmul
    //   1339: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1342: aload_1
    //   1343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1346: ldc_w 'Range'
    //   1349: ldc2_w 4.0
    //   1352: dload #11
    //   1354: dmul
    //   1355: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1358: aload_1
    //   1359: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1362: ldc_w 'knockback'
    //   1365: ldc2_w 0.5
    //   1368: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1371: aload_0
    //   1372: dload #13
    //   1374: dload #29
    //   1376: dload #15
    //   1378: aload_1
    //   1379: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1382: new net/minecraft/world/phys/Vec3
    //   1385: dup
    //   1386: dload #13
    //   1388: dload #29
    //   1390: dload #15
    //   1392: invokespecial <init> : (DDD)V
    //   1395: astore #34
    //   1397: aload_0
    //   1398: ldc net/minecraft/world/entity/Entity
    //   1400: new net/minecraft/world/phys/AABB
    //   1403: dup
    //   1404: aload #34
    //   1406: aload #34
    //   1408: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1411: aload_1
    //   1412: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1415: ldc_w 'Range'
    //   1418: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1421: ldc2_w 2.0
    //   1424: ddiv
    //   1425: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1428: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1433: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1438: astore #35
    //   1440: aload #35
    //   1442: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1447: astore #36
    //   1449: aload #36
    //   1451: invokeinterface hasNext : ()Z
    //   1456: ifeq -> 1503
    //   1459: aload #36
    //   1461: invokeinterface next : ()Ljava/lang/Object;
    //   1466: checkcast net/minecraft/world/entity/Entity
    //   1469: astore #37
    //   1471: aload_1
    //   1472: aload #37
    //   1474: if_acmpeq -> 1500
    //   1477: aload #37
    //   1479: invokevirtual m_6084_ : ()Z
    //   1482: ifeq -> 1500
    //   1485: aload_0
    //   1486: aload_1
    //   1487: aload #37
    //   1489: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1492: ifeq -> 1500
    //   1495: iconst_1
    //   1496: istore_3
    //   1497: goto -> 1503
    //   1500: goto -> 1449
    //   1503: aload_0
    //   1504: dload #13
    //   1506: dload #29
    //   1508: dload #15
    //   1510: ldc2_w 10.0
    //   1513: dload #11
    //   1515: dmul
    //   1516: ldc2_w 10.0
    //   1519: dload #11
    //   1521: dmul
    //   1522: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   1525: ifeq -> 1821
    //   1528: aload_0
    //   1529: dload #13
    //   1531: dload #27
    //   1533: dsub
    //   1534: dload #29
    //   1536: dload #23
    //   1538: dsub
    //   1539: dload #15
    //   1541: dload #25
    //   1543: dsub
    //   1544: ldc2_w 10.0
    //   1547: dload #11
    //   1549: dmul
    //   1550: ldc2_w 10.0
    //   1553: dload #11
    //   1555: dmul
    //   1556: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   1559: ifne -> 1719
    //   1562: aload_0
    //   1563: instanceof net/minecraft/server/level/ServerLevel
    //   1566: ifeq -> 1666
    //   1569: aload_0
    //   1570: checkcast net/minecraft/server/level/ServerLevel
    //   1573: astore #34
    //   1575: aload #34
    //   1577: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1580: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1583: new net/minecraft/commands/CommandSourceStack
    //   1586: dup
    //   1587: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1590: new net/minecraft/world/phys/Vec3
    //   1593: dup
    //   1594: dload #13
    //   1596: dload #29
    //   1598: dload #15
    //   1600: invokespecial <init> : (DDD)V
    //   1603: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   1606: aload #34
    //   1608: iconst_4
    //   1609: ldc_w ''
    //   1612: ldc_w ''
    //   1615: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1618: aload #34
    //   1620: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1623: aconst_null
    //   1624: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1627: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   1630: dload #11
    //   1632: ldc2_w 0.25
    //   1635: dmul
    //   1636: dload #11
    //   1638: ldc2_w 0.25
    //   1641: dmul
    //   1642: dload #11
    //   1644: ldc2_w 0.25
    //   1647: dmul
    //   1648: ldc2_w 4.0
    //   1651: dload #11
    //   1653: dmul
    //   1654: invokestatic round : (D)J
    //   1657: <illegal opcode> makeConcatWithConstants : (DDDJ)Ljava/lang/String;
    //   1662: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1665: pop
    //   1666: aload_0
    //   1667: ldc2_w 4.0
    //   1670: dload #11
    //   1672: dmul
    //   1673: ldc2_w 90.0
    //   1676: dconst_0
    //   1677: dload #11
    //   1679: dmul
    //   1680: ldc2_w 2.0
    //   1683: dload #11
    //   1685: dmul
    //   1686: ldc2_w 2.0
    //   1689: dload #13
    //   1691: dload #13
    //   1693: dload #29
    //   1695: dload #29
    //   1697: dload #11
    //   1699: ldc2_w 0.5
    //   1702: dmul
    //   1703: invokestatic random : ()D
    //   1706: dmul
    //   1707: dadd
    //   1708: dconst_0
    //   1709: dload #15
    //   1711: dload #15
    //   1713: ldc_w 'jujutsucraft:particle_big_smoke'
    //   1716: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1719: dload #19
    //   1721: dconst_0
    //   1722: dcmpl
    //   1723: ifle -> 1925
    //   1726: ldc2_w 2.0
    //   1729: dload #11
    //   1731: dmul
    //   1732: ldc2_w -0.5
    //   1735: dmul
    //   1736: dstore #19
    //   1738: aload_1
    //   1739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1742: ldc_w 'Damage'
    //   1745: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1748: invokestatic sqrt : (D)D
    //   1751: dstore #9
    //   1753: aload_1
    //   1754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1757: ldc_w 'BlockDamage'
    //   1760: ldc2_w 8.0
    //   1763: dload #21
    //   1765: dmul
    //   1766: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1769: aload_1
    //   1770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1773: ldc_w 'BlockRange'
    //   1776: ldc2_w 4.0
    //   1779: dload #11
    //   1781: dmul
    //   1782: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1785: aload_1
    //   1786: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1789: ldc_w 'noParticle'
    //   1792: iconst_1
    //   1793: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1796: aload_1
    //   1797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1800: ldc_w 'noEffect'
    //   1803: iconst_1
    //   1804: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1807: aload_0
    //   1808: dload #13
    //   1810: dload #29
    //   1812: dload #15
    //   1814: aload_1
    //   1815: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1818: goto -> 1925
    //   1821: aload_0
    //   1822: instanceof net/minecraft/server/level/ServerLevel
    //   1825: ifeq -> 1925
    //   1828: aload_0
    //   1829: checkcast net/minecraft/server/level/ServerLevel
    //   1832: astore #34
    //   1834: aload #34
    //   1836: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1839: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1842: new net/minecraft/commands/CommandSourceStack
    //   1845: dup
    //   1846: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1849: new net/minecraft/world/phys/Vec3
    //   1852: dup
    //   1853: dload #13
    //   1855: dload #29
    //   1857: dload #15
    //   1859: invokespecial <init> : (DDD)V
    //   1862: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   1865: aload #34
    //   1867: iconst_4
    //   1868: ldc_w ''
    //   1871: ldc_w ''
    //   1874: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1877: aload #34
    //   1879: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1882: aconst_null
    //   1883: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1886: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   1889: dload #11
    //   1891: ldc2_w 0.25
    //   1894: dmul
    //   1895: dload #11
    //   1897: ldc2_w 0.25
    //   1900: dmul
    //   1901: dload #11
    //   1903: ldc2_w 0.25
    //   1906: dmul
    //   1907: ldc2_w 4.0
    //   1910: dload #11
    //   1912: dmul
    //   1913: invokestatic round : (D)J
    //   1916: <illegal opcode> makeConcatWithConstants : (DDDJ)Ljava/lang/String;
    //   1921: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1924: pop
    //   1925: dload #13
    //   1927: dload #27
    //   1929: dadd
    //   1930: dstore #13
    //   1932: dload #29
    //   1934: dload #23
    //   1936: dadd
    //   1937: dstore #29
    //   1939: dload #15
    //   1941: dload #25
    //   1943: dadd
    //   1944: dstore #15
    //   1946: dload #19
    //   1948: dconst_1
    //   1949: dadd
    //   1950: dstore #19
    //   1952: dload #7
    //   1954: dconst_1
    //   1955: dadd
    //   1956: dstore #7
    //   1958: iinc #33, 1
    //   1961: goto -> 1281
    //   1964: aload_1
    //   1965: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1968: ldc 'cnt1'
    //   1970: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1973: ldc2_w 20.0
    //   1976: dcmpl
    //   1977: ifle -> 2056
    //   1980: aload_1
    //   1981: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1984: ldc_w 'cnt5'
    //   1987: aload_1
    //   1988: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1991: ldc_w 'cnt5'
    //   1994: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1997: dconst_1
    //   1998: dadd
    //   1999: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2002: aload_1
    //   2003: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2006: ldc_w 'cnt5'
    //   2009: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2012: ldc2_w 2.0
    //   2015: dcmpl
    //   2016: ifle -> 2033
    //   2019: aload_1
    //   2020: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2023: ldc_w 'skill'
    //   2026: dconst_0
    //   2027: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2030: goto -> 2056
    //   2033: aload_1
    //   2034: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2037: ldc 'cnt1'
    //   2039: ldc2_w 9.0
    //   2042: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2045: aload_1
    //   2046: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2049: ldc_w 'cnt3'
    //   2052: dconst_0
    //   2053: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2056: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #31	-> 0
    //   #32	-> 4
    //   #33	-> 5
    //   #34	-> 7
    //   #35	-> 9
    //   #36	-> 12
    //   #37	-> 15
    //   #38	-> 18
    //   #39	-> 21
    //   #40	-> 24
    //   #41	-> 27
    //   #42	-> 30
    //   #43	-> 33
    //   #44	-> 36
    //   #45	-> 39
    //   #46	-> 42
    //   #47	-> 45
    //   #48	-> 48
    //   #49	-> 51
    //   #50	-> 54
    //   #51	-> 101
    //   #52	-> 107
    //   #53	-> 124
    //   #54	-> 135
    //   #55	-> 146
    //   #56	-> 157
    //   #57	-> 173
    //   #58	-> 189
    //   #59	-> 213
    //   #60	-> 221
    //   #61	-> 235
    //   #62	-> 256
    //   #64	-> 273
    //   #65	-> 278
    //   #66	-> 291
    //   #67	-> 301
    //   #68	-> 311
    //   #69	-> 364
    //   #70	-> 417
    //   #72	-> 470
    //   #73	-> 485
    //   #74	-> 517
    //   #75	-> 548
    //   #76	-> 554
    //   #77	-> 590
    //   #78	-> 592
    //   #79	-> 599
    //   #80	-> 617
    //   #81	-> 624
    //   #84	-> 627
    //   #86	-> 630
    //   #87	-> 634
    //   #89	-> 637
    //   #67	-> 645
    //   #91	-> 651
    //   #92	-> 662
    //   #93	-> 673
    //   #95	-> 684
    //   #97	-> 709
    //   #98	-> 722
    //   #99	-> 766
    //   #100	-> 795
    //   #98	-> 803
    //   #103	-> 810
    //   #104	-> 832
    //   #105	-> 848
    //   #106	-> 861
    //   #107	-> 869
    //   #109	-> 915
    //   #112	-> 955
    //   #113	-> 968
    //   #114	-> 976
    //   #116	-> 1024
    //   #119	-> 1066
    //   #120	-> 1077
    //   #121	-> 1090
    //   #123	-> 1101
    //   #124	-> 1117
    //   #125	-> 1128
    //   #126	-> 1139
    //   #127	-> 1150
    //   #128	-> 1162
    //   #129	-> 1174
    //   #130	-> 1186
    //   #131	-> 1201
    //   #132	-> 1216
    //   #131	-> 1262
    //   #134	-> 1268
    //   #135	-> 1278
    //   #136	-> 1307
    //   #137	-> 1314
    //   #138	-> 1326
    //   #139	-> 1342
    //   #140	-> 1358
    //   #141	-> 1371
    //   #143	-> 1382
    //   #144	-> 1397
    //   #145	-> 1440
    //   #146	-> 1471
    //   #147	-> 1477
    //   #148	-> 1485
    //   #149	-> 1495
    //   #150	-> 1497
    //   #154	-> 1500
    //   #157	-> 1503
    //   #158	-> 1528
    //   #159	-> 1562
    //   #160	-> 1575
    //   #161	-> 1615
    //   #162	-> 1654
    //   #160	-> 1662
    //   #163	-> 1666
    //   #165	-> 1719
    //   #166	-> 1726
    //   #167	-> 1738
    //   #168	-> 1753
    //   #169	-> 1769
    //   #170	-> 1785
    //   #171	-> 1796
    //   #172	-> 1807
    //   #175	-> 1821
    //   #176	-> 1834
    //   #177	-> 1874
    //   #178	-> 1913
    //   #176	-> 1921
    //   #180	-> 1925
    //   #181	-> 1932
    //   #182	-> 1939
    //   #183	-> 1946
    //   #184	-> 1952
    //   #135	-> 1958
    //   #188	-> 1964
    //   #189	-> 1980
    //   #190	-> 2002
    //   #191	-> 2019
    //   #193	-> 2033
    //   #194	-> 2045
    //   #197	-> 2056
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   67	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   202	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   548	79	37	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   485	145	34	_center	Lnet/minecraft/world/phys/Vec3;
    //   517	113	35	_entfound	Ljava/util/List;
    //   304	347	33	index0	I
    //   722	85	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   861	94	33	_level	Lnet/minecraft/world/level/Level;
    //   968	98	33	_level	Lnet/minecraft/world/level/Level;
    //   1204	64	33	index1	I
    //   1471	29	37	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1397	106	34	_center	Lnet/minecraft/world/phys/Vec3;
    //   1440	63	35	_entfound	Ljava/util/List;
    //   1575	91	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1834	91	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1281	683	33	index2	I
    //   0	2057	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2057	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2050	2	SUCCESS	Z
    //   9	2048	3	logic_b	Z
    //   12	2045	4	entity_a	Lnet/minecraft/world/entity/Entity;
    //   15	2042	5	strength	D
    //   18	2039	7	distance	D
    //   21	2036	9	d	D
    //   24	2033	11	range	D
    //   27	2030	13	x_pos	D
    //   30	2027	15	z_pos	D
    //   33	2024	17	yaw	D
    //   36	2021	19	dis	D
    //   39	2018	21	CNT6	D
    //   42	2015	23	y_power	D
    //   45	2012	25	z_power	D
    //   48	2009	27	x_power	D
    //   51	2006	29	y_pos	D
    //   54	2003	31	pitch	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   517	113	35	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   1440	63	35	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ZonbaFallProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */