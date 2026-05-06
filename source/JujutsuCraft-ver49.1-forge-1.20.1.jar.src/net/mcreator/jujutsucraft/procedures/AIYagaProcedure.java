package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.entity.Doll1Entity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIYagaProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: aload #7
    //   14: invokevirtual m_6084_ : ()Z
    //   17: ifeq -> 1189
    //   20: aload_0
    //   21: dload_1
    //   22: dload_3
    //   23: dload #5
    //   25: aload #7
    //   27: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   30: aload #7
    //   32: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   35: ldc 'flag_start'
    //   37: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   40: ifne -> 469
    //   43: aload #7
    //   45: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   48: ldc 'flag_start'
    //   50: iconst_1
    //   51: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   54: aload #7
    //   56: instanceof net/minecraft/world/entity/LivingEntity
    //   59: ifeq -> 78
    //   62: aload #7
    //   64: checkcast net/minecraft/world/entity/LivingEntity
    //   67: astore #12
    //   69: aload #12
    //   71: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   74: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   77: pop
    //   78: aload #7
    //   80: instanceof net/minecraft/world/entity/LivingEntity
    //   83: ifeq -> 125
    //   86: aload #7
    //   88: checkcast net/minecraft/world/entity/LivingEntity
    //   91: astore #12
    //   93: aload #12
    //   95: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   98: invokevirtual m_5776_ : ()Z
    //   101: ifne -> 125
    //   104: aload #12
    //   106: new net/minecraft/world/effect/MobEffectInstance
    //   109: dup
    //   110: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   113: ldc 2147483647
    //   115: iconst_3
    //   116: iconst_0
    //   117: iconst_0
    //   118: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   121: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   124: pop
    //   125: iconst_0
    //   126: istore #12
    //   128: iload #12
    //   130: iconst_5
    //   131: if_icmpge -> 469
    //   134: aload #7
    //   136: astore #13
    //   138: aload #13
    //   140: invokestatic random : ()D
    //   143: ldc2_w 720.0
    //   146: dmul
    //   147: d2f
    //   148: invokevirtual m_146922_ : (F)V
    //   151: aload #13
    //   153: fconst_0
    //   154: invokevirtual m_146926_ : (F)V
    //   157: aload #13
    //   159: aload #13
    //   161: invokevirtual m_146908_ : ()F
    //   164: invokevirtual m_5618_ : (F)V
    //   167: aload #13
    //   169: aload #13
    //   171: invokevirtual m_146908_ : ()F
    //   174: invokevirtual m_5616_ : (F)V
    //   177: aload #13
    //   179: aload #13
    //   181: invokevirtual m_146908_ : ()F
    //   184: putfield f_19859_ : F
    //   187: aload #13
    //   189: aload #13
    //   191: invokevirtual m_146909_ : ()F
    //   194: putfield f_19860_ : F
    //   197: aload #13
    //   199: instanceof net/minecraft/world/entity/LivingEntity
    //   202: ifeq -> 232
    //   205: aload #13
    //   207: checkcast net/minecraft/world/entity/LivingEntity
    //   210: astore #14
    //   212: aload #14
    //   214: aload #14
    //   216: invokevirtual m_146908_ : ()F
    //   219: putfield f_20884_ : F
    //   222: aload #14
    //   224: aload #14
    //   226: invokevirtual m_146908_ : ()F
    //   229: putfield f_20886_ : F
    //   232: aload_0
    //   233: aload #7
    //   235: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   238: new net/minecraft/world/level/ClipContext
    //   241: dup
    //   242: aload #7
    //   244: fconst_1
    //   245: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   248: aload #7
    //   250: fconst_1
    //   251: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   254: aload #7
    //   256: fconst_1
    //   257: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   260: ldc2_w 2.0
    //   263: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   266: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   269: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   272: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   275: aload #7
    //   277: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   280: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   283: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   286: invokevirtual m_123341_ : ()I
    //   289: i2d
    //   290: aload #7
    //   292: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   295: new net/minecraft/world/level/ClipContext
    //   298: dup
    //   299: aload #7
    //   301: fconst_1
    //   302: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   305: aload #7
    //   307: fconst_1
    //   308: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   311: aload #7
    //   313: fconst_1
    //   314: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   317: ldc2_w 2.0
    //   320: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   323: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   326: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   329: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   332: aload #7
    //   334: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   337: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   340: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   343: invokevirtual m_123342_ : ()I
    //   346: i2d
    //   347: aload #7
    //   349: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   352: new net/minecraft/world/level/ClipContext
    //   355: dup
    //   356: aload #7
    //   358: fconst_1
    //   359: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   362: aload #7
    //   364: fconst_1
    //   365: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   368: aload #7
    //   370: fconst_1
    //   371: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   374: ldc2_w 2.0
    //   377: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   380: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   383: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   386: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   389: aload #7
    //   391: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   394: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   397: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   400: invokevirtual m_123343_ : ()I
    //   403: i2d
    //   404: aload #7
    //   406: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   409: aload #7
    //   411: instanceof net/minecraft/world/entity/LivingEntity
    //   414: ifeq -> 463
    //   417: aload #7
    //   419: checkcast net/minecraft/world/entity/LivingEntity
    //   422: astore #13
    //   424: aload #13
    //   426: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   429: invokevirtual m_5776_ : ()Z
    //   432: ifne -> 463
    //   435: aload #13
    //   437: new net/minecraft/world/effect/MobEffectInstance
    //   440: dup
    //   441: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   444: invokevirtual get : ()Ljava/lang/Object;
    //   447: checkcast net/minecraft/world/effect/MobEffect
    //   450: dload #10
    //   452: d2i
    //   453: iconst_0
    //   454: iconst_0
    //   455: iconst_0
    //   456: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   459: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   462: pop
    //   463: iinc #12, 1
    //   466: goto -> 128
    //   469: aload #7
    //   471: instanceof net/minecraft/world/entity/LivingEntity
    //   474: ifeq -> 495
    //   477: aload #7
    //   479: checkcast net/minecraft/world/entity/LivingEntity
    //   482: astore #12
    //   484: aload #12
    //   486: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   489: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   492: ifne -> 543
    //   495: aload #7
    //   497: instanceof net/minecraft/world/entity/LivingEntity
    //   500: ifeq -> 543
    //   503: aload #7
    //   505: checkcast net/minecraft/world/entity/LivingEntity
    //   508: astore #13
    //   510: aload #13
    //   512: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   515: invokevirtual m_5776_ : ()Z
    //   518: ifne -> 543
    //   521: aload #13
    //   523: new net/minecraft/world/effect/MobEffectInstance
    //   526: dup
    //   527: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   530: ldc 2147483647
    //   532: bipush #10
    //   534: iconst_0
    //   535: iconst_0
    //   536: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   539: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   542: pop
    //   543: aload #7
    //   545: instanceof net/minecraft/world/entity/LivingEntity
    //   548: ifeq -> 569
    //   551: aload #7
    //   553: checkcast net/minecraft/world/entity/LivingEntity
    //   556: astore #12
    //   558: aload #12
    //   560: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   563: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   566: ifne -> 616
    //   569: aload #7
    //   571: instanceof net/minecraft/world/entity/LivingEntity
    //   574: ifeq -> 616
    //   577: aload #7
    //   579: checkcast net/minecraft/world/entity/LivingEntity
    //   582: astore #13
    //   584: aload #13
    //   586: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   589: invokevirtual m_5776_ : ()Z
    //   592: ifne -> 616
    //   595: aload #13
    //   597: new net/minecraft/world/effect/MobEffectInstance
    //   600: dup
    //   601: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   604: ldc 2147483647
    //   606: iconst_3
    //   607: iconst_0
    //   608: iconst_0
    //   609: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   612: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   615: pop
    //   616: aload #7
    //   618: instanceof net/minecraft/world/entity/Mob
    //   621: ifeq -> 639
    //   624: aload #7
    //   626: checkcast net/minecraft/world/entity/Mob
    //   629: astore #12
    //   631: aload #12
    //   633: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   636: goto -> 640
    //   639: aconst_null
    //   640: instanceof net/minecraft/world/entity/LivingEntity
    //   643: ifeq -> 1178
    //   646: aload #7
    //   648: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   651: ldc 'cnt_x'
    //   653: aload #7
    //   655: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   658: ldc 'cnt_x'
    //   660: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   663: dconst_1
    //   664: dadd
    //   665: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   668: aload #7
    //   670: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   673: ldc 'cnt_x'
    //   675: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   678: ldc2_w 10.0
    //   681: dcmpl
    //   682: ifle -> 1189
    //   685: aload #7
    //   687: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   690: ldc 'skill'
    //   692: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   695: dconst_0
    //   696: dcmpl
    //   697: ifne -> 1189
    //   700: aload_0
    //   701: ldc net/mcreator/jujutsucraft/entity/Doll1Entity
    //   703: new net/minecraft/world/phys/Vec3
    //   706: dup
    //   707: dload_1
    //   708: dload_3
    //   709: dload #5
    //   711: invokespecial <init> : (DDD)V
    //   714: ldc2_w 15.0
    //   717: ldc2_w 15.0
    //   720: ldc2_w 15.0
    //   723: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
    //   726: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   731: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   736: invokeinterface isEmpty : ()Z
    //   741: ifeq -> 982
    //   744: aload #7
    //   746: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   749: ifeq -> 982
    //   752: aload_0
    //   753: aload #7
    //   755: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   758: new net/minecraft/world/level/ClipContext
    //   761: dup
    //   762: aload #7
    //   764: fconst_1
    //   765: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   768: aload #7
    //   770: fconst_1
    //   771: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   774: aload #7
    //   776: fconst_1
    //   777: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   780: ldc2_w 3.0
    //   783: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   786: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   789: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   792: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   795: aload #7
    //   797: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   800: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   803: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   806: invokevirtual m_123341_ : ()I
    //   809: i2d
    //   810: aload #7
    //   812: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   815: new net/minecraft/world/level/ClipContext
    //   818: dup
    //   819: aload #7
    //   821: fconst_1
    //   822: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   825: aload #7
    //   827: fconst_1
    //   828: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   831: aload #7
    //   833: fconst_1
    //   834: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   837: ldc2_w 3.0
    //   840: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   843: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   846: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   849: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   852: aload #7
    //   854: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   857: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   860: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   863: invokevirtual m_123342_ : ()I
    //   866: i2d
    //   867: aload #7
    //   869: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   872: new net/minecraft/world/level/ClipContext
    //   875: dup
    //   876: aload #7
    //   878: fconst_1
    //   879: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   882: aload #7
    //   884: fconst_1
    //   885: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   888: aload #7
    //   890: fconst_1
    //   891: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   894: ldc2_w 3.0
    //   897: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   900: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   903: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   906: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   909: aload #7
    //   911: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   914: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   917: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   920: invokevirtual m_123343_ : ()I
    //   923: i2d
    //   924: aload #7
    //   926: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   929: aload #7
    //   931: instanceof net/minecraft/world/entity/LivingEntity
    //   934: ifeq -> 982
    //   937: aload #7
    //   939: checkcast net/minecraft/world/entity/LivingEntity
    //   942: astore #13
    //   944: aload #13
    //   946: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   949: invokevirtual m_5776_ : ()Z
    //   952: ifne -> 982
    //   955: aload #13
    //   957: new net/minecraft/world/effect/MobEffectInstance
    //   960: dup
    //   961: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   964: invokevirtual get : ()Ljava/lang/Object;
    //   967: checkcast net/minecraft/world/effect/MobEffect
    //   970: bipush #10
    //   972: iconst_0
    //   973: iconst_0
    //   974: iconst_0
    //   975: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   978: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   981: pop
    //   982: aload #7
    //   984: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   987: ldc 'cnt_x'
    //   989: dconst_0
    //   990: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   993: aload #7
    //   995: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   998: aload #7
    //   1000: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1003: ifeq -> 1169
    //   1006: invokestatic random : ()D
    //   1009: ldc2_w 0.7
    //   1012: dcmpg
    //   1013: ifge -> 1029
    //   1016: ldc2_w 6.0
    //   1019: dstore #8
    //   1021: ldc2_w 50.0
    //   1024: dstore #10
    //   1026: goto -> 1039
    //   1029: ldc2_w 10.0
    //   1032: dstore #8
    //   1034: ldc2_w 125.0
    //   1037: dstore #10
    //   1039: aload #7
    //   1041: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1044: ldc 'skill'
    //   1046: ldc2_w 3300.0
    //   1049: dload #8
    //   1051: dadd
    //   1052: invokestatic round : (D)J
    //   1055: l2d
    //   1056: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1059: aload #7
    //   1061: instanceof net/minecraft/world/entity/LivingEntity
    //   1064: ifeq -> 1113
    //   1067: aload #7
    //   1069: checkcast net/minecraft/world/entity/LivingEntity
    //   1072: astore #13
    //   1074: aload #13
    //   1076: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1079: invokevirtual m_5776_ : ()Z
    //   1082: ifne -> 1113
    //   1085: aload #13
    //   1087: new net/minecraft/world/effect/MobEffectInstance
    //   1090: dup
    //   1091: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1094: invokevirtual get : ()Ljava/lang/Object;
    //   1097: checkcast net/minecraft/world/effect/MobEffect
    //   1100: dload #10
    //   1102: d2i
    //   1103: iconst_0
    //   1104: iconst_0
    //   1105: iconst_0
    //   1106: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1109: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1112: pop
    //   1113: aload #7
    //   1115: instanceof net/minecraft/world/entity/LivingEntity
    //   1118: ifeq -> 1166
    //   1121: aload #7
    //   1123: checkcast net/minecraft/world/entity/LivingEntity
    //   1126: astore #13
    //   1128: aload #13
    //   1130: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1133: invokevirtual m_5776_ : ()Z
    //   1136: ifne -> 1166
    //   1139: aload #13
    //   1141: new net/minecraft/world/effect/MobEffectInstance
    //   1144: dup
    //   1145: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1148: invokevirtual get : ()Ljava/lang/Object;
    //   1151: checkcast net/minecraft/world/effect/MobEffect
    //   1154: ldc 2147483647
    //   1156: iconst_0
    //   1157: iconst_0
    //   1158: iconst_0
    //   1159: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1162: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1165: pop
    //   1166: goto -> 1189
    //   1169: aload_0
    //   1170: aload #7
    //   1172: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1175: goto -> 1189
    //   1178: aload #7
    //   1180: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1183: ldc 'cnt_x'
    //   1185: dconst_0
    //   1186: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1189: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 5
    //   #20	-> 6
    //   #21	-> 9
    //   #22	-> 12
    //   #23	-> 20
    //   #24	-> 30
    //   #25	-> 43
    //   #26	-> 54
    //   #27	-> 69
    //   #28	-> 78
    //   #29	-> 104
    //   #30	-> 125
    //   #32	-> 134
    //   #33	-> 138
    //   #34	-> 151
    //   #35	-> 157
    //   #36	-> 167
    //   #37	-> 177
    //   #38	-> 187
    //   #39	-> 197
    //   #40	-> 212
    //   #41	-> 222
    //   #44	-> 232
    //   #45	-> 235
    //   #46	-> 292
    //   #47	-> 349
    //   #44	-> 406
    //   #48	-> 409
    //   #49	-> 435
    //   #30	-> 463
    //   #52	-> 469
    //   #53	-> 495
    //   #54	-> 521
    //   #56	-> 543
    //   #57	-> 569
    //   #58	-> 595
    //   #60	-> 616
    //   #61	-> 646
    //   #62	-> 668
    //   #63	-> 700
    //   #64	-> 744
    //   #65	-> 752
    //   #66	-> 755
    //   #67	-> 812
    //   #68	-> 869
    //   #65	-> 926
    //   #70	-> 929
    //   #71	-> 955
    //   #74	-> 982
    //   #75	-> 993
    //   #76	-> 998
    //   #77	-> 1006
    //   #78	-> 1016
    //   #79	-> 1021
    //   #81	-> 1029
    //   #82	-> 1034
    //   #84	-> 1039
    //   #85	-> 1059
    //   #86	-> 1085
    //   #87	-> 1113
    //   #88	-> 1139
    //   #90	-> 1169
    //   #94	-> 1178
    //   #97	-> 1189
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   69	9	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   93	32	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   212	20	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   138	94	13	_ent	Lnet/minecraft/world/entity/Entity;
    //   424	39	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   128	341	12	index0	I
    //   484	11	12	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   510	33	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   558	11	12	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   584	32	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   631	8	12	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   944	38	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1074	39	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1128	38	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1190	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1190	1	x	D
    //   0	1190	3	y	D
    //   0	1190	5	z	D
    //   0	1190	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1181	8	rnd	D
    //   12	1178	10	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIYagaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */