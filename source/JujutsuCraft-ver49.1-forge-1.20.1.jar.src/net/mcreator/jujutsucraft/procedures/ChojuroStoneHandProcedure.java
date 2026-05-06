package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class ChojuroStoneHandProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: aconst_null
    //   8: astore_3
    //   9: dconst_0
    //   10: dstore #4
    //   12: dconst_0
    //   13: dstore #6
    //   15: dconst_0
    //   16: dstore #8
    //   18: dconst_0
    //   19: dstore #10
    //   21: dconst_0
    //   22: dstore #12
    //   24: dconst_0
    //   25: dstore #14
    //   27: dconst_0
    //   28: dstore #16
    //   30: aload_1
    //   31: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   34: ldc 'cnt1'
    //   36: aload_1
    //   37: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   40: ldc 'cnt1'
    //   42: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   45: dconst_1
    //   46: dadd
    //   47: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   50: aload_1
    //   51: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   54: ldc 'cnt2'
    //   56: aload_1
    //   57: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   60: ldc 'cnt2'
    //   62: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   65: dconst_1
    //   66: dadd
    //   67: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   70: aload_1
    //   71: instanceof net/minecraft/world/entity/Mob
    //   74: ifeq -> 91
    //   77: aload_1
    //   78: checkcast net/minecraft/world/entity/Mob
    //   81: astore #18
    //   83: aload #18
    //   85: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   88: goto -> 92
    //   91: aconst_null
    //   92: astore_3
    //   93: aload_3
    //   94: instanceof net/minecraft/world/entity/LivingEntity
    //   97: ifeq -> 136
    //   100: aload_1
    //   101: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   104: new net/minecraft/world/phys/Vec3
    //   107: dup
    //   108: aload_3
    //   109: invokevirtual m_20185_ : ()D
    //   112: aload_3
    //   113: invokevirtual m_20186_ : ()D
    //   116: aload_3
    //   117: invokevirtual m_20206_ : ()F
    //   120: f2d
    //   121: ldc2_w 0.5
    //   124: dmul
    //   125: dadd
    //   126: aload_3
    //   127: invokevirtual m_20189_ : ()D
    //   130: invokespecial <init> : (DDD)V
    //   133: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   136: aload_1
    //   137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   140: ldc 'cnt1'
    //   142: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   145: ldc2_w 30.0
    //   148: dcmpg
    //   149: ifgt -> 774
    //   152: aload_1
    //   153: invokevirtual m_146908_ : ()F
    //   156: ldc 90.0
    //   158: fadd
    //   159: f2d
    //   160: invokestatic toRadians : (D)D
    //   163: dstore #14
    //   165: aload_1
    //   166: invokevirtual m_146909_ : ()F
    //   169: f2d
    //   170: invokestatic toRadians : (D)D
    //   173: dstore #4
    //   175: aload_1
    //   176: invokevirtual m_20185_ : ()D
    //   179: dload #14
    //   181: invokestatic cos : (D)D
    //   184: dload #4
    //   186: invokestatic cos : (D)D
    //   189: dmul
    //   190: ldc2_w 1.5
    //   193: aload_1
    //   194: invokevirtual m_20205_ : ()F
    //   197: f2d
    //   198: dadd
    //   199: dmul
    //   200: dadd
    //   201: dstore #8
    //   203: aload_1
    //   204: invokevirtual m_20186_ : ()D
    //   207: aload_1
    //   208: invokevirtual m_20206_ : ()F
    //   211: f2d
    //   212: ldc2_w 0.6
    //   215: dmul
    //   216: dadd
    //   217: dload #4
    //   219: invokestatic sin : (D)D
    //   222: ldc2_w -1.0
    //   225: dmul
    //   226: ldc2_w 1.5
    //   229: aload_1
    //   230: invokevirtual m_20205_ : ()F
    //   233: f2d
    //   234: dadd
    //   235: dmul
    //   236: dadd
    //   237: dstore #10
    //   239: aload_1
    //   240: invokevirtual m_20189_ : ()D
    //   243: dload #14
    //   245: invokestatic sin : (D)D
    //   248: dload #4
    //   250: invokestatic cos : (D)D
    //   253: dmul
    //   254: ldc2_w 1.5
    //   257: aload_1
    //   258: invokevirtual m_20205_ : ()F
    //   261: f2d
    //   262: dadd
    //   263: dmul
    //   264: dadd
    //   265: dstore #12
    //   267: aload_1
    //   268: instanceof net/minecraft/world/entity/LivingEntity
    //   271: ifeq -> 326
    //   274: aload_1
    //   275: checkcast net/minecraft/world/entity/LivingEntity
    //   278: astore #18
    //   280: aload #18
    //   282: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   285: invokevirtual m_5776_ : ()Z
    //   288: ifne -> 326
    //   291: aload #18
    //   293: new net/minecraft/world/effect/MobEffectInstance
    //   296: dup
    //   297: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   300: invokevirtual get : ()Ljava/lang/Object;
    //   303: checkcast net/minecraft/world/effect/MobEffect
    //   306: aload_1
    //   307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   310: ldc 'COOLDOWN_TICKS'
    //   312: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   315: d2i
    //   316: iconst_0
    //   317: iconst_0
    //   318: iconst_0
    //   319: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   322: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   325: pop
    //   326: aload_1
    //   327: instanceof net/minecraft/world/entity/LivingEntity
    //   330: ifeq -> 371
    //   333: aload_1
    //   334: checkcast net/minecraft/world/entity/LivingEntity
    //   337: astore #18
    //   339: aload #18
    //   341: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   344: invokevirtual m_5776_ : ()Z
    //   347: ifne -> 371
    //   350: aload #18
    //   352: new net/minecraft/world/effect/MobEffectInstance
    //   355: dup
    //   356: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   359: bipush #10
    //   361: iconst_5
    //   362: iconst_0
    //   363: iconst_0
    //   364: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   367: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   370: pop
    //   371: aload_1
    //   372: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   375: ldc 'cnt6'
    //   377: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   380: ldc2_w 5.0
    //   383: dcmpl
    //   384: iflt -> 396
    //   387: aload_0
    //   388: aload_1
    //   389: dconst_1
    //   390: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   393: goto -> 556
    //   396: aload_1
    //   397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   400: ldc 'cnt6'
    //   402: aload_1
    //   403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   406: ldc 'cnt6'
    //   408: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   411: ldc2_w 0.1
    //   414: dadd
    //   415: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   418: aload_1
    //   419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   422: ldc 'cnt6'
    //   424: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   427: ldc2_w 5.0
    //   430: dcmpl
    //   431: iflt -> 550
    //   434: aload_1
    //   435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   438: ldc 'cnt6'
    //   440: ldc2_w 5.0
    //   443: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   446: aload_0
    //   447: instanceof net/minecraft/world/level/Level
    //   450: ifeq -> 547
    //   453: aload_0
    //   454: checkcast net/minecraft/world/level/Level
    //   457: astore #18
    //   459: aload #18
    //   461: invokevirtual m_5776_ : ()Z
    //   464: ifne -> 510
    //   467: aload #18
    //   469: aconst_null
    //   470: dload #8
    //   472: dload #10
    //   474: dload #12
    //   476: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   479: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   482: new net/minecraft/resources/ResourceLocation
    //   485: dup
    //   486: ldc 'entity.generic.explode'
    //   488: invokespecial <init> : (Ljava/lang/String;)V
    //   491: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   496: checkcast net/minecraft/sounds/SoundEvent
    //   499: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   502: fconst_1
    //   503: fconst_1
    //   504: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   507: goto -> 547
    //   510: aload #18
    //   512: dload #8
    //   514: dload #10
    //   516: dload #12
    //   518: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   521: new net/minecraft/resources/ResourceLocation
    //   524: dup
    //   525: ldc 'entity.generic.explode'
    //   527: invokespecial <init> : (Ljava/lang/String;)V
    //   530: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   535: checkcast net/minecraft/sounds/SoundEvent
    //   538: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   541: fconst_1
    //   542: fconst_1
    //   543: iconst_0
    //   544: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   547: goto -> 556
    //   550: aload_0
    //   551: aload_1
    //   552: dconst_0
    //   553: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   556: aload_1
    //   557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   560: ldc 'cnt1'
    //   562: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   565: ldc2_w 29.0
    //   568: dcmpl
    //   569: ifle -> 752
    //   572: aload_3
    //   573: instanceof net/minecraft/world/entity/LivingEntity
    //   576: ifeq -> 691
    //   579: aload_1
    //   580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   583: ldc 'PRESS_Z'
    //   585: iconst_0
    //   586: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   589: aload_0
    //   590: aload_1
    //   591: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   594: ldc2_w 8.0
    //   597: dcmpl
    //   598: ifle -> 665
    //   601: aload_3
    //   602: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   605: ldc 'skill'
    //   607: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   610: dconst_0
    //   611: dcmpl
    //   612: ifeq -> 655
    //   615: aload_3
    //   616: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   619: ldc 'skill'
    //   621: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   624: dconst_0
    //   625: dcmpl
    //   626: ifeq -> 641
    //   629: aload_3
    //   630: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   633: ldc 'attack'
    //   635: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   638: ifne -> 655
    //   641: aload_3
    //   642: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   645: ldc 'Damage'
    //   647: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   650: dconst_0
    //   651: dcmpl
    //   652: ifne -> 665
    //   655: aload_1
    //   656: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   659: ldc 'PRESS_Z'
    //   661: iconst_1
    //   662: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   665: aload_1
    //   666: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   669: ldc 'cnt6'
    //   671: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   674: ldc2_w 5.0
    //   677: dcmpl
    //   678: iflt -> 691
    //   681: aload_1
    //   682: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   685: ldc 'PRESS_Z'
    //   687: iconst_0
    //   688: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   691: aload_1
    //   692: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   695: ldc 'PRESS_Z'
    //   697: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   700: ifeq -> 774
    //   703: aload_1
    //   704: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   707: ldc 'cnt1'
    //   709: aload_1
    //   710: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   713: ldc 'cnt1'
    //   715: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   718: ldc2_w 29.0
    //   721: invokestatic min : (DD)D
    //   724: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   727: aload_1
    //   728: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   731: ldc 'cnt2'
    //   733: aload_1
    //   734: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   737: ldc 'cnt2'
    //   739: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   742: dconst_0
    //   743: invokestatic min : (DD)D
    //   746: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   749: goto -> 774
    //   752: aload_1
    //   753: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   756: ldc 'cnt2'
    //   758: aload_1
    //   759: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   762: ldc 'cnt2'
    //   764: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   767: dconst_0
    //   768: invokestatic min : (DD)D
    //   771: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   774: aload_1
    //   775: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   778: ldc 'cnt2'
    //   780: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   783: dconst_0
    //   784: dcmpl
    //   785: ifle -> 2483
    //   788: aload_1
    //   789: instanceof net/minecraft/world/entity/LivingEntity
    //   792: ifeq -> 833
    //   795: aload_1
    //   796: checkcast net/minecraft/world/entity/LivingEntity
    //   799: astore #18
    //   801: aload #18
    //   803: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   806: invokevirtual m_5776_ : ()Z
    //   809: ifne -> 833
    //   812: aload #18
    //   814: new net/minecraft/world/effect/MobEffectInstance
    //   817: dup
    //   818: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   821: iconst_5
    //   822: bipush #9
    //   824: iconst_0
    //   825: iconst_0
    //   826: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   829: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   832: pop
    //   833: aload_1
    //   834: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   837: ldc 'cnt3'
    //   839: aload_1
    //   840: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   843: ldc 'cnt3'
    //   845: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   848: dconst_1
    //   849: dadd
    //   850: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   853: aload_1
    //   854: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   857: ldc 'cnt3'
    //   859: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   862: dconst_1
    //   863: dcmpl
    //   864: ifne -> 2457
    //   867: aload_1
    //   868: instanceof net/minecraft/world/entity/LivingEntity
    //   871: ifeq -> 889
    //   874: aload_1
    //   875: checkcast net/minecraft/world/entity/LivingEntity
    //   878: astore #18
    //   880: aload #18
    //   882: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   885: iconst_1
    //   886: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   889: aload_1
    //   890: instanceof net/mcreator/jujutsucraft/entity/JogoEntity
    //   893: ifeq -> 903
    //   896: aload_1
    //   897: ldc_w 'animation2'
    //   900: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   903: ldc2_w 6.0
    //   906: dstore #16
    //   908: iconst_0
    //   909: istore #18
    //   911: iload #18
    //   913: iconst_5
    //   914: if_icmpge -> 1247
    //   917: aload_1
    //   918: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   921: new net/minecraft/world/level/ClipContext
    //   924: dup
    //   925: aload_1
    //   926: fconst_1
    //   927: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   930: aload_1
    //   931: fconst_1
    //   932: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   935: aload_1
    //   936: fconst_1
    //   937: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   940: dload #16
    //   942: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   945: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   948: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   951: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   954: aload_1
    //   955: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   958: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   961: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   964: invokevirtual m_123341_ : ()I
    //   967: i2d
    //   968: dstore #8
    //   970: aload_1
    //   971: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   974: new net/minecraft/world/level/ClipContext
    //   977: dup
    //   978: aload_1
    //   979: fconst_1
    //   980: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   983: aload_1
    //   984: fconst_1
    //   985: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   988: aload_1
    //   989: fconst_1
    //   990: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   993: dload #16
    //   995: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   998: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1001: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1004: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1007: aload_1
    //   1008: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1011: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1014: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1017: invokevirtual m_123342_ : ()I
    //   1020: i2d
    //   1021: dstore #10
    //   1023: aload_1
    //   1024: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1027: new net/minecraft/world/level/ClipContext
    //   1030: dup
    //   1031: aload_1
    //   1032: fconst_1
    //   1033: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1036: aload_1
    //   1037: fconst_1
    //   1038: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1041: aload_1
    //   1042: fconst_1
    //   1043: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1046: dload #16
    //   1048: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1051: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1054: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1057: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1060: aload_1
    //   1061: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1064: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1067: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1070: invokevirtual m_123343_ : ()I
    //   1073: i2d
    //   1074: dstore #12
    //   1076: new net/minecraft/world/phys/Vec3
    //   1079: dup
    //   1080: dload #8
    //   1082: dload #10
    //   1084: dload #12
    //   1086: invokespecial <init> : (DDD)V
    //   1089: astore #19
    //   1091: aload_0
    //   1092: ldc net/minecraft/world/entity/Entity
    //   1094: new net/minecraft/world/phys/AABB
    //   1097: dup
    //   1098: aload #19
    //   1100: aload #19
    //   1102: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1105: ldc2_w 6.0
    //   1108: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1111: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1116: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1121: astore #20
    //   1123: aload #20
    //   1125: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1130: astore #21
    //   1132: aload #21
    //   1134: invokeinterface hasNext : ()Z
    //   1139: ifeq -> 1226
    //   1142: aload #21
    //   1144: invokeinterface next : ()Ljava/lang/Object;
    //   1149: checkcast net/minecraft/world/entity/Entity
    //   1152: astore #22
    //   1154: aload_1
    //   1155: aload #22
    //   1157: if_acmpeq -> 1223
    //   1160: aload_0
    //   1161: aload_1
    //   1162: aload #22
    //   1164: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1167: ifeq -> 1223
    //   1170: aload #22
    //   1172: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1175: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1178: new net/minecraft/resources/ResourceLocation
    //   1181: dup
    //   1182: ldc_w 'forge:ranged_ammo'
    //   1185: invokespecial <init> : (Ljava/lang/String;)V
    //   1188: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1191: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1194: ifne -> 1223
    //   1197: iconst_1
    //   1198: istore_2
    //   1199: aload #22
    //   1201: invokevirtual m_20185_ : ()D
    //   1204: dstore #8
    //   1206: aload #22
    //   1208: invokevirtual m_20186_ : ()D
    //   1211: dstore #10
    //   1213: aload #22
    //   1215: invokevirtual m_20189_ : ()D
    //   1218: dstore #12
    //   1220: goto -> 1226
    //   1223: goto -> 1132
    //   1226: iload_2
    //   1227: ifeq -> 1233
    //   1230: goto -> 1247
    //   1233: dload #16
    //   1235: ldc2_w 6.0
    //   1238: dadd
    //   1239: dstore #16
    //   1241: iinc #18, 1
    //   1244: goto -> 911
    //   1247: aload_0
    //   1248: dload #8
    //   1250: dload #10
    //   1252: dload #12
    //   1254: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1257: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1262: invokevirtual m_60815_ : ()Z
    //   1265: ifne -> 1302
    //   1268: aload_0
    //   1269: dload #8
    //   1271: dload #10
    //   1273: dload #12
    //   1275: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1278: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1283: new net/minecraft/resources/ResourceLocation
    //   1286: dup
    //   1287: ldc_w 'jujutsucraft:barrier'
    //   1290: invokespecial <init> : (Ljava/lang/String;)V
    //   1293: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1296: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1299: ifeq -> 1380
    //   1302: iconst_0
    //   1303: istore #18
    //   1305: iload #18
    //   1307: sipush #255
    //   1310: if_icmpge -> 1380
    //   1313: aload_0
    //   1314: dload #8
    //   1316: dload #10
    //   1318: dload #12
    //   1320: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1323: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1328: invokevirtual m_60815_ : ()Z
    //   1331: ifne -> 1368
    //   1334: aload_0
    //   1335: dload #8
    //   1337: dload #10
    //   1339: dload #12
    //   1341: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1344: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1349: new net/minecraft/resources/ResourceLocation
    //   1352: dup
    //   1353: ldc_w 'jujutsucraft:barrier'
    //   1356: invokespecial <init> : (Ljava/lang/String;)V
    //   1359: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1362: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1365: ifeq -> 1380
    //   1368: dload #10
    //   1370: dconst_1
    //   1371: dadd
    //   1372: dstore #10
    //   1374: iinc #18, 1
    //   1377: goto -> 1305
    //   1380: iconst_0
    //   1381: istore #18
    //   1383: iload #18
    //   1385: sipush #255
    //   1388: if_icmpge -> 1485
    //   1391: aload_0
    //   1392: dload #8
    //   1394: dload #10
    //   1396: dload #12
    //   1398: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1401: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1406: invokevirtual m_60815_ : ()Z
    //   1409: ifne -> 1446
    //   1412: aload_0
    //   1413: dload #8
    //   1415: dload #10
    //   1417: dload #12
    //   1419: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1422: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1427: new net/minecraft/resources/ResourceLocation
    //   1430: dup
    //   1431: ldc_w 'jujutsucraft:barrier'
    //   1434: invokespecial <init> : (Ljava/lang/String;)V
    //   1437: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1440: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1443: ifeq -> 1473
    //   1446: dload #10
    //   1448: ldc2_w 12.0
    //   1451: dconst_1
    //   1452: aload_1
    //   1453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1456: ldc 'cnt6'
    //   1458: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1461: ldc2_w 0.05
    //   1464: dmul
    //   1465: dadd
    //   1466: dmul
    //   1467: dsub
    //   1468: dstore #10
    //   1470: goto -> 1485
    //   1473: dload #10
    //   1475: dconst_1
    //   1476: dsub
    //   1477: dstore #10
    //   1479: iinc #18, 1
    //   1482: goto -> 1383
    //   1485: aload_1
    //   1486: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1489: ldc_w 'x_pos'
    //   1492: dload #8
    //   1494: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1497: aload_1
    //   1498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1501: ldc_w 'y_pos'
    //   1504: dload #10
    //   1506: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1509: aload_1
    //   1510: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1513: ldc_w 'z_pos'
    //   1516: dload #12
    //   1518: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1521: aload_1
    //   1522: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1525: ldc_w 'x_pos'
    //   1528: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1531: dstore #8
    //   1533: aload_1
    //   1534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1537: ldc_w 'y_pos'
    //   1540: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1543: dstore #10
    //   1545: aload_1
    //   1546: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1549: ldc_w 'z_pos'
    //   1552: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1555: dstore #12
    //   1557: aload_0
    //   1558: instanceof net/minecraft/world/level/Level
    //   1561: ifeq -> 1668
    //   1564: aload_0
    //   1565: checkcast net/minecraft/world/level/Level
    //   1568: astore #18
    //   1570: aload #18
    //   1572: invokevirtual m_5776_ : ()Z
    //   1575: ifne -> 1626
    //   1578: aload #18
    //   1580: aconst_null
    //   1581: dload #8
    //   1583: dload #10
    //   1585: dload #12
    //   1587: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1590: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1593: new net/minecraft/resources/ResourceLocation
    //   1596: dup
    //   1597: ldc_w 'block.stone.break'
    //   1600: invokespecial <init> : (Ljava/lang/String;)V
    //   1603: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1608: checkcast net/minecraft/sounds/SoundEvent
    //   1611: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1614: ldc_w 4.0
    //   1617: ldc_w 0.5
    //   1620: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1623: goto -> 1668
    //   1626: aload #18
    //   1628: dload #8
    //   1630: dload #10
    //   1632: dload #12
    //   1634: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1637: new net/minecraft/resources/ResourceLocation
    //   1640: dup
    //   1641: ldc_w 'block.stone.break'
    //   1644: invokespecial <init> : (Ljava/lang/String;)V
    //   1647: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1652: checkcast net/minecraft/sounds/SoundEvent
    //   1655: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1658: ldc_w 4.0
    //   1661: ldc_w 0.5
    //   1664: iconst_0
    //   1665: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1668: aload_0
    //   1669: instanceof net/minecraft/world/level/Level
    //   1672: ifeq -> 1779
    //   1675: aload_0
    //   1676: checkcast net/minecraft/world/level/Level
    //   1679: astore #18
    //   1681: aload #18
    //   1683: invokevirtual m_5776_ : ()Z
    //   1686: ifne -> 1737
    //   1689: aload #18
    //   1691: aconst_null
    //   1692: dload #8
    //   1694: dload #10
    //   1696: dload #12
    //   1698: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1701: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1704: new net/minecraft/resources/ResourceLocation
    //   1707: dup
    //   1708: ldc_w 'jujutsucraft:stone_crash'
    //   1711: invokespecial <init> : (Ljava/lang/String;)V
    //   1714: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1719: checkcast net/minecraft/sounds/SoundEvent
    //   1722: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1725: ldc_w 4.0
    //   1728: ldc_w 0.5
    //   1731: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1734: goto -> 1779
    //   1737: aload #18
    //   1739: dload #8
    //   1741: dload #10
    //   1743: dload #12
    //   1745: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1748: new net/minecraft/resources/ResourceLocation
    //   1751: dup
    //   1752: ldc_w 'jujutsucraft:stone_crash'
    //   1755: invokespecial <init> : (Ljava/lang/String;)V
    //   1758: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1763: checkcast net/minecraft/sounds/SoundEvent
    //   1766: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1769: ldc_w 4.0
    //   1772: ldc_w 0.5
    //   1775: iconst_0
    //   1776: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1779: aload_0
    //   1780: instanceof net/minecraft/server/level/ServerLevel
    //   1783: ifeq -> 1827
    //   1786: aload_0
    //   1787: checkcast net/minecraft/server/level/ServerLevel
    //   1790: astore #18
    //   1792: aload #18
    //   1794: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BIG_SMOKE : Lnet/minecraftforge/registries/RegistryObject;
    //   1797: invokevirtual get : ()Ljava/lang/Object;
    //   1800: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1803: dload #8
    //   1805: dload #10
    //   1807: dload #12
    //   1809: bipush #10
    //   1811: ldc2_w 3.0
    //   1814: ldc2_w 0.5
    //   1817: ldc2_w 3.0
    //   1820: ldc2_w 0.5
    //   1823: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1826: pop
    //   1827: aload_0
    //   1828: instanceof net/minecraft/server/level/ServerLevel
    //   1831: ifeq -> 2457
    //   1834: aload_0
    //   1835: checkcast net/minecraft/server/level/ServerLevel
    //   1838: astore #18
    //   1840: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_HAND : Lnet/minecraftforge/registries/RegistryObject;
    //   1843: invokevirtual get : ()Ljava/lang/Object;
    //   1846: checkcast net/minecraft/world/entity/EntityType
    //   1849: aload #18
    //   1851: aconst_null
    //   1852: aconst_null
    //   1853: dload #8
    //   1855: dload #10
    //   1857: dload #12
    //   1859: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1862: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1865: iconst_0
    //   1866: iconst_0
    //   1867: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1870: astore #19
    //   1872: aload #19
    //   1874: ifnull -> 2457
    //   1877: aload #19
    //   1879: aload_0
    //   1880: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1885: invokeinterface m_188501_ : ()F
    //   1890: ldc_w 360.0
    //   1893: fmul
    //   1894: invokevirtual m_146922_ : (F)V
    //   1897: aload_1
    //   1898: aload #19
    //   1900: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1903: aload #19
    //   1905: astore #20
    //   1907: aload #20
    //   1909: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1912: invokevirtual m_5776_ : ()Z
    //   1915: ifne -> 2010
    //   1918: aload #20
    //   1920: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1923: ifnull -> 2010
    //   1926: aload #20
    //   1928: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1931: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1934: new net/minecraft/commands/CommandSourceStack
    //   1937: dup
    //   1938: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1941: aload #20
    //   1943: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1946: aload #20
    //   1948: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1951: aload #20
    //   1953: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1956: instanceof net/minecraft/server/level/ServerLevel
    //   1959: ifeq -> 1973
    //   1962: aload #20
    //   1964: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1967: checkcast net/minecraft/server/level/ServerLevel
    //   1970: goto -> 1974
    //   1973: aconst_null
    //   1974: iconst_4
    //   1975: aload #20
    //   1977: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1980: invokeinterface getString : ()Ljava/lang/String;
    //   1985: aload #20
    //   1987: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1990: aload #20
    //   1992: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1995: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1998: aload #20
    //   2000: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2003: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2006: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2009: pop
    //   2010: aload #19
    //   2012: astore #20
    //   2014: aload #20
    //   2016: aload_1
    //   2017: invokevirtual m_146908_ : ()F
    //   2020: invokevirtual m_146922_ : (F)V
    //   2023: aload #20
    //   2025: ldc_w -90.0
    //   2028: invokevirtual m_146926_ : (F)V
    //   2031: aload #20
    //   2033: aload #20
    //   2035: invokevirtual m_146908_ : ()F
    //   2038: invokevirtual m_5618_ : (F)V
    //   2041: aload #20
    //   2043: aload #20
    //   2045: invokevirtual m_146908_ : ()F
    //   2048: invokevirtual m_5616_ : (F)V
    //   2051: aload #20
    //   2053: aload #20
    //   2055: invokevirtual m_146908_ : ()F
    //   2058: putfield f_19859_ : F
    //   2061: aload #20
    //   2063: aload #20
    //   2065: invokevirtual m_146909_ : ()F
    //   2068: putfield f_19860_ : F
    //   2071: aload #20
    //   2073: instanceof net/minecraft/world/entity/LivingEntity
    //   2076: ifeq -> 2106
    //   2079: aload #20
    //   2081: checkcast net/minecraft/world/entity/LivingEntity
    //   2084: astore #21
    //   2086: aload #21
    //   2088: aload #21
    //   2090: invokevirtual m_146908_ : ()F
    //   2093: putfield f_20884_ : F
    //   2096: aload #21
    //   2098: aload #21
    //   2100: invokevirtual m_146908_ : ()F
    //   2103: putfield f_20886_ : F
    //   2106: aload #19
    //   2108: instanceof net/minecraft/world/entity/LivingEntity
    //   2111: ifeq -> 2149
    //   2114: aload #19
    //   2116: checkcast net/minecraft/world/entity/LivingEntity
    //   2119: astore #20
    //   2121: aload #20
    //   2123: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2126: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2129: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2132: ifeq -> 2149
    //   2135: aload #20
    //   2137: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2140: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2143: invokevirtual m_22115_ : ()D
    //   2146: goto -> 2150
    //   2149: dconst_0
    //   2150: ldc2_w 5.0
    //   2153: dmul
    //   2154: dstore #6
    //   2156: aload #19
    //   2158: instanceof net/minecraft/world/entity/LivingEntity
    //   2161: ifeq -> 2198
    //   2164: aload #19
    //   2166: checkcast net/minecraft/world/entity/LivingEntity
    //   2169: astore #20
    //   2171: aload #20
    //   2173: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2176: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2179: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2182: ifeq -> 2198
    //   2185: aload #20
    //   2187: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2190: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2193: dload #6
    //   2195: invokevirtual m_22100_ : (D)V
    //   2198: aload #19
    //   2200: instanceof net/minecraft/world/entity/LivingEntity
    //   2203: ifeq -> 2221
    //   2206: aload #19
    //   2208: checkcast net/minecraft/world/entity/LivingEntity
    //   2211: astore #20
    //   2213: aload #20
    //   2215: dload #6
    //   2217: d2f
    //   2218: invokevirtual m_21153_ : (F)V
    //   2221: aload #19
    //   2223: instanceof net/minecraft/world/entity/LivingEntity
    //   2226: ifeq -> 2292
    //   2229: aload #19
    //   2231: checkcast net/minecraft/world/entity/LivingEntity
    //   2234: astore #20
    //   2236: aload #20
    //   2238: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2241: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2244: invokevirtual get : ()Ljava/lang/Object;
    //   2247: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2250: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2253: ifeq -> 2292
    //   2256: aload #20
    //   2258: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2261: invokevirtual get : ()Ljava/lang/Object;
    //   2264: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2267: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2270: ldc2_w 1.25
    //   2273: dconst_1
    //   2274: aload_1
    //   2275: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2278: ldc 'cnt6'
    //   2280: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2283: ldc2_w 0.05
    //   2286: dmul
    //   2287: dadd
    //   2288: dmul
    //   2289: invokevirtual m_22100_ : (D)V
    //   2292: aload #19
    //   2294: instanceof net/minecraft/world/entity/LivingEntity
    //   2297: ifeq -> 2378
    //   2300: aload #19
    //   2302: checkcast net/minecraft/world/entity/LivingEntity
    //   2305: astore #20
    //   2307: aload #20
    //   2309: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2312: invokevirtual m_5776_ : ()Z
    //   2315: ifne -> 2378
    //   2318: aload #20
    //   2320: new net/minecraft/world/effect/MobEffectInstance
    //   2323: dup
    //   2324: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2327: ldc_w 2147483647
    //   2330: aload_1
    //   2331: instanceof net/minecraft/world/entity/LivingEntity
    //   2334: ifeq -> 2368
    //   2337: aload_1
    //   2338: checkcast net/minecraft/world/entity/LivingEntity
    //   2341: astore #21
    //   2343: aload #21
    //   2345: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2348: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2351: ifeq -> 2368
    //   2354: aload #21
    //   2356: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2359: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2362: invokevirtual m_19564_ : ()I
    //   2365: goto -> 2369
    //   2368: iconst_0
    //   2369: iconst_0
    //   2370: iconst_0
    //   2371: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2374: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2377: pop
    //   2378: aload #19
    //   2380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2383: ldc 'cnt6'
    //   2385: ldc2_w 5.0
    //   2388: aload_1
    //   2389: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2392: ldc 'cnt6'
    //   2394: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2397: dadd
    //   2398: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2401: aload #19
    //   2403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2406: ldc_w 'x_power'
    //   2409: dconst_0
    //   2410: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2413: aload #19
    //   2415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2418: ldc_w 'y_power'
    //   2421: dconst_1
    //   2422: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2425: aload #19
    //   2427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2430: ldc_w 'z_power'
    //   2433: dconst_0
    //   2434: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2437: aload #19
    //   2439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2442: ldc_w 'move'
    //   2445: dconst_0
    //   2446: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2449: aload #18
    //   2451: aload #19
    //   2453: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2456: pop
    //   2457: aload_1
    //   2458: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2461: ldc 'cnt3'
    //   2463: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2466: ldc2_w 30.0
    //   2469: dcmpl
    //   2470: ifle -> 2483
    //   2473: aload_1
    //   2474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2477: ldc 'skill'
    //   2479: dconst_0
    //   2480: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2483: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #40	-> 0
    //   #41	-> 4
    //   #42	-> 5
    //   #43	-> 7
    //   #44	-> 9
    //   #45	-> 12
    //   #46	-> 15
    //   #47	-> 18
    //   #48	-> 21
    //   #49	-> 24
    //   #50	-> 27
    //   #51	-> 30
    //   #52	-> 50
    //   #53	-> 70
    //   #54	-> 93
    //   #55	-> 100
    //   #57	-> 136
    //   #58	-> 152
    //   #59	-> 165
    //   #60	-> 175
    //   #61	-> 203
    //   #62	-> 239
    //   #63	-> 267
    //   #64	-> 291
    //   #65	-> 326
    //   #66	-> 350
    //   #67	-> 371
    //   #68	-> 387
    //   #70	-> 396
    //   #71	-> 418
    //   #72	-> 434
    //   #73	-> 446
    //   #74	-> 459
    //   #75	-> 467
    //   #77	-> 510
    //   #81	-> 550
    //   #84	-> 556
    //   #85	-> 572
    //   #86	-> 579
    //   #87	-> 589
    //   #88	-> 601
    //   #89	-> 655
    //   #92	-> 665
    //   #93	-> 681
    //   #96	-> 691
    //   #97	-> 703
    //   #98	-> 727
    //   #101	-> 752
    //   #104	-> 774
    //   #105	-> 788
    //   #106	-> 812
    //   #107	-> 833
    //   #108	-> 853
    //   #109	-> 867
    //   #110	-> 880
    //   #111	-> 889
    //   #112	-> 896
    //   #114	-> 903
    //   #115	-> 908
    //   #116	-> 917
    //   #117	-> 970
    //   #118	-> 1023
    //   #120	-> 1076
    //   #121	-> 1091
    //   #122	-> 1123
    //   #123	-> 1154
    //   #124	-> 1160
    //   #125	-> 1197
    //   #126	-> 1199
    //   #127	-> 1206
    //   #128	-> 1213
    //   #129	-> 1220
    //   #132	-> 1223
    //   #134	-> 1226
    //   #135	-> 1230
    //   #137	-> 1233
    //   #115	-> 1241
    //   #139	-> 1247
    //   #140	-> 1302
    //   #141	-> 1313
    //   #142	-> 1368
    //   #140	-> 1374
    //   #148	-> 1380
    //   #149	-> 1391
    //   #150	-> 1446
    //   #151	-> 1470
    //   #153	-> 1473
    //   #148	-> 1479
    //   #155	-> 1485
    //   #156	-> 1497
    //   #157	-> 1509
    //   #158	-> 1521
    //   #159	-> 1533
    //   #160	-> 1545
    //   #161	-> 1557
    //   #162	-> 1570
    //   #163	-> 1578
    //   #165	-> 1626
    //   #168	-> 1668
    //   #169	-> 1681
    //   #170	-> 1689
    //   #172	-> 1737
    //   #175	-> 1779
    //   #176	-> 1792
    //   #177	-> 1827
    //   #178	-> 1840
    //   #179	-> 1872
    //   #180	-> 1877
    //   #181	-> 1897
    //   #183	-> 1903
    //   #184	-> 1907
    //   #185	-> 1926
    //   #186	-> 1977
    //   #185	-> 2006
    //   #190	-> 2010
    //   #191	-> 2014
    //   #192	-> 2023
    //   #193	-> 2031
    //   #194	-> 2041
    //   #195	-> 2051
    //   #196	-> 2061
    //   #197	-> 2071
    //   #198	-> 2086
    //   #199	-> 2096
    //   #202	-> 2106
    //   #203	-> 2156
    //   #204	-> 2185
    //   #205	-> 2198
    //   #206	-> 2213
    //   #207	-> 2221
    //   #208	-> 2256
    //   #209	-> 2292
    //   #210	-> 2318
    //   #211	-> 2330
    //   #210	-> 2374
    //   #212	-> 2378
    //   #213	-> 2401
    //   #214	-> 2413
    //   #215	-> 2425
    //   #216	-> 2437
    //   #217	-> 2449
    //   #221	-> 2457
    //   #222	-> 2473
    //   #225	-> 2483
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   83	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   280	46	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   339	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   459	88	18	_level	Lnet/minecraft/world/level/Level;
    //   801	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   880	9	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1154	69	22	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1091	135	19	_center	Lnet/minecraft/world/phys/Vec3;
    //   1123	103	20	_entfound	Ljava/util/List;
    //   911	336	18	index0	I
    //   1305	75	18	index1	I
    //   1383	102	18	index2	I
    //   1570	98	18	_level	Lnet/minecraft/world/level/Level;
    //   1681	98	18	_level	Lnet/minecraft/world/level/Level;
    //   1792	35	18	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1907	103	20	_ent	Lnet/minecraft/world/entity/Entity;
    //   2086	20	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2014	92	20	_ent	Lnet/minecraft/world/entity/Entity;
    //   2121	28	20	_livingEntity89	Lnet/minecraft/world/entity/LivingEntity;
    //   2171	27	20	_livingEntity91	Lnet/minecraft/world/entity/LivingEntity;
    //   2213	8	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2236	56	20	_livingEntity96	Lnet/minecraft/world/entity/LivingEntity;
    //   2343	25	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2307	71	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1872	585	19	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1840	617	18	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	2484	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2484	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2477	2	SUCCESS	Z
    //   9	2475	3	target	Lnet/minecraft/world/entity/Entity;
    //   12	2472	4	picth	D
    //   15	2469	6	HP	D
    //   18	2466	8	x_pos	D
    //   21	2463	10	y_pos	D
    //   24	2460	12	z_pos	D
    //   27	2457	14	yaw	D
    //   30	2454	16	dis	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1123	103	20	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ChojuroStoneHandProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */