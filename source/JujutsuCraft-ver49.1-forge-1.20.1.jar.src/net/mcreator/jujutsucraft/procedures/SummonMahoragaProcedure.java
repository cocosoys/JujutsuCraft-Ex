package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonMahoragaProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: ldc ''
    //   17: astore #11
    //   19: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   22: astore #12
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
    //   54: dconst_0
    //   55: dstore #33
    //   57: dconst_0
    //   58: dstore #35
    //   60: dconst_0
    //   61: dstore #37
    //   63: aload #7
    //   65: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   68: ldc 'cnt1'
    //   70: aload #7
    //   72: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   75: ldc 'cnt1'
    //   77: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   80: dconst_1
    //   81: dadd
    //   82: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   85: aload #7
    //   87: instanceof net/minecraft/world/entity/LivingEntity
    //   90: ifeq -> 132
    //   93: aload #7
    //   95: checkcast net/minecraft/world/entity/LivingEntity
    //   98: astore #39
    //   100: aload #39
    //   102: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   105: invokevirtual m_5776_ : ()Z
    //   108: ifne -> 132
    //   111: aload #39
    //   113: new net/minecraft/world/effect/MobEffectInstance
    //   116: dup
    //   117: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   120: iconst_5
    //   121: bipush #9
    //   123: iconst_0
    //   124: iconst_0
    //   125: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   128: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   131: pop
    //   132: aload #7
    //   134: instanceof net/minecraft/world/entity/LivingEntity
    //   137: ifeq -> 158
    //   140: aload #7
    //   142: checkcast net/minecraft/world/entity/LivingEntity
    //   145: astore #39
    //   147: aload #39
    //   149: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   152: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   155: goto -> 161
    //   158: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   161: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   164: astore #12
    //   166: aload #7
    //   168: invokevirtual m_146908_ : ()F
    //   171: f2d
    //   172: dstore #19
    //   174: aload #7
    //   176: invokevirtual m_146909_ : ()F
    //   179: f2d
    //   180: dstore #21
    //   182: aload #7
    //   184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   187: ldc 'cnt2'
    //   189: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   192: dconst_0
    //   193: dcmpl
    //   194: ifne -> 1254
    //   197: aload #7
    //   199: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   202: ldc 'cnt2'
    //   204: dconst_1
    //   205: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   208: aload #7
    //   210: instanceof net/minecraft/world/entity/Mob
    //   213: ifeq -> 231
    //   216: aload #7
    //   218: checkcast net/minecraft/world/entity/Mob
    //   221: astore #39
    //   223: aload #39
    //   225: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   228: goto -> 232
    //   231: aconst_null
    //   232: instanceof net/minecraft/world/entity/LivingEntity
    //   235: ifeq -> 369
    //   238: aload #7
    //   240: instanceof net/minecraft/world/entity/Mob
    //   243: ifeq -> 261
    //   246: aload #7
    //   248: checkcast net/minecraft/world/entity/Mob
    //   251: astore #40
    //   253: aload #40
    //   255: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   258: goto -> 262
    //   261: aconst_null
    //   262: invokevirtual m_20185_ : ()D
    //   265: dstore #13
    //   267: aload #7
    //   269: instanceof net/minecraft/world/entity/Mob
    //   272: ifeq -> 290
    //   275: aload #7
    //   277: checkcast net/minecraft/world/entity/Mob
    //   280: astore #41
    //   282: aload #41
    //   284: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   287: goto -> 291
    //   290: aconst_null
    //   291: invokevirtual m_20186_ : ()D
    //   294: aload #7
    //   296: instanceof net/minecraft/world/entity/Mob
    //   299: ifeq -> 317
    //   302: aload #7
    //   304: checkcast net/minecraft/world/entity/Mob
    //   307: astore #40
    //   309: aload #40
    //   311: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   314: goto -> 318
    //   317: aconst_null
    //   318: invokevirtual m_20206_ : ()F
    //   321: f2d
    //   322: ldc2_w 0.5
    //   325: dmul
    //   326: dadd
    //   327: dstore #15
    //   329: aload #7
    //   331: instanceof net/minecraft/world/entity/Mob
    //   334: ifeq -> 352
    //   337: aload #7
    //   339: checkcast net/minecraft/world/entity/Mob
    //   342: astore #40
    //   344: aload #40
    //   346: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   349: goto -> 353
    //   352: aconst_null
    //   353: invokevirtual m_20189_ : ()D
    //   356: dstore #17
    //   358: dload #13
    //   360: dload #15
    //   362: dload #17
    //   364: aload #7
    //   366: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   369: aload_0
    //   370: dload_1
    //   371: dload_3
    //   372: dload #5
    //   374: aload #7
    //   376: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   379: aload #7
    //   381: astore #39
    //   383: aload #39
    //   385: aload #7
    //   387: invokevirtual m_146908_ : ()F
    //   390: invokevirtual m_146922_ : (F)V
    //   393: aload #39
    //   395: fconst_0
    //   396: invokevirtual m_146926_ : (F)V
    //   399: aload #39
    //   401: aload #39
    //   403: invokevirtual m_146908_ : ()F
    //   406: invokevirtual m_5618_ : (F)V
    //   409: aload #39
    //   411: aload #39
    //   413: invokevirtual m_146908_ : ()F
    //   416: invokevirtual m_5616_ : (F)V
    //   419: aload #39
    //   421: aload #39
    //   423: invokevirtual m_146908_ : ()F
    //   426: putfield f_19859_ : F
    //   429: aload #39
    //   431: aload #39
    //   433: invokevirtual m_146909_ : ()F
    //   436: putfield f_19860_ : F
    //   439: aload #39
    //   441: instanceof net/minecraft/world/entity/LivingEntity
    //   444: ifeq -> 474
    //   447: aload #39
    //   449: checkcast net/minecraft/world/entity/LivingEntity
    //   452: astore #40
    //   454: aload #40
    //   456: aload #40
    //   458: invokevirtual m_146908_ : ()F
    //   461: putfield f_20884_ : F
    //   464: aload #40
    //   466: aload #40
    //   468: invokevirtual m_146908_ : ()F
    //   471: putfield f_20886_ : F
    //   474: aload #7
    //   476: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   479: ldc 'yaw'
    //   481: aload #7
    //   483: invokevirtual m_146908_ : ()F
    //   486: f2d
    //   487: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   490: aload #12
    //   492: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   495: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   498: invokevirtual get : ()Ljava/lang/Object;
    //   501: if_acmpne -> 669
    //   504: aload #7
    //   506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   509: ldc 'x_pos'
    //   511: aload #7
    //   513: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   516: new net/minecraft/world/level/ClipContext
    //   519: dup
    //   520: aload #7
    //   522: fconst_1
    //   523: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   526: aload #7
    //   528: fconst_1
    //   529: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   532: aload #7
    //   534: fconst_1
    //   535: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   538: ldc2_w 3.0
    //   541: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   544: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   547: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   550: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   553: aload #7
    //   555: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   558: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   561: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   564: invokevirtual m_123341_ : ()I
    //   567: i2d
    //   568: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   571: aload #7
    //   573: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   576: ldc 'y_pos'
    //   578: aload #7
    //   580: invokevirtual m_20186_ : ()D
    //   583: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   586: aload #7
    //   588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   591: ldc 'z_pos'
    //   593: aload #7
    //   595: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   598: new net/minecraft/world/level/ClipContext
    //   601: dup
    //   602: aload #7
    //   604: fconst_1
    //   605: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   608: aload #7
    //   610: fconst_1
    //   611: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   614: aload #7
    //   616: fconst_1
    //   617: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   620: ldc2_w 3.0
    //   623: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   626: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   629: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   632: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   635: aload #7
    //   637: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   640: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   643: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   646: invokevirtual m_123343_ : ()I
    //   649: i2d
    //   650: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   653: aload #7
    //   655: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   658: ldc 'cnt1'
    //   660: ldc2_w 75.0
    //   663: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   666: goto -> 1159
    //   669: aload #7
    //   671: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   674: ldc 'x_pos'
    //   676: aload #7
    //   678: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   681: new net/minecraft/world/level/ClipContext
    //   684: dup
    //   685: aload #7
    //   687: fconst_1
    //   688: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   691: aload #7
    //   693: fconst_1
    //   694: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   697: aload #7
    //   699: fconst_1
    //   700: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   703: ldc2_w -3.0
    //   706: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   709: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   712: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   715: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   718: aload #7
    //   720: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   723: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   726: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   729: invokevirtual m_123341_ : ()I
    //   732: i2d
    //   733: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   736: aload #7
    //   738: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   741: ldc 'y_pos'
    //   743: aload #7
    //   745: invokevirtual m_20186_ : ()D
    //   748: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   751: aload #7
    //   753: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   756: ldc 'z_pos'
    //   758: aload #7
    //   760: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   763: new net/minecraft/world/level/ClipContext
    //   766: dup
    //   767: aload #7
    //   769: fconst_1
    //   770: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   773: aload #7
    //   775: fconst_1
    //   776: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   779: aload #7
    //   781: fconst_1
    //   782: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   785: ldc2_w -3.0
    //   788: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   791: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   794: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   797: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   800: aload #7
    //   802: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   805: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   808: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   811: invokevirtual m_123343_ : ()I
    //   814: i2d
    //   815: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   818: aload #7
    //   820: instanceof net/minecraft/world/entity/LivingEntity
    //   823: ifeq -> 871
    //   826: aload #7
    //   828: checkcast net/minecraft/world/entity/LivingEntity
    //   831: astore #39
    //   833: aload #39
    //   835: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   838: invokevirtual m_5776_ : ()Z
    //   841: ifne -> 871
    //   844: aload #39
    //   846: new net/minecraft/world/effect/MobEffectInstance
    //   849: dup
    //   850: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   853: invokevirtual get : ()Ljava/lang/Object;
    //   856: checkcast net/minecraft/world/effect/MobEffect
    //   859: bipush #70
    //   861: iconst_0
    //   862: iconst_0
    //   863: iconst_0
    //   864: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   867: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   870: pop
    //   871: new net/minecraft/world/phys/Vec3
    //   874: dup
    //   875: dload_1
    //   876: dload_3
    //   877: dload #5
    //   879: invokespecial <init> : (DDD)V
    //   882: astore #39
    //   884: aload_0
    //   885: ldc net/minecraft/world/entity/Entity
    //   887: new net/minecraft/world/phys/AABB
    //   890: dup
    //   891: aload #39
    //   893: aload #39
    //   895: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   898: ldc2_w 16.0
    //   901: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   904: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   909: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   914: astore #40
    //   916: aload #40
    //   918: invokeinterface iterator : ()Ljava/util/Iterator;
    //   923: astore #41
    //   925: aload #41
    //   927: invokeinterface hasNext : ()Z
    //   932: ifeq -> 1159
    //   935: aload #41
    //   937: invokeinterface next : ()Ljava/lang/Object;
    //   942: checkcast net/minecraft/world/entity/Entity
    //   945: astore #42
    //   947: aload #42
    //   949: instanceof net/minecraft/world/entity/LivingEntity
    //   952: ifeq -> 1156
    //   955: aload #42
    //   957: instanceof net/minecraft/world/entity/LivingEntity
    //   960: ifeq -> 1002
    //   963: aload #42
    //   965: checkcast net/minecraft/world/entity/LivingEntity
    //   968: astore #43
    //   970: aload #43
    //   972: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   975: invokevirtual m_5776_ : ()Z
    //   978: ifne -> 1002
    //   981: aload #43
    //   983: new net/minecraft/world/effect/MobEffectInstance
    //   986: dup
    //   987: getstatic net/minecraft/world/effect/MobEffects.f_216964_ : Lnet/minecraft/world/effect/MobEffect;
    //   990: bipush #80
    //   992: iconst_0
    //   993: iconst_0
    //   994: iconst_0
    //   995: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   998: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1001: pop
    //   1002: aload #42
    //   1004: instanceof net/minecraft/world/entity/LivingEntity
    //   1007: ifeq -> 1050
    //   1010: aload #42
    //   1012: checkcast net/minecraft/world/entity/LivingEntity
    //   1015: astore #43
    //   1017: aload #43
    //   1019: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1022: invokevirtual m_5776_ : ()Z
    //   1025: ifne -> 1050
    //   1028: aload #43
    //   1030: new net/minecraft/world/effect/MobEffectInstance
    //   1033: dup
    //   1034: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1037: bipush #40
    //   1039: bipush #9
    //   1041: iconst_0
    //   1042: iconst_0
    //   1043: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1046: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1049: pop
    //   1050: aload #42
    //   1052: instanceof net/minecraft/world/entity/LivingEntity
    //   1055: ifeq -> 1103
    //   1058: aload #42
    //   1060: checkcast net/minecraft/world/entity/LivingEntity
    //   1063: astore #43
    //   1065: aload #43
    //   1067: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1070: invokevirtual m_5776_ : ()Z
    //   1073: ifne -> 1103
    //   1076: aload #43
    //   1078: new net/minecraft/world/effect/MobEffectInstance
    //   1081: dup
    //   1082: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1085: invokevirtual get : ()Ljava/lang/Object;
    //   1088: checkcast net/minecraft/world/effect/MobEffect
    //   1091: bipush #40
    //   1093: iconst_0
    //   1094: iconst_0
    //   1095: iconst_0
    //   1096: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1099: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1102: pop
    //   1103: aload #42
    //   1105: instanceof net/minecraft/world/entity/LivingEntity
    //   1108: ifeq -> 1156
    //   1111: aload #42
    //   1113: checkcast net/minecraft/world/entity/LivingEntity
    //   1116: astore #43
    //   1118: aload #43
    //   1120: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1123: invokevirtual m_5776_ : ()Z
    //   1126: ifne -> 1156
    //   1129: aload #43
    //   1131: new net/minecraft/world/effect/MobEffectInstance
    //   1134: dup
    //   1135: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1138: invokevirtual get : ()Ljava/lang/Object;
    //   1141: checkcast net/minecraft/world/effect/MobEffect
    //   1144: bipush #40
    //   1146: iconst_0
    //   1147: iconst_0
    //   1148: iconst_0
    //   1149: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1152: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1155: pop
    //   1156: goto -> 925
    //   1159: aload #7
    //   1161: astore #39
    //   1163: aload #39
    //   1165: dload #19
    //   1167: d2f
    //   1168: invokevirtual m_146922_ : (F)V
    //   1171: aload #39
    //   1173: dload #21
    //   1175: d2f
    //   1176: invokevirtual m_146926_ : (F)V
    //   1179: aload #39
    //   1181: aload #39
    //   1183: invokevirtual m_146908_ : ()F
    //   1186: invokevirtual m_5618_ : (F)V
    //   1189: aload #39
    //   1191: aload #39
    //   1193: invokevirtual m_146908_ : ()F
    //   1196: invokevirtual m_5616_ : (F)V
    //   1199: aload #39
    //   1201: aload #39
    //   1203: invokevirtual m_146908_ : ()F
    //   1206: putfield f_19859_ : F
    //   1209: aload #39
    //   1211: aload #39
    //   1213: invokevirtual m_146909_ : ()F
    //   1216: putfield f_19860_ : F
    //   1219: aload #39
    //   1221: instanceof net/minecraft/world/entity/LivingEntity
    //   1224: ifeq -> 1254
    //   1227: aload #39
    //   1229: checkcast net/minecraft/world/entity/LivingEntity
    //   1232: astore #40
    //   1234: aload #40
    //   1236: aload #40
    //   1238: invokevirtual m_146908_ : ()F
    //   1241: putfield f_20884_ : F
    //   1244: aload #40
    //   1246: aload #40
    //   1248: invokevirtual m_146908_ : ()F
    //   1251: putfield f_20886_ : F
    //   1254: aload #7
    //   1256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1259: ldc 'cnt1'
    //   1261: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1264: ldc2_w 10.0
    //   1267: drem
    //   1268: dconst_1
    //   1269: dcmpl
    //   1270: ifne -> 2359
    //   1273: aload #7
    //   1275: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1278: ldc 'cnt1'
    //   1280: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1283: ldc2_w 41.0
    //   1286: dcmpg
    //   1287: ifgt -> 2359
    //   1290: aload #7
    //   1292: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1295: ldc_w 'cnt3'
    //   1298: aload #7
    //   1300: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1303: ldc_w 'cnt3'
    //   1306: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1309: dconst_1
    //   1310: dadd
    //   1311: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1314: ldc2_w 4.0
    //   1317: aload #7
    //   1319: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1322: ldc_w 'cnt3'
    //   1325: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1328: ldc2_w 1.5
    //   1331: dmul
    //   1332: dadd
    //   1333: dstore #25
    //   1335: iconst_0
    //   1336: istore #8
    //   1338: iconst_0
    //   1339: istore #39
    //   1341: iload #39
    //   1343: iconst_2
    //   1344: if_icmpge -> 2359
    //   1347: aload #7
    //   1349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1352: ldc 'yaw'
    //   1354: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1357: ldc2_w 90.0
    //   1360: dadd
    //   1361: iload #8
    //   1363: ifeq -> 1371
    //   1366: bipush #20
    //   1368: goto -> 1373
    //   1371: bipush #-20
    //   1373: i2d
    //   1374: dadd
    //   1375: invokestatic toRadians : (D)D
    //   1378: dstore #19
    //   1380: dconst_0
    //   1381: invokestatic toRadians : (D)D
    //   1384: dstore #35
    //   1386: aload #7
    //   1388: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1391: ldc 'x_pos'
    //   1393: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1396: dload #19
    //   1398: invokestatic cos : (D)D
    //   1401: dload #25
    //   1403: dmul
    //   1404: dadd
    //   1405: dstore #13
    //   1407: aload #7
    //   1409: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1412: ldc 'y_pos'
    //   1414: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1417: dstore #15
    //   1419: aload #7
    //   1421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1424: ldc 'z_pos'
    //   1426: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1429: dload #19
    //   1431: invokestatic sin : (D)D
    //   1434: dload #25
    //   1436: dmul
    //   1437: dadd
    //   1438: dstore #17
    //   1440: aload #7
    //   1442: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1445: ldc_w 'cnt3'
    //   1448: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1451: ldc2_w 2.0
    //   1454: drem
    //   1455: dconst_1
    //   1456: dcmpl
    //   1457: ifne -> 1902
    //   1460: aload_0
    //   1461: instanceof net/minecraft/server/level/ServerLevel
    //   1464: ifeq -> 1899
    //   1467: aload_0
    //   1468: checkcast net/minecraft/server/level/ServerLevel
    //   1471: astore #40
    //   1473: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.MAHORAGA_DOG : Lnet/minecraftforge/registries/RegistryObject;
    //   1476: invokevirtual get : ()Ljava/lang/Object;
    //   1479: checkcast net/minecraft/world/entity/EntityType
    //   1482: aload #40
    //   1484: aconst_null
    //   1485: aconst_null
    //   1486: dload #13
    //   1488: dload #15
    //   1490: dload #17
    //   1492: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1495: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1498: iconst_0
    //   1499: iconst_0
    //   1500: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1503: astore #41
    //   1505: aload #41
    //   1507: ifnull -> 1899
    //   1510: aload #41
    //   1512: aload_0
    //   1513: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1518: invokeinterface m_188501_ : ()F
    //   1523: ldc_w 360.0
    //   1526: fmul
    //   1527: invokevirtual m_146922_ : (F)V
    //   1530: aload #41
    //   1532: astore #42
    //   1534: aload #42
    //   1536: aload #7
    //   1538: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1541: ldc 'yaw'
    //   1543: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1546: iload #8
    //   1548: ifeq -> 1556
    //   1551: bipush #-90
    //   1553: goto -> 1558
    //   1556: bipush #90
    //   1558: i2d
    //   1559: dadd
    //   1560: d2f
    //   1561: invokevirtual m_146922_ : (F)V
    //   1564: aload #42
    //   1566: ldc_w -60.0
    //   1569: invokevirtual m_146926_ : (F)V
    //   1572: aload #42
    //   1574: aload #42
    //   1576: invokevirtual m_146908_ : ()F
    //   1579: invokevirtual m_5618_ : (F)V
    //   1582: aload #42
    //   1584: aload #42
    //   1586: invokevirtual m_146908_ : ()F
    //   1589: invokevirtual m_5616_ : (F)V
    //   1592: aload #42
    //   1594: aload #42
    //   1596: invokevirtual m_146908_ : ()F
    //   1599: putfield f_19859_ : F
    //   1602: aload #42
    //   1604: aload #42
    //   1606: invokevirtual m_146909_ : ()F
    //   1609: putfield f_19860_ : F
    //   1612: aload #42
    //   1614: instanceof net/minecraft/world/entity/LivingEntity
    //   1617: ifeq -> 1647
    //   1620: aload #42
    //   1622: checkcast net/minecraft/world/entity/LivingEntity
    //   1625: astore #43
    //   1627: aload #43
    //   1629: aload #43
    //   1631: invokevirtual m_146908_ : ()F
    //   1634: putfield f_20884_ : F
    //   1637: aload #43
    //   1639: aload #43
    //   1641: invokevirtual m_146908_ : ()F
    //   1644: putfield f_20886_ : F
    //   1647: aload #41
    //   1649: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1652: ldc 'cnt1'
    //   1654: aload #7
    //   1656: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1659: ldc 'cnt1'
    //   1661: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1664: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1667: aload #41
    //   1669: astore #42
    //   1671: aload #42
    //   1673: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1676: invokevirtual m_5776_ : ()Z
    //   1679: ifne -> 1774
    //   1682: aload #42
    //   1684: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1687: ifnull -> 1774
    //   1690: aload #42
    //   1692: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1695: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1698: new net/minecraft/commands/CommandSourceStack
    //   1701: dup
    //   1702: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1705: aload #42
    //   1707: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1710: aload #42
    //   1712: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1715: aload #42
    //   1717: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1720: instanceof net/minecraft/server/level/ServerLevel
    //   1723: ifeq -> 1737
    //   1726: aload #42
    //   1728: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1731: checkcast net/minecraft/server/level/ServerLevel
    //   1734: goto -> 1738
    //   1737: aconst_null
    //   1738: iconst_4
    //   1739: aload #42
    //   1741: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1744: invokeinterface getString : ()Ljava/lang/String;
    //   1749: aload #42
    //   1751: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1754: aload #42
    //   1756: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1759: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1762: aload #42
    //   1764: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1767: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1770: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1773: pop
    //   1774: aload #41
    //   1776: astore #42
    //   1778: aload #42
    //   1780: aload #7
    //   1782: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1785: ldc 'yaw'
    //   1787: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1790: iload #8
    //   1792: ifeq -> 1800
    //   1795: bipush #-90
    //   1797: goto -> 1802
    //   1800: bipush #90
    //   1802: i2d
    //   1803: dadd
    //   1804: d2f
    //   1805: invokevirtual m_146922_ : (F)V
    //   1808: aload #42
    //   1810: ldc_w -60.0
    //   1813: invokevirtual m_146926_ : (F)V
    //   1816: aload #42
    //   1818: aload #42
    //   1820: invokevirtual m_146908_ : ()F
    //   1823: invokevirtual m_5618_ : (F)V
    //   1826: aload #42
    //   1828: aload #42
    //   1830: invokevirtual m_146908_ : ()F
    //   1833: invokevirtual m_5616_ : (F)V
    //   1836: aload #42
    //   1838: aload #42
    //   1840: invokevirtual m_146908_ : ()F
    //   1843: putfield f_19859_ : F
    //   1846: aload #42
    //   1848: aload #42
    //   1850: invokevirtual m_146909_ : ()F
    //   1853: putfield f_19860_ : F
    //   1856: aload #42
    //   1858: instanceof net/minecraft/world/entity/LivingEntity
    //   1861: ifeq -> 1891
    //   1864: aload #42
    //   1866: checkcast net/minecraft/world/entity/LivingEntity
    //   1869: astore #43
    //   1871: aload #43
    //   1873: aload #43
    //   1875: invokevirtual m_146908_ : ()F
    //   1878: putfield f_20884_ : F
    //   1881: aload #43
    //   1883: aload #43
    //   1885: invokevirtual m_146908_ : ()F
    //   1888: putfield f_20886_ : F
    //   1891: aload #40
    //   1893: aload #41
    //   1895: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1898: pop
    //   1899: goto -> 2341
    //   1902: aload_0
    //   1903: instanceof net/minecraft/server/level/ServerLevel
    //   1906: ifeq -> 2341
    //   1909: aload_0
    //   1910: checkcast net/minecraft/server/level/ServerLevel
    //   1913: astore #40
    //   1915: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.MAHORAGA_FROG : Lnet/minecraftforge/registries/RegistryObject;
    //   1918: invokevirtual get : ()Ljava/lang/Object;
    //   1921: checkcast net/minecraft/world/entity/EntityType
    //   1924: aload #40
    //   1926: aconst_null
    //   1927: aconst_null
    //   1928: dload #13
    //   1930: dload #15
    //   1932: dload #17
    //   1934: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1937: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1940: iconst_0
    //   1941: iconst_0
    //   1942: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1945: astore #41
    //   1947: aload #41
    //   1949: ifnull -> 2341
    //   1952: aload #41
    //   1954: aload_0
    //   1955: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1960: invokeinterface m_188501_ : ()F
    //   1965: ldc_w 360.0
    //   1968: fmul
    //   1969: invokevirtual m_146922_ : (F)V
    //   1972: aload #41
    //   1974: astore #42
    //   1976: aload #42
    //   1978: aload #7
    //   1980: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1983: ldc 'yaw'
    //   1985: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1988: iload #8
    //   1990: ifeq -> 1998
    //   1993: bipush #-90
    //   1995: goto -> 2000
    //   1998: bipush #90
    //   2000: i2d
    //   2001: dadd
    //   2002: d2f
    //   2003: invokevirtual m_146922_ : (F)V
    //   2006: aload #42
    //   2008: ldc_w -60.0
    //   2011: invokevirtual m_146926_ : (F)V
    //   2014: aload #42
    //   2016: aload #42
    //   2018: invokevirtual m_146908_ : ()F
    //   2021: invokevirtual m_5618_ : (F)V
    //   2024: aload #42
    //   2026: aload #42
    //   2028: invokevirtual m_146908_ : ()F
    //   2031: invokevirtual m_5616_ : (F)V
    //   2034: aload #42
    //   2036: aload #42
    //   2038: invokevirtual m_146908_ : ()F
    //   2041: putfield f_19859_ : F
    //   2044: aload #42
    //   2046: aload #42
    //   2048: invokevirtual m_146909_ : ()F
    //   2051: putfield f_19860_ : F
    //   2054: aload #42
    //   2056: instanceof net/minecraft/world/entity/LivingEntity
    //   2059: ifeq -> 2089
    //   2062: aload #42
    //   2064: checkcast net/minecraft/world/entity/LivingEntity
    //   2067: astore #43
    //   2069: aload #43
    //   2071: aload #43
    //   2073: invokevirtual m_146908_ : ()F
    //   2076: putfield f_20884_ : F
    //   2079: aload #43
    //   2081: aload #43
    //   2083: invokevirtual m_146908_ : ()F
    //   2086: putfield f_20886_ : F
    //   2089: aload #41
    //   2091: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2094: ldc 'cnt1'
    //   2096: aload #7
    //   2098: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2101: ldc 'cnt1'
    //   2103: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2106: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2109: aload #41
    //   2111: astore #42
    //   2113: aload #42
    //   2115: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2118: invokevirtual m_5776_ : ()Z
    //   2121: ifne -> 2216
    //   2124: aload #42
    //   2126: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2129: ifnull -> 2216
    //   2132: aload #42
    //   2134: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2137: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2140: new net/minecraft/commands/CommandSourceStack
    //   2143: dup
    //   2144: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2147: aload #42
    //   2149: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2152: aload #42
    //   2154: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2157: aload #42
    //   2159: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2162: instanceof net/minecraft/server/level/ServerLevel
    //   2165: ifeq -> 2179
    //   2168: aload #42
    //   2170: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2173: checkcast net/minecraft/server/level/ServerLevel
    //   2176: goto -> 2180
    //   2179: aconst_null
    //   2180: iconst_4
    //   2181: aload #42
    //   2183: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2186: invokeinterface getString : ()Ljava/lang/String;
    //   2191: aload #42
    //   2193: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2196: aload #42
    //   2198: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2201: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2204: aload #42
    //   2206: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2209: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2212: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2215: pop
    //   2216: aload #41
    //   2218: astore #42
    //   2220: aload #42
    //   2222: aload #7
    //   2224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2227: ldc 'yaw'
    //   2229: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2232: iload #8
    //   2234: ifeq -> 2242
    //   2237: bipush #-90
    //   2239: goto -> 2244
    //   2242: bipush #90
    //   2244: i2d
    //   2245: dadd
    //   2246: d2f
    //   2247: invokevirtual m_146922_ : (F)V
    //   2250: aload #42
    //   2252: ldc_w -60.0
    //   2255: invokevirtual m_146926_ : (F)V
    //   2258: aload #42
    //   2260: aload #42
    //   2262: invokevirtual m_146908_ : ()F
    //   2265: invokevirtual m_5618_ : (F)V
    //   2268: aload #42
    //   2270: aload #42
    //   2272: invokevirtual m_146908_ : ()F
    //   2275: invokevirtual m_5616_ : (F)V
    //   2278: aload #42
    //   2280: aload #42
    //   2282: invokevirtual m_146908_ : ()F
    //   2285: putfield f_19859_ : F
    //   2288: aload #42
    //   2290: aload #42
    //   2292: invokevirtual m_146909_ : ()F
    //   2295: putfield f_19860_ : F
    //   2298: aload #42
    //   2300: instanceof net/minecraft/world/entity/LivingEntity
    //   2303: ifeq -> 2333
    //   2306: aload #42
    //   2308: checkcast net/minecraft/world/entity/LivingEntity
    //   2311: astore #43
    //   2313: aload #43
    //   2315: aload #43
    //   2317: invokevirtual m_146908_ : ()F
    //   2320: putfield f_20884_ : F
    //   2323: aload #43
    //   2325: aload #43
    //   2327: invokevirtual m_146908_ : ()F
    //   2330: putfield f_20886_ : F
    //   2333: aload #40
    //   2335: aload #41
    //   2337: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2340: pop
    //   2341: iload #8
    //   2343: ifne -> 2350
    //   2346: iconst_1
    //   2347: goto -> 2351
    //   2350: iconst_0
    //   2351: istore #8
    //   2353: iinc #39, 1
    //   2356: goto -> 1341
    //   2359: aload #7
    //   2361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2364: ldc 'x_pos'
    //   2366: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2369: dstore #13
    //   2371: aload #7
    //   2373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2376: ldc 'y_pos'
    //   2378: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2381: dstore #15
    //   2383: aload #7
    //   2385: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2388: ldc 'z_pos'
    //   2390: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2393: dstore #17
    //   2395: aload #7
    //   2397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2400: ldc 'yaw'
    //   2402: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2405: dstore #19
    //   2407: dconst_0
    //   2408: dstore #21
    //   2410: aload #7
    //   2412: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2415: ldc 'cnt1'
    //   2417: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2420: ldc2_w 70.0
    //   2423: dcmpg
    //   2424: ifge -> 2474
    //   2427: aload_0
    //   2428: instanceof net/minecraft/server/level/ServerLevel
    //   2431: ifeq -> 2465
    //   2434: aload_0
    //   2435: checkcast net/minecraft/server/level/ServerLevel
    //   2438: astore #39
    //   2440: aload #39
    //   2442: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2445: dload #13
    //   2447: dload #15
    //   2449: dload #17
    //   2451: bipush #50
    //   2453: ldc2_w 4.0
    //   2456: dconst_0
    //   2457: ldc2_w 4.0
    //   2460: dconst_0
    //   2461: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2464: pop
    //   2465: aload_0
    //   2466: aload #7
    //   2468: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2471: goto -> 3856
    //   2474: aload #7
    //   2476: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2479: ldc_w 'cnt4'
    //   2482: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2485: dconst_0
    //   2486: dcmpl
    //   2487: ifne -> 3796
    //   2490: aload #7
    //   2492: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2495: ldc_w 'cnt4'
    //   2498: dconst_1
    //   2499: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2502: aload #7
    //   2504: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2507: ldc_w 'friend_num'
    //   2510: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2513: dconst_0
    //   2514: dcmpl
    //   2515: ifne -> 2532
    //   2518: aload #7
    //   2520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2523: ldc_w 'friend_num'
    //   2526: invokestatic random : ()D
    //   2529: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2532: aload_0
    //   2533: instanceof net/minecraft/world/level/Level
    //   2536: ifeq -> 2643
    //   2539: aload_0
    //   2540: checkcast net/minecraft/world/level/Level
    //   2543: astore #39
    //   2545: aload #39
    //   2547: invokevirtual m_5776_ : ()Z
    //   2550: ifne -> 2601
    //   2553: aload #39
    //   2555: aconst_null
    //   2556: dload #13
    //   2558: dload #15
    //   2560: dload #17
    //   2562: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2565: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2568: new net/minecraft/resources/ResourceLocation
    //   2571: dup
    //   2572: ldc_w 'jujutsucraft:gavel'
    //   2575: invokespecial <init> : (Ljava/lang/String;)V
    //   2578: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2583: checkcast net/minecraft/sounds/SoundEvent
    //   2586: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2589: ldc_w 1.5
    //   2592: ldc_w 0.75
    //   2595: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2598: goto -> 2643
    //   2601: aload #39
    //   2603: dload #13
    //   2605: dload #15
    //   2607: dload #17
    //   2609: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2612: new net/minecraft/resources/ResourceLocation
    //   2615: dup
    //   2616: ldc_w 'jujutsucraft:gavel'
    //   2619: invokespecial <init> : (Ljava/lang/String;)V
    //   2622: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2627: checkcast net/minecraft/sounds/SoundEvent
    //   2630: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2633: ldc_w 1.5
    //   2636: ldc_w 0.75
    //   2639: iconst_0
    //   2640: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2643: aload_0
    //   2644: instanceof net/minecraft/server/level/ServerLevel
    //   2647: ifeq -> 2677
    //   2650: aload_0
    //   2651: checkcast net/minecraft/server/level/ServerLevel
    //   2654: astore #39
    //   2656: aload #39
    //   2658: getstatic net/minecraft/core/particles/ParticleTypes.f_123810_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2661: dload #13
    //   2663: dload #15
    //   2665: dload #17
    //   2667: bipush #50
    //   2669: dconst_1
    //   2670: dconst_1
    //   2671: dconst_1
    //   2672: dconst_1
    //   2673: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2676: pop
    //   2677: aload_0
    //   2678: instanceof net/minecraft/server/level/ServerLevel
    //   2681: ifeq -> 2713
    //   2684: aload_0
    //   2685: checkcast net/minecraft/server/level/ServerLevel
    //   2688: astore #39
    //   2690: aload #39
    //   2692: getstatic net/minecraft/core/particles/ParticleTypes.f_123815_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2695: dload #13
    //   2697: dload #15
    //   2699: dload #17
    //   2701: bipush #50
    //   2703: dconst_1
    //   2704: dconst_1
    //   2705: dconst_1
    //   2706: ldc2_w 0.5
    //   2709: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2712: pop
    //   2713: aload_0
    //   2714: instanceof net/minecraft/server/level/ServerLevel
    //   2717: ifeq -> 3748
    //   2720: aload_0
    //   2721: checkcast net/minecraft/server/level/ServerLevel
    //   2724: astore #39
    //   2726: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.EIGHT_HANDLED_SWORD_DIVERGENT_SILA_DIVINE_GENERAL_MAHORAGA : Lnet/minecraftforge/registries/RegistryObject;
    //   2729: invokevirtual get : ()Ljava/lang/Object;
    //   2732: checkcast net/minecraft/world/entity/EntityType
    //   2735: aload #39
    //   2737: aconst_null
    //   2738: aconst_null
    //   2739: dload #13
    //   2741: dload #15
    //   2743: dload #17
    //   2745: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2748: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2751: iconst_0
    //   2752: iconst_0
    //   2753: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2756: astore #40
    //   2758: aload #40
    //   2760: ifnull -> 3748
    //   2763: aload #40
    //   2765: aload_0
    //   2766: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2771: invokeinterface m_188501_ : ()F
    //   2776: ldc_w 360.0
    //   2779: fmul
    //   2780: invokevirtual m_146922_ : (F)V
    //   2783: aload #40
    //   2785: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2788: ldc_w 'OWNER_UUID'
    //   2791: aload #7
    //   2793: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   2796: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2799: aload #40
    //   2801: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2804: ldc_w 'friend_num2'
    //   2807: aload #7
    //   2809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2812: ldc_w 'friend_num'
    //   2815: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2818: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2821: aload #40
    //   2823: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2826: ldc_w 'friend_num_worker'
    //   2829: aload #7
    //   2831: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2834: ldc_w 'friend_num'
    //   2837: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2840: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2843: aload #7
    //   2845: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2848: ldc_w 'TenShadowsTechnique14'
    //   2851: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2854: dconst_1
    //   2855: dcmpl
    //   2856: ifeq -> 2920
    //   2859: aload #7
    //   2861: instanceof net/minecraft/server/level/ServerPlayer
    //   2864: ifeq -> 3309
    //   2867: aload #7
    //   2869: checkcast net/minecraft/server/level/ServerPlayer
    //   2872: astore #41
    //   2874: aload #41
    //   2876: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2879: instanceof net/minecraft/server/level/ServerLevel
    //   2882: ifeq -> 3309
    //   2885: aload #41
    //   2887: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2890: aload #41
    //   2892: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2895: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2898: new net/minecraft/resources/ResourceLocation
    //   2901: dup
    //   2902: ldc_w 'jujutsucraft:skill_mahoraga'
    //   2905: invokespecial <init> : (Ljava/lang/String;)V
    //   2908: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2911: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2914: invokevirtual m_8193_ : ()Z
    //   2917: ifeq -> 3309
    //   2920: aload #40
    //   2922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2925: ldc_w 'friend_num'
    //   2928: aload #7
    //   2930: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2933: ldc_w 'friend_num'
    //   2936: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2939: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2942: aload #40
    //   2944: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2947: ldc_w 'Ambush'
    //   2950: iconst_1
    //   2951: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2954: aload #40
    //   2956: instanceof net/minecraft/world/entity/LivingEntity
    //   2959: ifeq -> 3132
    //   2962: aload #40
    //   2964: checkcast net/minecraft/world/entity/LivingEntity
    //   2967: astore #42
    //   2969: aload #42
    //   2971: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2974: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2977: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2980: ifeq -> 3132
    //   2983: aload #42
    //   2985: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2988: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2991: aload #40
    //   2993: instanceof net/minecraft/world/entity/LivingEntity
    //   2996: ifeq -> 3034
    //   2999: aload #40
    //   3001: checkcast net/minecraft/world/entity/LivingEntity
    //   3004: astore #43
    //   3006: aload #43
    //   3008: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3011: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3014: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3017: ifeq -> 3034
    //   3020: aload #43
    //   3022: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3025: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3028: invokevirtual m_22115_ : ()D
    //   3031: goto -> 3035
    //   3034: dconst_0
    //   3035: aload #7
    //   3037: instanceof net/minecraft/world/entity/LivingEntity
    //   3040: ifeq -> 3078
    //   3043: aload #7
    //   3045: checkcast net/minecraft/world/entity/LivingEntity
    //   3048: astore #44
    //   3050: aload #44
    //   3052: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3055: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3058: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3061: ifeq -> 3078
    //   3064: aload #44
    //   3066: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3069: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3072: invokevirtual m_22115_ : ()D
    //   3075: goto -> 3079
    //   3078: dconst_0
    //   3079: aload #7
    //   3081: instanceof net/minecraft/world/entity/LivingEntity
    //   3084: ifeq -> 3119
    //   3087: aload #7
    //   3089: checkcast net/minecraft/world/entity/LivingEntity
    //   3092: astore #45
    //   3094: aload #45
    //   3096: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   3099: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3102: ifeq -> 3119
    //   3105: aload #45
    //   3107: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   3110: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   3113: invokevirtual m_19564_ : ()I
    //   3116: goto -> 3120
    //   3119: iconst_0
    //   3120: iconst_3
    //   3121: imul
    //   3122: i2d
    //   3123: dadd
    //   3124: ldc2_w 0.2
    //   3127: dmul
    //   3128: dadd
    //   3129: invokevirtual m_22100_ : (D)V
    //   3132: aload #40
    //   3134: instanceof net/minecraft/world/entity/LivingEntity
    //   3137: ifeq -> 3224
    //   3140: aload #40
    //   3142: checkcast net/minecraft/world/entity/LivingEntity
    //   3145: astore #42
    //   3147: aload #42
    //   3149: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3152: invokevirtual m_5776_ : ()Z
    //   3155: ifne -> 3224
    //   3158: aload #42
    //   3160: new net/minecraft/world/effect/MobEffectInstance
    //   3163: dup
    //   3164: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   3167: ldc_w 2147483647
    //   3170: aload #7
    //   3172: instanceof net/minecraft/world/entity/LivingEntity
    //   3175: ifeq -> 3210
    //   3178: aload #7
    //   3180: checkcast net/minecraft/world/entity/LivingEntity
    //   3183: astore #43
    //   3185: aload #43
    //   3187: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   3190: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3193: ifeq -> 3210
    //   3196: aload #43
    //   3198: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   3201: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   3204: invokevirtual m_19564_ : ()I
    //   3207: goto -> 3211
    //   3210: iconst_0
    //   3211: iconst_3
    //   3212: invokestatic max : (II)I
    //   3215: iconst_0
    //   3216: iconst_0
    //   3217: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3220: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3223: pop
    //   3224: aload #40
    //   3226: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3229: ldc_w 'Player'
    //   3232: aload #7
    //   3234: instanceof net/minecraft/world/entity/player/Player
    //   3237: ifne -> 3254
    //   3240: aload #7
    //   3242: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3245: ldc_w 'Player'
    //   3248: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3251: ifeq -> 3258
    //   3254: iconst_1
    //   3255: goto -> 3259
    //   3258: iconst_0
    //   3259: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3262: aload #40
    //   3264: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3267: ldc_w 'JujutsuSorcerer'
    //   3270: aload #7
    //   3272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3275: ldc_w 'JujutsuSorcerer'
    //   3278: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3281: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3284: aload #40
    //   3286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3289: ldc_w 'CurseUser'
    //   3292: aload #7
    //   3294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3297: ldc_w 'CurseUser'
    //   3300: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3303: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3306: goto -> 3325
    //   3309: aload #40
    //   3311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3314: ldc_w 'TARGET_UUID'
    //   3317: aload #7
    //   3319: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   3322: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   3325: aload #40
    //   3327: instanceof net/minecraft/world/entity/LivingEntity
    //   3330: ifeq -> 3351
    //   3333: aload #40
    //   3335: checkcast net/minecraft/world/entity/LivingEntity
    //   3338: astore #41
    //   3340: aload #41
    //   3342: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   3345: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   3348: goto -> 3354
    //   3351: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3354: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3357: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   3360: invokevirtual get : ()Ljava/lang/Object;
    //   3363: if_acmpeq -> 3464
    //   3366: aload #40
    //   3368: astore #42
    //   3370: aload #42
    //   3372: instanceof net/minecraft/world/entity/player/Player
    //   3375: ifeq -> 3425
    //   3378: aload #42
    //   3380: checkcast net/minecraft/world/entity/player/Player
    //   3383: astore #43
    //   3385: aload #43
    //   3387: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   3390: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   3393: iconst_3
    //   3394: new net/minecraft/world/item/ItemStack
    //   3397: dup
    //   3398: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   3401: invokevirtual get : ()Ljava/lang/Object;
    //   3404: checkcast net/minecraft/world/level/ItemLike
    //   3407: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   3410: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   3413: pop
    //   3414: aload #43
    //   3416: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   3419: invokevirtual m_6596_ : ()V
    //   3422: goto -> 3464
    //   3425: aload #42
    //   3427: instanceof net/minecraft/world/entity/LivingEntity
    //   3430: ifeq -> 3464
    //   3433: aload #42
    //   3435: checkcast net/minecraft/world/entity/LivingEntity
    //   3438: astore #44
    //   3440: aload #44
    //   3442: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   3445: new net/minecraft/world/item/ItemStack
    //   3448: dup
    //   3449: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   3452: invokevirtual get : ()Ljava/lang/Object;
    //   3455: checkcast net/minecraft/world/level/ItemLike
    //   3458: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   3461: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   3464: aload #12
    //   3466: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   3469: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   3472: invokevirtual get : ()Ljava/lang/Object;
    //   3475: if_acmpne -> 3611
    //   3478: aload #12
    //   3480: invokevirtual m_41783_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3483: astore #41
    //   3485: aload #41
    //   3487: ifnull -> 3527
    //   3490: aload #40
    //   3492: instanceof net/minecraft/world/entity/LivingEntity
    //   3495: ifeq -> 3516
    //   3498: aload #40
    //   3500: checkcast net/minecraft/world/entity/LivingEntity
    //   3503: astore #42
    //   3505: aload #42
    //   3507: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   3510: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   3513: goto -> 3519
    //   3516: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3519: aload #41
    //   3521: invokevirtual m_6426_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   3524: invokevirtual m_41751_ : (Lnet/minecraft/nbt/CompoundTag;)V
    //   3527: aload #7
    //   3529: astore #41
    //   3531: aload #41
    //   3533: instanceof net/minecraft/world/entity/player/Player
    //   3536: ifeq -> 3573
    //   3539: aload #41
    //   3541: checkcast net/minecraft/world/entity/player/Player
    //   3544: astore #42
    //   3546: aload #42
    //   3548: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   3551: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   3554: iconst_3
    //   3555: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3558: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   3561: pop
    //   3562: aload #42
    //   3564: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   3567: invokevirtual m_6596_ : ()V
    //   3570: goto -> 3599
    //   3573: aload #41
    //   3575: instanceof net/minecraft/world/entity/LivingEntity
    //   3578: ifeq -> 3599
    //   3581: aload #41
    //   3583: checkcast net/minecraft/world/entity/LivingEntity
    //   3586: astore #43
    //   3588: aload #43
    //   3590: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   3593: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   3596: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   3599: aload #7
    //   3601: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3604: ldc_w 'skill'
    //   3607: dconst_0
    //   3608: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3611: aload #7
    //   3613: instanceof net/minecraft/world/entity/player/Player
    //   3616: ifeq -> 3641
    //   3619: aload #40
    //   3621: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3624: ldc_w 'BaseCursePower'
    //   3627: aload #7
    //   3629: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3632: ldc_w 'cnt10'
    //   3635: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3638: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3641: aload #40
    //   3643: astore #41
    //   3645: aload #41
    //   3647: aload #7
    //   3649: invokevirtual m_146908_ : ()F
    //   3652: invokevirtual m_146922_ : (F)V
    //   3655: aload #41
    //   3657: aload #7
    //   3659: invokevirtual m_146909_ : ()F
    //   3662: invokevirtual m_146926_ : (F)V
    //   3665: aload #41
    //   3667: aload #41
    //   3669: invokevirtual m_146908_ : ()F
    //   3672: invokevirtual m_5618_ : (F)V
    //   3675: aload #41
    //   3677: aload #41
    //   3679: invokevirtual m_146908_ : ()F
    //   3682: invokevirtual m_5616_ : (F)V
    //   3685: aload #41
    //   3687: aload #41
    //   3689: invokevirtual m_146908_ : ()F
    //   3692: putfield f_19859_ : F
    //   3695: aload #41
    //   3697: aload #41
    //   3699: invokevirtual m_146909_ : ()F
    //   3702: putfield f_19860_ : F
    //   3705: aload #41
    //   3707: instanceof net/minecraft/world/entity/LivingEntity
    //   3710: ifeq -> 3740
    //   3713: aload #41
    //   3715: checkcast net/minecraft/world/entity/LivingEntity
    //   3718: astore #42
    //   3720: aload #42
    //   3722: aload #42
    //   3724: invokevirtual m_146908_ : ()F
    //   3727: putfield f_20884_ : F
    //   3730: aload #42
    //   3732: aload #42
    //   3734: invokevirtual m_146908_ : ()F
    //   3737: putfield f_20886_ : F
    //   3740: aload #39
    //   3742: aload #40
    //   3744: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   3747: pop
    //   3748: aload #7
    //   3750: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3753: ldc_w 'TenShadowsTechnique14'
    //   3756: ldc2_w -1.0
    //   3759: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3762: iconst_1
    //   3763: istore #39
    //   3765: aload #7
    //   3767: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   3770: aconst_null
    //   3771: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   3774: iload #39
    //   3776: aload #7
    //   3778: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   3783: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   3786: aload_0
    //   3787: dload_1
    //   3788: dload_3
    //   3789: dload #5
    //   3791: aload #7
    //   3793: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3796: aload #7
    //   3798: instanceof net/mcreator/jujutsucraft/entity/FushiguroMegumiEntity
    //   3801: ifne -> 3812
    //   3804: aload #7
    //   3806: instanceof net/mcreator/jujutsucraft/entity/FushiguroMegumiShibuyaEntity
    //   3809: ifeq -> 3844
    //   3812: aload #7
    //   3814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3817: ldc 'cnt1'
    //   3819: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3822: ldc2_w 125.0
    //   3825: dcmpl
    //   3826: ifle -> 3856
    //   3829: aload #7
    //   3831: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3834: ldc_w 'skill'
    //   3837: dconst_0
    //   3838: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3841: goto -> 3856
    //   3844: aload #7
    //   3846: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3849: ldc_w 'skill'
    //   3852: dconst_0
    //   3853: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3856: aload #7
    //   3858: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   3861: ifeq -> 3972
    //   3864: aload #7
    //   3866: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3869: ldc_w 'flag_agito'
    //   3872: iconst_1
    //   3873: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3876: aload #7
    //   3878: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3881: ldc_w 'TenShadowsTechnique5'
    //   3884: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3887: ldc2_w -1.0
    //   3890: dcmpl
    //   3891: ifeq -> 3908
    //   3894: aload #7
    //   3896: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3899: ldc_w 'TenShadowsTechnique5'
    //   3902: ldc2_w -2.0
    //   3905: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3908: aload #7
    //   3910: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3913: ldc_w 'TenShadowsTechnique9'
    //   3916: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3919: ldc2_w -1.0
    //   3922: dcmpl
    //   3923: ifeq -> 3940
    //   3926: aload #7
    //   3928: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3931: ldc_w 'TenShadowsTechnique9'
    //   3934: ldc2_w -2.0
    //   3937: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3940: aload #7
    //   3942: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3945: ldc_w 'TenShadowsTechnique11'
    //   3948: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3951: ldc2_w -1.0
    //   3954: dcmpl
    //   3955: ifeq -> 3972
    //   3958: aload #7
    //   3960: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3963: ldc_w 'TenShadowsTechnique11'
    //   3966: ldc2_w -2.0
    //   3969: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3972: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #42	-> 0
    //   #43	-> 5
    //   #44	-> 6
    //   #45	-> 9
    //   #46	-> 12
    //   #47	-> 15
    //   #48	-> 19
    //   #49	-> 24
    //   #50	-> 27
    //   #51	-> 30
    //   #52	-> 33
    //   #53	-> 36
    //   #54	-> 39
    //   #55	-> 42
    //   #56	-> 45
    //   #57	-> 48
    //   #58	-> 51
    //   #59	-> 54
    //   #60	-> 57
    //   #61	-> 60
    //   #62	-> 63
    //   #63	-> 85
    //   #64	-> 111
    //   #65	-> 132
    //   #66	-> 166
    //   #67	-> 174
    //   #68	-> 182
    //   #69	-> 197
    //   #70	-> 208
    //   #71	-> 238
    //   #72	-> 267
    //   #73	-> 329
    //   #74	-> 358
    //   #76	-> 369
    //   #78	-> 379
    //   #79	-> 383
    //   #80	-> 393
    //   #81	-> 399
    //   #82	-> 409
    //   #83	-> 419
    //   #84	-> 429
    //   #85	-> 439
    //   #86	-> 454
    //   #87	-> 464
    //   #90	-> 474
    //   #91	-> 490
    //   #92	-> 504
    //   #93	-> 513
    //   #92	-> 568
    //   #94	-> 571
    //   #95	-> 586
    //   #96	-> 595
    //   #95	-> 650
    //   #97	-> 653
    //   #99	-> 669
    //   #100	-> 678
    //   #99	-> 733
    //   #101	-> 736
    //   #102	-> 751
    //   #103	-> 760
    //   #102	-> 815
    //   #104	-> 818
    //   #105	-> 844
    //   #107	-> 871
    //   #108	-> 884
    //   #109	-> 916
    //   #110	-> 947
    //   #111	-> 955
    //   #112	-> 981
    //   #113	-> 1002
    //   #114	-> 1028
    //   #115	-> 1050
    //   #116	-> 1076
    //   #117	-> 1103
    //   #118	-> 1129
    //   #120	-> 1156
    //   #124	-> 1159
    //   #125	-> 1163
    //   #126	-> 1171
    //   #127	-> 1179
    //   #128	-> 1189
    //   #129	-> 1199
    //   #130	-> 1209
    //   #131	-> 1219
    //   #132	-> 1234
    //   #133	-> 1244
    //   #137	-> 1254
    //   #138	-> 1290
    //   #139	-> 1314
    //   #140	-> 1335
    //   #141	-> 1338
    //   #142	-> 1347
    //   #143	-> 1380
    //   #144	-> 1386
    //   #145	-> 1407
    //   #146	-> 1419
    //   #147	-> 1440
    //   #148	-> 1460
    //   #149	-> 1473
    //   #150	-> 1505
    //   #151	-> 1510
    //   #153	-> 1530
    //   #154	-> 1534
    //   #155	-> 1564
    //   #156	-> 1572
    //   #157	-> 1582
    //   #158	-> 1592
    //   #159	-> 1602
    //   #160	-> 1612
    //   #161	-> 1627
    //   #162	-> 1637
    //   #165	-> 1647
    //   #167	-> 1667
    //   #168	-> 1671
    //   #169	-> 1690
    //   #170	-> 1741
    //   #169	-> 1770
    //   #174	-> 1774
    //   #175	-> 1778
    //   #176	-> 1808
    //   #177	-> 1816
    //   #178	-> 1826
    //   #179	-> 1836
    //   #180	-> 1846
    //   #181	-> 1856
    //   #182	-> 1871
    //   #183	-> 1881
    //   #186	-> 1891
    //   #188	-> 1899
    //   #190	-> 1902
    //   #191	-> 1915
    //   #192	-> 1947
    //   #193	-> 1952
    //   #195	-> 1972
    //   #196	-> 1976
    //   #197	-> 2006
    //   #198	-> 2014
    //   #199	-> 2024
    //   #200	-> 2034
    //   #201	-> 2044
    //   #202	-> 2054
    //   #203	-> 2069
    //   #204	-> 2079
    //   #207	-> 2089
    //   #209	-> 2109
    //   #210	-> 2113
    //   #211	-> 2132
    //   #212	-> 2183
    //   #211	-> 2212
    //   #216	-> 2216
    //   #217	-> 2220
    //   #218	-> 2250
    //   #219	-> 2258
    //   #220	-> 2268
    //   #221	-> 2278
    //   #222	-> 2288
    //   #223	-> 2298
    //   #224	-> 2313
    //   #225	-> 2323
    //   #228	-> 2333
    //   #232	-> 2341
    //   #141	-> 2353
    //   #235	-> 2359
    //   #236	-> 2371
    //   #237	-> 2383
    //   #238	-> 2395
    //   #239	-> 2407
    //   #240	-> 2410
    //   #241	-> 2427
    //   #242	-> 2440
    //   #243	-> 2465
    //   #245	-> 2474
    //   #246	-> 2490
    //   #247	-> 2502
    //   #248	-> 2518
    //   #250	-> 2532
    //   #251	-> 2545
    //   #252	-> 2553
    //   #254	-> 2601
    //   #257	-> 2643
    //   #258	-> 2656
    //   #259	-> 2677
    //   #260	-> 2690
    //   #261	-> 2713
    //   #262	-> 2726
    //   #263	-> 2758
    //   #264	-> 2763
    //   #265	-> 2783
    //   #266	-> 2799
    //   #267	-> 2821
    //   #268	-> 2843
    //   #269	-> 2887
    //   #270	-> 2920
    //   #271	-> 2942
    //   #272	-> 2954
    //   #273	-> 2983
    //   #274	-> 3020
    //   #275	-> 3034
    //   #276	-> 3035
    //   #277	-> 3079
    //   #273	-> 3129
    //   #278	-> 3132
    //   #279	-> 3158
    //   #280	-> 3170
    //   #279	-> 3220
    //   #281	-> 3224
    //   #282	-> 3262
    //   #283	-> 3284
    //   #285	-> 3309
    //   #287	-> 3325
    //   #289	-> 3366
    //   #290	-> 3370
    //   #291	-> 3385
    //   #292	-> 3414
    //   #293	-> 3425
    //   #294	-> 3440
    //   #298	-> 3464
    //   #300	-> 3478
    //   #301	-> 3485
    //   #302	-> 3490
    //   #305	-> 3527
    //   #306	-> 3531
    //   #307	-> 3546
    //   #308	-> 3562
    //   #309	-> 3573
    //   #310	-> 3588
    //   #313	-> 3599
    //   #315	-> 3611
    //   #316	-> 3619
    //   #319	-> 3641
    //   #320	-> 3645
    //   #321	-> 3655
    //   #322	-> 3665
    //   #323	-> 3675
    //   #324	-> 3685
    //   #325	-> 3695
    //   #326	-> 3705
    //   #327	-> 3720
    //   #328	-> 3730
    //   #331	-> 3740
    //   #334	-> 3748
    //   #336	-> 3762
    //   #337	-> 3765
    //   #342	-> 3786
    //   #344	-> 3796
    //   #345	-> 3812
    //   #346	-> 3829
    //   #349	-> 3844
    //   #352	-> 3856
    //   #353	-> 3864
    //   #354	-> 3876
    //   #355	-> 3894
    //   #357	-> 3908
    //   #358	-> 3926
    //   #360	-> 3940
    //   #361	-> 3958
    //   #364	-> 3972
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   100	32	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   147	11	39	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   223	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   253	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   282	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   309	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   344	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   454	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   383	91	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   833	38	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   970	32	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1017	33	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1065	38	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1118	38	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   947	209	42	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   884	275	39	_center	Lnet/minecraft/world/phys/Vec3;
    //   916	243	40	_entfound	Ljava/util/List;
    //   1234	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1163	91	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1627	20	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1534	113	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   1671	103	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   1871	20	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1778	113	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   1505	394	41	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1473	426	40	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2069	20	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1976	113	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   2113	103	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   2313	20	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2220	113	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   1947	394	41	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1915	426	40	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1341	1018	39	index0	I
    //   2440	25	39	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2545	98	39	_level	Lnet/minecraft/world/level/Level;
    //   2656	21	39	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2690	23	39	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2874	46	41	_plr101	Lnet/minecraft/server/level/ServerPlayer;
    //   3006	28	43	_livingEntity108	Lnet/minecraft/world/entity/LivingEntity;
    //   3050	28	44	_livingEntity109	Lnet/minecraft/world/entity/LivingEntity;
    //   3094	25	45	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2969	163	42	_livingEntity112	Lnet/minecraft/world/entity/LivingEntity;
    //   3185	25	43	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3147	77	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3340	11	41	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   3385	40	43	_player	Lnet/minecraft/world/entity/player/Player;
    //   3440	24	44	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   3370	94	42	_entity	Lnet/minecraft/world/entity/Entity;
    //   3505	11	42	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   3485	42	41	_nbtTag	Lnet/minecraft/nbt/CompoundTag;
    //   3546	27	42	_player	Lnet/minecraft/world/entity/player/Player;
    //   3588	11	43	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   3531	68	41	_entity	Lnet/minecraft/world/entity/Entity;
    //   3720	20	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3645	95	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   2758	990	40	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2726	1022	39	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   3765	21	39	_setval	Z
    //   0	3973	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3973	1	x	D
    //   0	3973	3	y	D
    //   0	3973	5	z	D
    //   0	3973	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3964	8	logic_a	Z
    //   12	3961	9	logic_b	Z
    //   15	3958	10	flag_a	Z
    //   19	3954	11	STR1	Ljava/lang/String;
    //   24	3949	12	ITEM1	Lnet/minecraft/world/item/ItemStack;
    //   27	3946	13	x_pos	D
    //   30	3943	15	y_pos	D
    //   33	3940	17	z_pos	D
    //   36	3937	19	yaw	D
    //   39	3934	21	picth	D
    //   42	3931	23	yaw_enemy	D
    //   45	3928	25	dis	D
    //   48	3925	27	x_fix	D
    //   51	3922	29	z_fix	D
    //   54	3919	31	num	D
    //   57	3916	33	NUM1	D
    //   60	3913	35	pitch	D
    //   63	3910	37	HP	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   916	243	40	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonMahoragaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */