package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class DeathSwarmProcedure {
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
    //   33: aload_1
    //   34: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   37: ldc 'cnt2'
    //   39: aload_1
    //   40: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   43: ldc 'cnt2'
    //   45: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   48: dconst_1
    //   49: dadd
    //   50: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   53: dconst_1
    //   54: aload_1
    //   55: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   58: ldc 'cnt6'
    //   60: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   63: ldc2_w 0.1
    //   66: dmul
    //   67: dadd
    //   68: dstore #19
    //   70: aload_1
    //   71: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   74: ldc 'cnt2'
    //   76: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   79: dconst_1
    //   80: dcmpg
    //   81: ifgt -> 542
    //   84: aload_1
    //   85: instanceof net/minecraft/world/entity/LivingEntity
    //   88: ifeq -> 143
    //   91: aload_1
    //   92: checkcast net/minecraft/world/entity/LivingEntity
    //   95: astore #21
    //   97: aload #21
    //   99: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   102: invokevirtual m_5776_ : ()Z
    //   105: ifne -> 143
    //   108: aload #21
    //   110: new net/minecraft/world/effect/MobEffectInstance
    //   113: dup
    //   114: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   117: invokevirtual get : ()Ljava/lang/Object;
    //   120: checkcast net/minecraft/world/effect/MobEffect
    //   123: aload_1
    //   124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   127: ldc 'COOLDOWN_TICKS'
    //   129: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   132: d2i
    //   133: iconst_0
    //   134: iconst_0
    //   135: iconst_0
    //   136: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   139: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   142: pop
    //   143: aload_1
    //   144: instanceof net/minecraft/world/entity/Mob
    //   147: ifeq -> 164
    //   150: aload_1
    //   151: checkcast net/minecraft/world/entity/Mob
    //   154: astore #21
    //   156: aload #21
    //   158: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   161: goto -> 165
    //   164: aconst_null
    //   165: instanceof net/minecraft/world/entity/LivingEntity
    //   168: ifeq -> 366
    //   171: aload_1
    //   172: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   175: ldc 'PRESS_Z'
    //   177: iconst_0
    //   178: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   181: aload_1
    //   182: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   185: ldc2_w 8.0
    //   188: dcmpl
    //   189: ifle -> 340
    //   192: aload_1
    //   193: instanceof net/minecraft/world/entity/Mob
    //   196: ifeq -> 213
    //   199: aload_1
    //   200: checkcast net/minecraft/world/entity/Mob
    //   203: astore #22
    //   205: aload #22
    //   207: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   210: goto -> 214
    //   213: aconst_null
    //   214: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   217: ldc 'skill'
    //   219: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   222: dconst_0
    //   223: dcmpl
    //   224: ifeq -> 330
    //   227: aload_1
    //   228: instanceof net/minecraft/world/entity/Mob
    //   231: ifeq -> 248
    //   234: aload_1
    //   235: checkcast net/minecraft/world/entity/Mob
    //   238: astore #23
    //   240: aload #23
    //   242: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   245: goto -> 249
    //   248: aconst_null
    //   249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   252: ldc 'skill'
    //   254: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   257: dconst_0
    //   258: dcmpl
    //   259: ifeq -> 295
    //   262: aload_1
    //   263: instanceof net/minecraft/world/entity/Mob
    //   266: ifeq -> 283
    //   269: aload_1
    //   270: checkcast net/minecraft/world/entity/Mob
    //   273: astore #24
    //   275: aload #24
    //   277: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   280: goto -> 284
    //   283: aconst_null
    //   284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   287: ldc 'attack'
    //   289: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   292: ifne -> 330
    //   295: aload_1
    //   296: instanceof net/minecraft/world/entity/Mob
    //   299: ifeq -> 316
    //   302: aload_1
    //   303: checkcast net/minecraft/world/entity/Mob
    //   306: astore #25
    //   308: aload #25
    //   310: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   313: goto -> 317
    //   316: aconst_null
    //   317: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   320: ldc 'Damage'
    //   322: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   325: dconst_0
    //   326: dcmpl
    //   327: ifne -> 340
    //   330: aload_1
    //   331: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   334: ldc 'PRESS_Z'
    //   336: iconst_1
    //   337: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   340: aload_1
    //   341: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   344: ldc 'cnt6'
    //   346: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   349: ldc2_w 5.0
    //   352: dcmpl
    //   353: iflt -> 366
    //   356: aload_1
    //   357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   360: ldc 'PRESS_Z'
    //   362: iconst_0
    //   363: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   366: aload_1
    //   367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   370: ldc 'PRESS_Z'
    //   372: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   375: ifeq -> 511
    //   378: aload_1
    //   379: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   382: ldc 'cnt2'
    //   384: aload_1
    //   385: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   388: ldc 'cnt2'
    //   390: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   393: dconst_0
    //   394: invokestatic min : (DD)D
    //   397: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   400: aload_1
    //   401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   404: ldc 'cnt6'
    //   406: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   409: ldc2_w 5.0
    //   412: dcmpg
    //   413: ifge -> 511
    //   416: aload_1
    //   417: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   420: ldc 'cnt6'
    //   422: aload_1
    //   423: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   426: ldc 'cnt6'
    //   428: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   431: ldc2_w 0.1
    //   434: dadd
    //   435: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   438: aload_1
    //   439: ldc2_w -1.0
    //   442: invokestatic execute : (Lnet/minecraft/world/entity/Entity;D)V
    //   445: aload_1
    //   446: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   449: ldc 'cnt6'
    //   451: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   454: ldc2_w 5.0
    //   457: dcmpl
    //   458: iflt -> 511
    //   461: aload_1
    //   462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   465: ldc 'cnt6'
    //   467: ldc2_w 5.0
    //   470: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   473: aload_0
    //   474: instanceof net/minecraft/world/level/Level
    //   477: ifeq -> 511
    //   480: aload_0
    //   481: checkcast net/minecraft/world/level/Level
    //   484: astore #21
    //   486: aload #21
    //   488: invokevirtual m_5776_ : ()Z
    //   491: ifne -> 511
    //   494: aload #21
    //   496: aconst_null
    //   497: dload #7
    //   499: dload #11
    //   501: dload #13
    //   503: fconst_0
    //   504: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   507: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   510: pop
    //   511: aload_1
    //   512: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   515: ldc 'cnt6'
    //   517: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   520: ldc2_w 5.0
    //   523: dcmpl
    //   524: iflt -> 536
    //   527: aload_0
    //   528: aload_1
    //   529: dconst_1
    //   530: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   533: goto -> 542
    //   536: aload_0
    //   537: aload_1
    //   538: dconst_0
    //   539: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   542: aload_1
    //   543: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   546: ldc 'cnt2'
    //   548: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   551: dconst_1
    //   552: dcmpl
    //   553: iflt -> 1949
    //   556: aload_1
    //   557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   560: ldc 'cnt1'
    //   562: aload_1
    //   563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   566: ldc 'cnt1'
    //   568: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   571: dconst_1
    //   572: dadd
    //   573: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   576: aload_1
    //   577: instanceof net/minecraft/world/entity/LivingEntity
    //   580: ifeq -> 621
    //   583: aload_1
    //   584: checkcast net/minecraft/world/entity/LivingEntity
    //   587: astore #21
    //   589: aload #21
    //   591: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   594: invokevirtual m_5776_ : ()Z
    //   597: ifne -> 621
    //   600: aload #21
    //   602: new net/minecraft/world/effect/MobEffectInstance
    //   605: dup
    //   606: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   609: iconst_2
    //   610: bipush #9
    //   612: iconst_0
    //   613: iconst_0
    //   614: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   617: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   620: pop
    //   621: aload_1
    //   622: instanceof net/minecraft/world/entity/LivingEntity
    //   625: ifeq -> 674
    //   628: aload_1
    //   629: checkcast net/minecraft/world/entity/LivingEntity
    //   632: astore #21
    //   634: aload #21
    //   636: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   639: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   642: invokevirtual get : ()Ljava/lang/Object;
    //   645: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   648: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   651: ifeq -> 674
    //   654: aload #21
    //   656: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   659: invokevirtual get : ()Ljava/lang/Object;
    //   662: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   665: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   668: ldc2_w -4.0
    //   671: invokevirtual m_22100_ : (D)V
    //   674: aload_0
    //   675: aload_1
    //   676: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   679: aload_1
    //   680: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   683: ldc 'cnt1'
    //   685: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   688: ldc2_w 15.0
    //   691: dload #19
    //   693: dmul
    //   694: dcmpg
    //   695: ifge -> 1916
    //   698: aload_1
    //   699: invokevirtual m_146908_ : ()F
    //   702: f2d
    //   703: dstore #15
    //   705: aload_1
    //   706: invokevirtual m_146909_ : ()F
    //   709: f2d
    //   710: dstore #9
    //   712: aload_1
    //   713: astore #21
    //   715: aload #21
    //   717: dload #15
    //   719: invokestatic random : ()D
    //   722: ldc2_w 0.5
    //   725: dsub
    //   726: ldc2_w 120.0
    //   729: dmul
    //   730: dadd
    //   731: d2f
    //   732: invokevirtual m_146922_ : (F)V
    //   735: aload #21
    //   737: fconst_0
    //   738: invokevirtual m_146926_ : (F)V
    //   741: aload #21
    //   743: aload #21
    //   745: invokevirtual m_146908_ : ()F
    //   748: invokevirtual m_5618_ : (F)V
    //   751: aload #21
    //   753: aload #21
    //   755: invokevirtual m_146908_ : ()F
    //   758: invokevirtual m_5616_ : (F)V
    //   761: aload #21
    //   763: aload #21
    //   765: invokevirtual m_146908_ : ()F
    //   768: putfield f_19859_ : F
    //   771: aload #21
    //   773: aload #21
    //   775: invokevirtual m_146909_ : ()F
    //   778: putfield f_19860_ : F
    //   781: aload #21
    //   783: instanceof net/minecraft/world/entity/LivingEntity
    //   786: ifeq -> 816
    //   789: aload #21
    //   791: checkcast net/minecraft/world/entity/LivingEntity
    //   794: astore #22
    //   796: aload #22
    //   798: aload #22
    //   800: invokevirtual m_146908_ : ()F
    //   803: putfield f_20884_ : F
    //   806: aload #22
    //   808: aload #22
    //   810: invokevirtual m_146908_ : ()F
    //   813: putfield f_20886_ : F
    //   816: ldc2_w -5.0
    //   819: invokestatic random : ()D
    //   822: ldc2_w 5.0
    //   825: dmul
    //   826: dsub
    //   827: dstore #17
    //   829: aload_1
    //   830: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   833: new net/minecraft/world/level/ClipContext
    //   836: dup
    //   837: aload_1
    //   838: fconst_1
    //   839: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   842: aload_1
    //   843: fconst_1
    //   844: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   847: aload_1
    //   848: fconst_1
    //   849: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   852: dload #17
    //   854: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   857: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   860: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   863: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   866: aload_1
    //   867: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   870: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   873: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   876: invokevirtual m_123341_ : ()I
    //   879: i2d
    //   880: dstore #7
    //   882: aload_1
    //   883: invokevirtual m_20186_ : ()D
    //   886: dstore #11
    //   888: aload_1
    //   889: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   892: new net/minecraft/world/level/ClipContext
    //   895: dup
    //   896: aload_1
    //   897: fconst_1
    //   898: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   901: aload_1
    //   902: fconst_1
    //   903: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   906: aload_1
    //   907: fconst_1
    //   908: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   911: dload #17
    //   913: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   916: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   919: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   922: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   925: aload_1
    //   926: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   929: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   932: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   935: invokevirtual m_123343_ : ()I
    //   938: i2d
    //   939: dstore #13
    //   941: aload_1
    //   942: astore #21
    //   944: aload #21
    //   946: dload #15
    //   948: invokestatic random : ()D
    //   951: ldc2_w 0.5
    //   954: dsub
    //   955: ldc2_w 120.0
    //   958: dmul
    //   959: dadd
    //   960: d2f
    //   961: invokevirtual m_146922_ : (F)V
    //   964: aload #21
    //   966: ldc_w -45.0
    //   969: invokevirtual m_146926_ : (F)V
    //   972: aload #21
    //   974: aload #21
    //   976: invokevirtual m_146908_ : ()F
    //   979: invokevirtual m_5618_ : (F)V
    //   982: aload #21
    //   984: aload #21
    //   986: invokevirtual m_146908_ : ()F
    //   989: invokevirtual m_5616_ : (F)V
    //   992: aload #21
    //   994: aload #21
    //   996: invokevirtual m_146908_ : ()F
    //   999: putfield f_19859_ : F
    //   1002: aload #21
    //   1004: aload #21
    //   1006: invokevirtual m_146909_ : ()F
    //   1009: putfield f_19860_ : F
    //   1012: aload #21
    //   1014: instanceof net/minecraft/world/entity/LivingEntity
    //   1017: ifeq -> 1047
    //   1020: aload #21
    //   1022: checkcast net/minecraft/world/entity/LivingEntity
    //   1025: astore #22
    //   1027: aload #22
    //   1029: aload #22
    //   1031: invokevirtual m_146908_ : ()F
    //   1034: putfield f_20884_ : F
    //   1037: aload #22
    //   1039: aload #22
    //   1041: invokevirtual m_146908_ : ()F
    //   1044: putfield f_20886_ : F
    //   1047: aload_1
    //   1048: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1051: ldc_w 'x_power'
    //   1054: aload_1
    //   1055: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1058: getfield f_82479_ : D
    //   1061: ldc2_w 3.0
    //   1064: dmul
    //   1065: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1068: aload_1
    //   1069: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1072: ldc_w 'y_power'
    //   1075: aload_1
    //   1076: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1079: getfield f_82480_ : D
    //   1082: ldc2_w 3.0
    //   1085: dmul
    //   1086: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1089: aload_1
    //   1090: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1093: ldc_w 'z_power'
    //   1096: aload_1
    //   1097: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1100: getfield f_82481_ : D
    //   1103: ldc2_w 3.0
    //   1106: dmul
    //   1107: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1110: iconst_0
    //   1111: istore_2
    //   1112: iconst_0
    //   1113: istore #21
    //   1115: iload #21
    //   1117: bipush #32
    //   1119: if_icmpge -> 1168
    //   1122: aload_0
    //   1123: dload #7
    //   1125: dload #11
    //   1127: dload #13
    //   1129: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1132: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1137: invokevirtual m_60815_ : ()Z
    //   1140: ifeq -> 1156
    //   1143: iconst_1
    //   1144: istore_2
    //   1145: dload #11
    //   1147: ldc2_w 4.0
    //   1150: dsub
    //   1151: dstore #11
    //   1153: goto -> 1168
    //   1156: dload #11
    //   1158: dconst_1
    //   1159: dsub
    //   1160: dstore #11
    //   1162: iinc #21, 1
    //   1165: goto -> 1115
    //   1168: iload_2
    //   1169: ifne -> 1182
    //   1172: aload_1
    //   1173: invokevirtual m_20186_ : ()D
    //   1176: ldc2_w 4.0
    //   1179: dsub
    //   1180: dstore #11
    //   1182: dconst_1
    //   1183: invokestatic random : ()D
    //   1186: dadd
    //   1187: dstore_3
    //   1188: bipush #20
    //   1190: aload_1
    //   1191: instanceof net/minecraft/world/entity/LivingEntity
    //   1194: ifeq -> 1228
    //   1197: aload_1
    //   1198: checkcast net/minecraft/world/entity/LivingEntity
    //   1201: astore #21
    //   1203: aload #21
    //   1205: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1208: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1211: ifeq -> 1228
    //   1214: aload #21
    //   1216: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1219: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1222: invokevirtual m_19564_ : ()I
    //   1225: goto -> 1229
    //   1228: iconst_0
    //   1229: iconst_5
    //   1230: imul
    //   1231: iadd
    //   1232: i2d
    //   1233: dstore #5
    //   1235: aload_0
    //   1236: instanceof net/minecraft/server/level/ServerLevel
    //   1239: ifeq -> 1822
    //   1242: aload_0
    //   1243: checkcast net/minecraft/server/level/ServerLevel
    //   1246: astore #21
    //   1248: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.SEA_SERPENT : Lnet/minecraftforge/registries/RegistryObject;
    //   1251: invokevirtual get : ()Ljava/lang/Object;
    //   1254: checkcast net/minecraft/world/entity/EntityType
    //   1257: aload #21
    //   1259: aconst_null
    //   1260: aconst_null
    //   1261: dload #7
    //   1263: dload #11
    //   1265: dload #13
    //   1267: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1270: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1273: iconst_0
    //   1274: iconst_0
    //   1275: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1278: astore #22
    //   1280: aload #22
    //   1282: ifnull -> 1822
    //   1285: aload #22
    //   1287: aload_0
    //   1288: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1293: invokeinterface m_188501_ : ()F
    //   1298: ldc_w 360.0
    //   1301: fmul
    //   1302: invokevirtual m_146922_ : (F)V
    //   1305: aload_1
    //   1306: aload #22
    //   1308: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1311: aload #22
    //   1313: astore #23
    //   1315: aload #23
    //   1317: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1320: invokevirtual m_5776_ : ()Z
    //   1323: ifne -> 1418
    //   1326: aload #23
    //   1328: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1331: ifnull -> 1418
    //   1334: aload #23
    //   1336: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1339: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1342: new net/minecraft/commands/CommandSourceStack
    //   1345: dup
    //   1346: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1349: aload #23
    //   1351: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1354: aload #23
    //   1356: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1359: aload #23
    //   1361: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1364: instanceof net/minecraft/server/level/ServerLevel
    //   1367: ifeq -> 1381
    //   1370: aload #23
    //   1372: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1375: checkcast net/minecraft/server/level/ServerLevel
    //   1378: goto -> 1382
    //   1381: aconst_null
    //   1382: iconst_4
    //   1383: aload #23
    //   1385: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1388: invokeinterface getString : ()Ljava/lang/String;
    //   1393: aload #23
    //   1395: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1398: aload #23
    //   1400: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1403: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1406: aload #23
    //   1408: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1411: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1414: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1417: pop
    //   1418: aload #22
    //   1420: astore #23
    //   1422: aload #23
    //   1424: aload_1
    //   1425: invokevirtual m_146908_ : ()F
    //   1428: invokevirtual m_146922_ : (F)V
    //   1431: aload #23
    //   1433: aload_1
    //   1434: invokevirtual m_146909_ : ()F
    //   1437: invokevirtual m_146926_ : (F)V
    //   1440: aload #23
    //   1442: aload #23
    //   1444: invokevirtual m_146908_ : ()F
    //   1447: invokevirtual m_5618_ : (F)V
    //   1450: aload #23
    //   1452: aload #23
    //   1454: invokevirtual m_146908_ : ()F
    //   1457: invokevirtual m_5616_ : (F)V
    //   1460: aload #23
    //   1462: aload #23
    //   1464: invokevirtual m_146908_ : ()F
    //   1467: putfield f_19859_ : F
    //   1470: aload #23
    //   1472: aload #23
    //   1474: invokevirtual m_146909_ : ()F
    //   1477: putfield f_19860_ : F
    //   1480: aload #23
    //   1482: instanceof net/minecraft/world/entity/LivingEntity
    //   1485: ifeq -> 1515
    //   1488: aload #23
    //   1490: checkcast net/minecraft/world/entity/LivingEntity
    //   1493: astore #24
    //   1495: aload #24
    //   1497: aload #24
    //   1499: invokevirtual m_146908_ : ()F
    //   1502: putfield f_20884_ : F
    //   1505: aload #24
    //   1507: aload #24
    //   1509: invokevirtual m_146908_ : ()F
    //   1512: putfield f_20886_ : F
    //   1515: aload #22
    //   1517: instanceof net/minecraft/world/entity/LivingEntity
    //   1520: ifeq -> 1557
    //   1523: aload #22
    //   1525: checkcast net/minecraft/world/entity/LivingEntity
    //   1528: astore #23
    //   1530: aload #23
    //   1532: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1535: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1538: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1541: ifeq -> 1557
    //   1544: aload #23
    //   1546: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1549: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1552: dload #5
    //   1554: invokevirtual m_22100_ : (D)V
    //   1557: aload #22
    //   1559: instanceof net/minecraft/world/entity/LivingEntity
    //   1562: ifeq -> 1580
    //   1565: aload #22
    //   1567: checkcast net/minecraft/world/entity/LivingEntity
    //   1570: astore #23
    //   1572: aload #23
    //   1574: dload #5
    //   1576: d2f
    //   1577: invokevirtual m_21153_ : (F)V
    //   1580: aload #22
    //   1582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1585: ldc_w 'x_power'
    //   1588: aload_1
    //   1589: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1592: ldc_w 'x_power'
    //   1595: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1598: ldc2_w 0.25
    //   1601: dmul
    //   1602: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1605: aload #22
    //   1607: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1610: ldc_w 'y_power'
    //   1613: aload_1
    //   1614: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1617: ldc_w 'y_power'
    //   1620: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1623: ldc2_w 0.25
    //   1626: dmul
    //   1627: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1630: aload #22
    //   1632: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1635: ldc_w 'z_power'
    //   1638: aload_1
    //   1639: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1642: ldc_w 'z_power'
    //   1645: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1648: ldc2_w 0.25
    //   1651: dmul
    //   1652: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1655: aload #22
    //   1657: new net/minecraft/world/phys/Vec3
    //   1660: dup
    //   1661: aload_1
    //   1662: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1665: ldc_w 'x_power'
    //   1668: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1671: ldc2_w 0.25
    //   1674: dmul
    //   1675: aload_1
    //   1676: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1679: ldc_w 'y_power'
    //   1682: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1685: ldc2_w 0.25
    //   1688: dmul
    //   1689: aload_1
    //   1690: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1693: ldc_w 'z_power'
    //   1696: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1699: ldc2_w 0.25
    //   1702: dmul
    //   1703: invokespecial <init> : (DDD)V
    //   1706: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1709: aload #22
    //   1711: instanceof net/minecraft/world/entity/LivingEntity
    //   1714: ifeq -> 1776
    //   1717: aload #22
    //   1719: checkcast net/minecraft/world/entity/LivingEntity
    //   1722: astore #23
    //   1724: aload #23
    //   1726: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1729: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1732: invokevirtual get : ()Ljava/lang/Object;
    //   1735: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1738: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1741: ifeq -> 1776
    //   1744: aload #23
    //   1746: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1749: invokevirtual get : ()Ljava/lang/Object;
    //   1752: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1755: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1758: ldc2_w 9.0
    //   1761: invokestatic random : ()D
    //   1764: ldc2_w 6.0
    //   1767: dmul
    //   1768: dadd
    //   1769: ldc2_w 0.1
    //   1772: dmul
    //   1773: invokevirtual m_22100_ : (D)V
    //   1776: aload #22
    //   1778: instanceof net/mcreator/jujutsucraft/entity/SeaSerpentEntity
    //   1781: ifeq -> 1814
    //   1784: aload #22
    //   1786: checkcast net/mcreator/jujutsucraft/entity/SeaSerpentEntity
    //   1789: astore #23
    //   1791: aload #23
    //   1793: invokestatic random : ()D
    //   1796: ldc2_w 3.0
    //   1799: dmul
    //   1800: invokestatic ceil : (D)D
    //   1803: invokestatic round : (D)J
    //   1806: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1811: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1814: aload #21
    //   1816: aload #22
    //   1818: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1821: pop
    //   1822: aload_1
    //   1823: astore #21
    //   1825: aload #21
    //   1827: dload #15
    //   1829: d2f
    //   1830: invokevirtual m_146922_ : (F)V
    //   1833: aload #21
    //   1835: dload #9
    //   1837: d2f
    //   1838: invokevirtual m_146926_ : (F)V
    //   1841: aload #21
    //   1843: aload #21
    //   1845: invokevirtual m_146908_ : ()F
    //   1848: invokevirtual m_5618_ : (F)V
    //   1851: aload #21
    //   1853: aload #21
    //   1855: invokevirtual m_146908_ : ()F
    //   1858: invokevirtual m_5616_ : (F)V
    //   1861: aload #21
    //   1863: aload #21
    //   1865: invokevirtual m_146908_ : ()F
    //   1868: putfield f_19859_ : F
    //   1871: aload #21
    //   1873: aload #21
    //   1875: invokevirtual m_146909_ : ()F
    //   1878: putfield f_19860_ : F
    //   1881: aload #21
    //   1883: instanceof net/minecraft/world/entity/LivingEntity
    //   1886: ifeq -> 1916
    //   1889: aload #21
    //   1891: checkcast net/minecraft/world/entity/LivingEntity
    //   1894: astore #22
    //   1896: aload #22
    //   1898: aload #22
    //   1900: invokevirtual m_146908_ : ()F
    //   1903: putfield f_20884_ : F
    //   1906: aload #22
    //   1908: aload #22
    //   1910: invokevirtual m_146908_ : ()F
    //   1913: putfield f_20886_ : F
    //   1916: aload_1
    //   1917: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1920: ldc 'cnt1'
    //   1922: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1925: ldc2_w 15.0
    //   1928: dload #19
    //   1930: dmul
    //   1931: ldc2_w 10.0
    //   1934: dadd
    //   1935: dcmpl
    //   1936: ifle -> 1949
    //   1939: aload_1
    //   1940: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1943: ldc 'skill'
    //   1945: dconst_0
    //   1946: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1949: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #26	-> 0
    //   #27	-> 4
    //   #28	-> 5
    //   #29	-> 7
    //   #30	-> 9
    //   #31	-> 12
    //   #32	-> 15
    //   #33	-> 18
    //   #34	-> 21
    //   #35	-> 24
    //   #36	-> 27
    //   #37	-> 30
    //   #38	-> 33
    //   #39	-> 53
    //   #40	-> 70
    //   #41	-> 84
    //   #42	-> 108
    //   #43	-> 143
    //   #44	-> 171
    //   #45	-> 181
    //   #46	-> 192
    //   #47	-> 227
    //   #48	-> 262
    //   #49	-> 295
    //   #50	-> 330
    //   #53	-> 340
    //   #54	-> 356
    //   #57	-> 366
    //   #58	-> 378
    //   #59	-> 400
    //   #60	-> 416
    //   #61	-> 438
    //   #62	-> 445
    //   #63	-> 461
    //   #64	-> 473
    //   #65	-> 494
    //   #69	-> 511
    //   #70	-> 527
    //   #72	-> 536
    //   #75	-> 542
    //   #76	-> 556
    //   #77	-> 576
    //   #78	-> 600
    //   #79	-> 621
    //   #80	-> 654
    //   #81	-> 674
    //   #82	-> 679
    //   #83	-> 698
    //   #84	-> 705
    //   #86	-> 712
    //   #87	-> 715
    //   #88	-> 735
    //   #89	-> 741
    //   #90	-> 751
    //   #91	-> 761
    //   #92	-> 771
    //   #93	-> 781
    //   #94	-> 796
    //   #95	-> 806
    //   #98	-> 816
    //   #99	-> 829
    //   #100	-> 882
    //   #101	-> 888
    //   #103	-> 941
    //   #104	-> 944
    //   #105	-> 964
    //   #106	-> 972
    //   #107	-> 982
    //   #108	-> 992
    //   #109	-> 1002
    //   #110	-> 1012
    //   #111	-> 1027
    //   #112	-> 1037
    //   #115	-> 1047
    //   #116	-> 1068
    //   #117	-> 1089
    //   #118	-> 1110
    //   #119	-> 1112
    //   #120	-> 1122
    //   #121	-> 1143
    //   #122	-> 1145
    //   #123	-> 1153
    //   #125	-> 1156
    //   #119	-> 1162
    //   #127	-> 1168
    //   #128	-> 1172
    //   #130	-> 1182
    //   #131	-> 1188
    //   #132	-> 1235
    //   #133	-> 1248
    //   #134	-> 1280
    //   #135	-> 1285
    //   #136	-> 1305
    //   #138	-> 1311
    //   #139	-> 1315
    //   #140	-> 1334
    //   #141	-> 1385
    //   #140	-> 1414
    //   #145	-> 1418
    //   #146	-> 1422
    //   #147	-> 1431
    //   #148	-> 1440
    //   #149	-> 1450
    //   #150	-> 1460
    //   #151	-> 1470
    //   #152	-> 1480
    //   #153	-> 1495
    //   #154	-> 1505
    //   #157	-> 1515
    //   #158	-> 1544
    //   #159	-> 1557
    //   #160	-> 1572
    //   #161	-> 1580
    //   #162	-> 1605
    //   #163	-> 1630
    //   #164	-> 1655
    //   #165	-> 1709
    //   #166	-> 1744
    //   #167	-> 1776
    //   #168	-> 1791
    //   #169	-> 1814
    //   #173	-> 1822
    //   #174	-> 1825
    //   #175	-> 1833
    //   #176	-> 1841
    //   #177	-> 1851
    //   #178	-> 1861
    //   #179	-> 1871
    //   #180	-> 1881
    //   #181	-> 1896
    //   #182	-> 1906
    //   #186	-> 1916
    //   #187	-> 1939
    //   #190	-> 1949
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   97	46	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   156	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   205	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   240	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   275	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   308	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   486	25	21	_level	Lnet/minecraft/world/level/Level;
    //   589	32	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   634	40	21	_livingEntity34	Lnet/minecraft/world/entity/LivingEntity;
    //   796	20	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   715	101	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   1027	20	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   944	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   1115	53	21	index0	I
    //   1203	25	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1315	103	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   1495	20	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1422	93	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   1530	27	23	_livingEntity60	Lnet/minecraft/world/entity/LivingEntity;
    //   1572	8	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1724	52	23	_livingEntity78	Lnet/minecraft/world/entity/LivingEntity;
    //   1791	23	23	animatable	Lnet/mcreator/jujutsucraft/entity/SeaSerpentEntity;
    //   1280	542	22	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1248	574	21	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1896	20	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1825	91	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	1950	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1950	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1943	2	logic_a	Z
    //   9	1941	3	size	D
    //   12	1938	5	HP	D
    //   15	1935	7	x_pos	D
    //   18	1932	9	pitch	D
    //   21	1929	11	y_pos	D
    //   24	1926	13	z_pos	D
    //   27	1923	15	yaw	D
    //   30	1920	17	dis	D
    //   33	1917	19	CNT6	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DeathSwarmProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */