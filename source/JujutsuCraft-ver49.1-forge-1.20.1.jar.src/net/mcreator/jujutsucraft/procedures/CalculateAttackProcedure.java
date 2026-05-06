package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class CalculateAttackProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: iconst_0
    //   10: istore #4
    //   12: iconst_0
    //   13: istore #5
    //   15: iconst_0
    //   16: istore #6
    //   18: iconst_0
    //   19: istore #7
    //   21: iconst_0
    //   22: istore #8
    //   24: iconst_0
    //   25: istore #9
    //   27: iconst_0
    //   28: istore #10
    //   30: iconst_0
    //   31: istore #11
    //   33: iconst_0
    //   34: istore #12
    //   36: iconst_0
    //   37: istore #13
    //   39: dconst_0
    //   40: dstore #14
    //   42: dconst_0
    //   43: dstore #16
    //   45: dconst_0
    //   46: dstore #18
    //   48: dconst_0
    //   49: dstore #20
    //   51: dconst_0
    //   52: dstore #22
    //   54: dconst_0
    //   55: dstore #24
    //   57: dconst_0
    //   58: dstore #26
    //   60: dconst_0
    //   61: dstore #28
    //   63: dconst_0
    //   64: dstore #30
    //   66: dconst_0
    //   67: dstore #32
    //   69: dconst_0
    //   70: dstore #34
    //   72: dconst_0
    //   73: dstore #36
    //   75: dconst_0
    //   76: dstore #38
    //   78: aload_1
    //   79: instanceof net/minecraft/world/entity/LivingEntity
    //   82: ifeq -> 112
    //   85: aload_1
    //   86: checkcast net/minecraft/world/entity/LivingEntity
    //   89: astore #40
    //   91: aload #40
    //   93: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   96: invokevirtual get : ()Ljava/lang/Object;
    //   99: checkcast net/minecraft/world/effect/MobEffect
    //   102: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   105: ifeq -> 112
    //   108: iconst_1
    //   109: goto -> 113
    //   112: iconst_0
    //   113: istore #10
    //   115: aload_1
    //   116: instanceof net/minecraft/world/entity/LivingEntity
    //   119: ifeq -> 165
    //   122: aload_1
    //   123: checkcast net/minecraft/world/entity/LivingEntity
    //   126: astore #40
    //   128: aload #40
    //   130: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   133: invokevirtual get : ()Ljava/lang/Object;
    //   136: checkcast net/minecraft/world/effect/MobEffect
    //   139: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   142: ifeq -> 165
    //   145: aload #40
    //   147: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   150: invokevirtual get : ()Ljava/lang/Object;
    //   153: checkcast net/minecraft/world/effect/MobEffect
    //   156: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   159: invokevirtual m_19564_ : ()I
    //   162: goto -> 166
    //   165: iconst_0
    //   166: ifle -> 173
    //   169: iconst_1
    //   170: goto -> 174
    //   173: iconst_0
    //   174: istore #12
    //   176: iload #10
    //   178: ifeq -> 186
    //   181: iload #12
    //   183: ifne -> 230
    //   186: aload_1
    //   187: instanceof net/minecraft/world/entity/LivingEntity
    //   190: ifeq -> 216
    //   193: aload_1
    //   194: checkcast net/minecraft/world/entity/LivingEntity
    //   197: astore #40
    //   199: aload #40
    //   201: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   204: invokevirtual get : ()Ljava/lang/Object;
    //   207: checkcast net/minecraft/world/effect/MobEffect
    //   210: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   213: ifne -> 230
    //   216: aload_1
    //   217: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   220: ldc 'skill'
    //   222: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   225: dconst_0
    //   226: dcmpl
    //   227: ifeq -> 235
    //   230: iconst_0
    //   231: istore_2
    //   232: goto -> 1967
    //   235: aload_1
    //   236: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   239: dstore #22
    //   241: aload_1
    //   242: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   245: dstore #28
    //   247: aload_1
    //   248: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   251: dstore #24
    //   253: dload #24
    //   255: dload #24
    //   257: dmul
    //   258: dload #22
    //   260: dload #28
    //   262: dmul
    //   263: invokestatic sqrt : (D)D
    //   266: dmul
    //   267: dstore #24
    //   269: aload_1
    //   270: invokevirtual m_146908_ : ()F
    //   273: ldc 90.0
    //   275: fadd
    //   276: f2d
    //   277: invokestatic toRadians : (D)D
    //   280: dstore #36
    //   282: aload_1
    //   283: invokevirtual m_146909_ : ()F
    //   286: f2d
    //   287: invokestatic toRadians : (D)D
    //   290: dstore #30
    //   292: ldc2_w 2.5
    //   295: dload #24
    //   297: dmul
    //   298: dstore #38
    //   300: aload_1
    //   301: invokevirtual m_20185_ : ()D
    //   304: dload #36
    //   306: invokestatic cos : (D)D
    //   309: dload #30
    //   311: invokestatic cos : (D)D
    //   314: dmul
    //   315: dload #38
    //   317: dmul
    //   318: dadd
    //   319: dstore #26
    //   321: aload_1
    //   322: invokevirtual m_20186_ : ()D
    //   325: aload_1
    //   326: invokevirtual m_20206_ : ()F
    //   329: f2d
    //   330: ldc2_w 0.75
    //   333: dmul
    //   334: dadd
    //   335: dload #30
    //   337: invokestatic sin : (D)D
    //   340: ldc2_w -1.0
    //   343: dmul
    //   344: dload #38
    //   346: dmul
    //   347: dadd
    //   348: dstore #32
    //   350: aload_1
    //   351: invokevirtual m_20189_ : ()D
    //   354: dload #36
    //   356: invokestatic sin : (D)D
    //   359: dload #30
    //   361: invokestatic cos : (D)D
    //   364: dmul
    //   365: dload #38
    //   367: dmul
    //   368: dadd
    //   369: dstore #34
    //   371: new net/minecraft/world/phys/Vec3
    //   374: dup
    //   375: dload #26
    //   377: dload #32
    //   379: dload #34
    //   381: invokespecial <init> : (DDD)V
    //   384: astore #41
    //   386: aload_0
    //   387: ldc net/minecraft/world/entity/Entity
    //   389: new net/minecraft/world/phys/AABB
    //   392: dup
    //   393: aload #41
    //   395: aload #41
    //   397: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   400: ldc2_w 6.0
    //   403: dload #24
    //   405: dmul
    //   406: ldc2_w 2.0
    //   409: ddiv
    //   410: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   413: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   418: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   423: astore #42
    //   425: aload #42
    //   427: invokeinterface iterator : ()Ljava/util/Iterator;
    //   432: astore #43
    //   434: aload #43
    //   436: invokeinterface hasNext : ()Z
    //   441: ifeq -> 651
    //   444: aload #43
    //   446: invokeinterface next : ()Ljava/lang/Object;
    //   451: checkcast net/minecraft/world/entity/Entity
    //   454: astore #44
    //   456: aload_1
    //   457: aload #44
    //   459: if_acmpeq -> 648
    //   462: aload #44
    //   464: instanceof net/minecraft/world/entity/projectile/Projectile
    //   467: ifeq -> 484
    //   470: aload_1
    //   471: aload #44
    //   473: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   476: ifeq -> 434
    //   479: iconst_1
    //   480: istore_3
    //   481: goto -> 651
    //   484: aload_0
    //   485: aload_1
    //   486: aload #44
    //   488: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   491: istore #4
    //   493: iload #4
    //   495: ifeq -> 648
    //   498: aload_1
    //   499: instanceof net/minecraft/world/entity/LivingEntity
    //   502: ifeq -> 569
    //   505: aload_1
    //   506: checkcast net/minecraft/world/entity/LivingEntity
    //   509: astore #45
    //   511: aload #45
    //   513: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   516: invokevirtual get : ()Ljava/lang/Object;
    //   519: checkcast net/minecraft/world/effect/MobEffect
    //   522: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   525: ifeq -> 569
    //   528: aload_1
    //   529: instanceof net/minecraft/world/entity/LivingEntity
    //   532: ifeq -> 558
    //   535: aload_1
    //   536: checkcast net/minecraft/world/entity/LivingEntity
    //   539: astore #46
    //   541: aload #46
    //   543: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   546: invokevirtual get : ()Ljava/lang/Object;
    //   549: checkcast net/minecraft/world/effect/MobEffect
    //   552: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   555: ifne -> 569
    //   558: aload #44
    //   560: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   563: ifne -> 569
    //   566: goto -> 434
    //   569: aload #44
    //   571: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   574: ldc 'Damage'
    //   576: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   579: dconst_0
    //   580: dcmpl
    //   581: ifle -> 612
    //   584: aload #44
    //   586: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   589: ldc 'skill'
    //   591: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   594: dconst_0
    //   595: dcmpl
    //   596: ifle -> 612
    //   599: aload #44
    //   601: invokevirtual m_6084_ : ()Z
    //   604: ifeq -> 612
    //   607: iconst_1
    //   608: istore_3
    //   609: goto -> 651
    //   612: iload #4
    //   614: ifeq -> 648
    //   617: aload #44
    //   619: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   622: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   625: new net/minecraft/resources/ResourceLocation
    //   628: dup
    //   629: ldc 'forge:ranged_ammo'
    //   631: invokespecial <init> : (Ljava/lang/String;)V
    //   634: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   637: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   640: ifeq -> 648
    //   643: iconst_1
    //   644: istore_3
    //   645: goto -> 651
    //   648: goto -> 434
    //   651: aload_1
    //   652: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   655: dstore #16
    //   657: aload_1
    //   658: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   661: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   664: new net/minecraft/resources/ResourceLocation
    //   667: dup
    //   668: ldc 'jujutsucraft:cant_barrage_attack'
    //   670: invokespecial <init> : (Ljava/lang/String;)V
    //   673: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   676: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   679: ifne -> 746
    //   682: iload #12
    //   684: ifne -> 746
    //   687: aload_1
    //   688: instanceof net/minecraft/world/entity/LivingEntity
    //   691: ifeq -> 737
    //   694: aload_1
    //   695: checkcast net/minecraft/world/entity/LivingEntity
    //   698: astore #41
    //   700: aload #41
    //   702: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SPECIAL : Lnet/minecraftforge/registries/RegistryObject;
    //   705: invokevirtual get : ()Ljava/lang/Object;
    //   708: checkcast net/minecraft/world/effect/MobEffect
    //   711: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   714: ifeq -> 737
    //   717: aload #41
    //   719: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SPECIAL : Lnet/minecraftforge/registries/RegistryObject;
    //   722: invokevirtual get : ()Ljava/lang/Object;
    //   725: checkcast net/minecraft/world/effect/MobEffect
    //   728: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   731: invokevirtual m_19564_ : ()I
    //   734: goto -> 738
    //   737: iconst_0
    //   738: iconst_1
    //   739: if_icmpge -> 746
    //   742: iconst_1
    //   743: goto -> 747
    //   746: iconst_0
    //   747: istore #6
    //   749: aload_1
    //   750: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   753: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   756: new net/minecraft/resources/ResourceLocation
    //   759: dup
    //   760: ldc 'jujutsucraft:jumping_attackable'
    //   762: invokespecial <init> : (Ljava/lang/String;)V
    //   765: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   768: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   771: ifne -> 859
    //   774: aload_1
    //   775: instanceof net/minecraft/world/entity/LivingEntity
    //   778: ifeq -> 824
    //   781: aload_1
    //   782: checkcast net/minecraft/world/entity/LivingEntity
    //   785: astore #42
    //   787: aload #42
    //   789: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   792: invokevirtual get : ()Ljava/lang/Object;
    //   795: checkcast net/minecraft/world/effect/MobEffect
    //   798: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   801: ifeq -> 824
    //   804: aload #42
    //   806: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   809: invokevirtual get : ()Ljava/lang/Object;
    //   812: checkcast net/minecraft/world/effect/MobEffect
    //   815: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   818: invokevirtual m_19564_ : ()I
    //   821: goto -> 825
    //   824: iconst_0
    //   825: iconst_3
    //   826: if_icmpgt -> 859
    //   829: aload_1
    //   830: instanceof net/minecraft/world/entity/LivingEntity
    //   833: ifeq -> 890
    //   836: aload_1
    //   837: checkcast net/minecraft/world/entity/LivingEntity
    //   840: astore #41
    //   842: aload #41
    //   844: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   847: invokevirtual get : ()Ljava/lang/Object;
    //   850: checkcast net/minecraft/world/effect/MobEffect
    //   853: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   856: ifeq -> 890
    //   859: iload #10
    //   861: ifne -> 890
    //   864: dload #16
    //   866: ldc2_w 8.0
    //   869: dcmpl
    //   870: ifle -> 890
    //   873: dload #16
    //   875: ldc2_w 32.0
    //   878: dcmpg
    //   879: ifge -> 890
    //   882: iload_3
    //   883: ifne -> 890
    //   886: iconst_1
    //   887: goto -> 891
    //   890: iconst_0
    //   891: istore #7
    //   893: aload_1
    //   894: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   897: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   900: new net/minecraft/resources/ResourceLocation
    //   903: dup
    //   904: ldc 'jujutsucraft:running_attackable'
    //   906: invokespecial <init> : (Ljava/lang/String;)V
    //   909: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   912: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   915: ifne -> 1033
    //   918: aload_1
    //   919: instanceof net/minecraft/world/entity/LivingEntity
    //   922: ifeq -> 968
    //   925: aload_1
    //   926: checkcast net/minecraft/world/entity/LivingEntity
    //   929: astore #45
    //   931: aload #45
    //   933: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   936: invokevirtual get : ()Ljava/lang/Object;
    //   939: checkcast net/minecraft/world/effect/MobEffect
    //   942: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   945: ifeq -> 968
    //   948: aload #45
    //   950: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   953: invokevirtual get : ()Ljava/lang/Object;
    //   956: checkcast net/minecraft/world/effect/MobEffect
    //   959: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   962: invokevirtual m_19564_ : ()I
    //   965: goto -> 969
    //   968: iconst_0
    //   969: iconst_3
    //   970: if_icmpgt -> 1033
    //   973: aload_1
    //   974: instanceof net/minecraft/world/entity/LivingEntity
    //   977: ifeq -> 1003
    //   980: aload_1
    //   981: checkcast net/minecraft/world/entity/LivingEntity
    //   984: astore #44
    //   986: aload #44
    //   988: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.MYTHICAL_BEAST_AMBER_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   991: invokevirtual get : ()Ljava/lang/Object;
    //   994: checkcast net/minecraft/world/effect/MobEffect
    //   997: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1000: ifne -> 1033
    //   1003: aload_1
    //   1004: instanceof net/minecraft/world/entity/LivingEntity
    //   1007: ifeq -> 1121
    //   1010: aload_1
    //   1011: checkcast net/minecraft/world/entity/LivingEntity
    //   1014: astore #43
    //   1016: aload #43
    //   1018: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1021: invokevirtual get : ()Ljava/lang/Object;
    //   1024: checkcast net/minecraft/world/effect/MobEffect
    //   1027: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1030: ifeq -> 1121
    //   1033: iload #10
    //   1035: ifne -> 1121
    //   1038: aload_1
    //   1039: instanceof net/minecraft/world/entity/LivingEntity
    //   1042: ifeq -> 1088
    //   1045: aload_1
    //   1046: checkcast net/minecraft/world/entity/LivingEntity
    //   1049: astore #42
    //   1051: aload #42
    //   1053: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   1056: invokevirtual get : ()Ljava/lang/Object;
    //   1059: checkcast net/minecraft/world/effect/MobEffect
    //   1062: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1065: ifeq -> 1088
    //   1068: aload #42
    //   1070: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   1073: invokevirtual get : ()Ljava/lang/Object;
    //   1076: checkcast net/minecraft/world/effect/MobEffect
    //   1079: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1082: invokevirtual m_19564_ : ()I
    //   1085: goto -> 1089
    //   1088: iconst_0
    //   1089: iconst_1
    //   1090: if_icmpge -> 1121
    //   1093: aload_1
    //   1094: instanceof net/minecraft/world/entity/LivingEntity
    //   1097: ifeq -> 1117
    //   1100: aload_1
    //   1101: checkcast net/minecraft/world/entity/LivingEntity
    //   1104: astore #41
    //   1106: aload #41
    //   1108: getstatic net/minecraft/world/effect/MobEffects.f_19612_ : Lnet/minecraft/world/effect/MobEffect;
    //   1111: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1114: ifne -> 1121
    //   1117: iconst_1
    //   1118: goto -> 1122
    //   1121: iconst_0
    //   1122: istore #5
    //   1124: aload_1
    //   1125: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1128: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1131: new net/minecraft/resources/ResourceLocation
    //   1134: dup
    //   1135: ldc_w 'jujutsucraft:overhead_attackable'
    //   1138: invokespecial <init> : (Ljava/lang/String;)V
    //   1141: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1144: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1147: ifne -> 1265
    //   1150: aload_1
    //   1151: instanceof net/minecraft/world/entity/LivingEntity
    //   1154: ifeq -> 1200
    //   1157: aload_1
    //   1158: checkcast net/minecraft/world/entity/LivingEntity
    //   1161: astore #43
    //   1163: aload #43
    //   1165: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1168: invokevirtual get : ()Ljava/lang/Object;
    //   1171: checkcast net/minecraft/world/effect/MobEffect
    //   1174: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1177: ifeq -> 1200
    //   1180: aload #43
    //   1182: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1185: invokevirtual get : ()Ljava/lang/Object;
    //   1188: checkcast net/minecraft/world/effect/MobEffect
    //   1191: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1194: invokevirtual m_19564_ : ()I
    //   1197: goto -> 1201
    //   1200: iconst_0
    //   1201: iconst_3
    //   1202: if_icmpgt -> 1265
    //   1205: aload_1
    //   1206: instanceof net/minecraft/world/entity/LivingEntity
    //   1209: ifeq -> 1235
    //   1212: aload_1
    //   1213: checkcast net/minecraft/world/entity/LivingEntity
    //   1216: astore #42
    //   1218: aload #42
    //   1220: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1223: invokevirtual get : ()Ljava/lang/Object;
    //   1226: checkcast net/minecraft/world/effect/MobEffect
    //   1229: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1232: ifne -> 1265
    //   1235: aload_1
    //   1236: instanceof net/minecraft/world/entity/LivingEntity
    //   1239: ifeq -> 1283
    //   1242: aload_1
    //   1243: checkcast net/minecraft/world/entity/LivingEntity
    //   1246: astore #41
    //   1248: aload #41
    //   1250: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1253: invokevirtual get : ()Ljava/lang/Object;
    //   1256: checkcast net/minecraft/world/effect/MobEffect
    //   1259: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1262: ifeq -> 1283
    //   1265: iload #10
    //   1267: ifne -> 1283
    //   1270: dload #16
    //   1272: ldc2_w 8.0
    //   1275: dcmpg
    //   1276: ifge -> 1283
    //   1279: iconst_1
    //   1280: goto -> 1284
    //   1283: iconst_0
    //   1284: istore #8
    //   1286: aload_1
    //   1287: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1290: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1293: new net/minecraft/resources/ResourceLocation
    //   1296: dup
    //   1297: ldc_w 'jujutsucraft:speed_attackable'
    //   1300: invokespecial <init> : (Ljava/lang/String;)V
    //   1303: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1306: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1309: ifeq -> 1322
    //   1312: invokestatic random : ()D
    //   1315: ldc2_w 0.1
    //   1318: dcmpg
    //   1319: iflt -> 1382
    //   1322: aload_1
    //   1323: instanceof net/minecraft/world/entity/LivingEntity
    //   1326: ifeq -> 1352
    //   1329: aload_1
    //   1330: checkcast net/minecraft/world/entity/LivingEntity
    //   1333: astore #42
    //   1335: aload #42
    //   1337: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1340: invokevirtual get : ()Ljava/lang/Object;
    //   1343: checkcast net/minecraft/world/effect/MobEffect
    //   1346: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1349: ifne -> 1382
    //   1352: aload_1
    //   1353: instanceof net/minecraft/world/entity/LivingEntity
    //   1356: ifeq -> 1409
    //   1359: aload_1
    //   1360: checkcast net/minecraft/world/entity/LivingEntity
    //   1363: astore #41
    //   1365: aload #41
    //   1367: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1370: invokevirtual get : ()Ljava/lang/Object;
    //   1373: checkcast net/minecraft/world/effect/MobEffect
    //   1376: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1379: ifeq -> 1409
    //   1382: iload #10
    //   1384: ifne -> 1409
    //   1387: dload #16
    //   1389: ldc2_w 8.0
    //   1392: dcmpl
    //   1393: ifle -> 1409
    //   1396: dload #16
    //   1398: ldc2_w 24.0
    //   1401: dcmpg
    //   1402: ifge -> 1409
    //   1405: iconst_1
    //   1406: goto -> 1410
    //   1409: iconst_0
    //   1410: istore #11
    //   1412: aload_0
    //   1413: aload_1
    //   1414: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   1417: istore #13
    //   1419: iconst_0
    //   1420: istore #41
    //   1422: iload #41
    //   1424: bipush #32
    //   1426: if_icmpge -> 1967
    //   1429: iload #10
    //   1431: ifeq -> 1448
    //   1434: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1437: iconst_1
    //   1438: iconst_3
    //   1439: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   1442: i2d
    //   1443: dstore #14
    //   1445: goto -> 1460
    //   1448: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1451: iconst_1
    //   1452: bipush #7
    //   1454: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   1457: i2d
    //   1458: dstore #14
    //   1460: dload #14
    //   1462: dconst_1
    //   1463: dcmpl
    //   1464: iflt -> 1533
    //   1467: dload #14
    //   1469: ldc2_w 3.0
    //   1472: dcmpg
    //   1473: ifgt -> 1533
    //   1476: dload #14
    //   1478: dconst_1
    //   1479: dcmpl
    //   1480: ifne -> 1507
    //   1483: invokestatic random : ()D
    //   1486: iload #6
    //   1488: ifeq -> 1497
    //   1491: ldc2_w 0.5
    //   1494: goto -> 1500
    //   1497: ldc2_w 0.75
    //   1500: dcmpg
    //   1501: ifge -> 1507
    //   1504: goto -> 1961
    //   1507: dload #14
    //   1509: ldc2_w 2.0
    //   1512: dcmpl
    //   1513: ifne -> 1516
    //   1516: dload #14
    //   1518: ldc2_w 3.0
    //   1521: dcmpl
    //   1522: ifne -> 1533
    //   1525: iload #6
    //   1527: ifne -> 1533
    //   1530: goto -> 1961
    //   1533: dload #14
    //   1535: ldc2_w 4.0
    //   1538: dcmpl
    //   1539: iflt -> 1619
    //   1542: dload #14
    //   1544: ldc2_w 7.0
    //   1547: dcmpg
    //   1548: ifgt -> 1619
    //   1551: dload #14
    //   1553: ldc2_w 4.0
    //   1556: dcmpl
    //   1557: ifne -> 1568
    //   1560: iload #7
    //   1562: ifne -> 1568
    //   1565: goto -> 1961
    //   1568: dload #14
    //   1570: ldc2_w 5.0
    //   1573: dcmpl
    //   1574: ifne -> 1585
    //   1577: iload #5
    //   1579: ifne -> 1585
    //   1582: goto -> 1961
    //   1585: dload #14
    //   1587: ldc2_w 6.0
    //   1590: dcmpl
    //   1591: ifne -> 1602
    //   1594: iload #8
    //   1596: ifne -> 1602
    //   1599: goto -> 1961
    //   1602: dload #14
    //   1604: ldc2_w 7.0
    //   1607: dcmpl
    //   1608: ifne -> 1619
    //   1611: iload #11
    //   1613: ifne -> 1619
    //   1616: goto -> 1961
    //   1619: dload #16
    //   1621: ldc2_w 20.0
    //   1624: dload #24
    //   1626: dmul
    //   1627: dcmpl
    //   1628: ifle -> 1654
    //   1631: dload #14
    //   1633: ldc2_w 4.0
    //   1636: dcmpl
    //   1637: ifeq -> 1649
    //   1640: dload #14
    //   1642: ldc2_w 5.0
    //   1645: dcmpl
    //   1646: ifne -> 1859
    //   1649: iconst_1
    //   1650: istore_2
    //   1651: goto -> 1967
    //   1654: dload #16
    //   1656: ldc2_w 10.0
    //   1659: dload #24
    //   1661: dmul
    //   1662: dcmpl
    //   1663: ifle -> 1698
    //   1666: dload #14
    //   1668: ldc2_w 4.0
    //   1671: dcmpl
    //   1672: ifeq -> 1693
    //   1675: dload #14
    //   1677: ldc2_w 5.0
    //   1680: dcmpl
    //   1681: ifeq -> 1693
    //   1684: dload #14
    //   1686: ldc2_w 7.0
    //   1689: dcmpl
    //   1690: ifne -> 1859
    //   1693: iconst_1
    //   1694: istore_2
    //   1695: goto -> 1967
    //   1698: dload #16
    //   1700: ldc2_w 5.0
    //   1703: dload #24
    //   1705: dmul
    //   1706: dcmpl
    //   1707: ifle -> 1751
    //   1710: dload #14
    //   1712: ldc2_w 4.0
    //   1715: dcmpl
    //   1716: ifeq -> 1746
    //   1719: dload #14
    //   1721: ldc2_w 5.0
    //   1724: dcmpl
    //   1725: ifeq -> 1746
    //   1728: dload #14
    //   1730: ldc2_w 6.0
    //   1733: dcmpl
    //   1734: ifeq -> 1746
    //   1737: dload #14
    //   1739: ldc2_w 7.0
    //   1742: dcmpl
    //   1743: ifne -> 1859
    //   1746: iconst_1
    //   1747: istore_2
    //   1748: goto -> 1967
    //   1751: dload #16
    //   1753: ldc2_w 2.5
    //   1756: dload #24
    //   1758: dmul
    //   1759: dcmpl
    //   1760: ifle -> 1811
    //   1763: dload #14
    //   1765: dconst_1
    //   1766: dcmpl
    //   1767: ifeq -> 1806
    //   1770: dload #14
    //   1772: ldc2_w 2.0
    //   1775: dcmpl
    //   1776: ifeq -> 1806
    //   1779: dload #14
    //   1781: ldc2_w 3.0
    //   1784: dcmpl
    //   1785: ifeq -> 1806
    //   1788: dload #14
    //   1790: ldc2_w 5.0
    //   1793: dcmpl
    //   1794: ifeq -> 1806
    //   1797: dload #14
    //   1799: ldc2_w 6.0
    //   1802: dcmpl
    //   1803: ifne -> 1859
    //   1806: iconst_1
    //   1807: istore_2
    //   1808: goto -> 1967
    //   1811: dload #14
    //   1813: dconst_1
    //   1814: dcmpl
    //   1815: ifeq -> 1854
    //   1818: dload #14
    //   1820: ldc2_w 2.0
    //   1823: dcmpl
    //   1824: ifeq -> 1854
    //   1827: dload #14
    //   1829: ldc2_w 3.0
    //   1832: dcmpl
    //   1833: ifeq -> 1854
    //   1836: dload #14
    //   1838: ldc2_w 5.0
    //   1841: dcmpl
    //   1842: ifeq -> 1854
    //   1845: dload #14
    //   1847: ldc2_w 6.0
    //   1850: dcmpl
    //   1851: ifne -> 1859
    //   1854: iconst_1
    //   1855: istore_2
    //   1856: goto -> 1967
    //   1859: iload_3
    //   1860: ifeq -> 1908
    //   1863: dload #14
    //   1865: ldc2_w 3.0
    //   1868: dcmpl
    //   1869: ifeq -> 1885
    //   1872: invokestatic random : ()D
    //   1875: ldc2_w 0.75
    //   1878: dcmpg
    //   1879: ifge -> 1885
    //   1882: goto -> 1961
    //   1885: dload #14
    //   1887: ldc2_w 2.0
    //   1890: dcmpl
    //   1891: ifeq -> 1961
    //   1894: dload #14
    //   1896: ldc2_w 4.0
    //   1899: dcmpl
    //   1900: ifeq -> 1961
    //   1903: iconst_1
    //   1904: istore_2
    //   1905: goto -> 1967
    //   1908: iload #13
    //   1910: ifeq -> 1961
    //   1913: dload #16
    //   1915: ldc2_w 6.0
    //   1918: dcmpl
    //   1919: ifle -> 1961
    //   1922: dload #16
    //   1924: ldc2_w 24.0
    //   1927: dcmpg
    //   1928: ifge -> 1961
    //   1931: dload #14
    //   1933: dconst_1
    //   1934: dcmpl
    //   1935: ifeq -> 1956
    //   1938: dload #14
    //   1940: ldc2_w 2.0
    //   1943: dcmpl
    //   1944: ifeq -> 1956
    //   1947: dload #14
    //   1949: ldc2_w 3.0
    //   1952: dcmpl
    //   1953: ifne -> 1961
    //   1956: iconst_1
    //   1957: istore_2
    //   1958: goto -> 1967
    //   1961: iinc #41, 1
    //   1964: goto -> 1422
    //   1967: iload_2
    //   1968: ifeq -> 2571
    //   1971: aload_1
    //   1972: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1975: ldc_w 'cnt_x'
    //   1978: aload_1
    //   1979: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1982: ldc_w 'cnt_x'
    //   1985: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1988: dconst_0
    //   1989: invokestatic max : (DD)D
    //   1992: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1995: dload #14
    //   1997: dconst_1
    //   1998: dcmpl
    //   1999: ifne -> 2013
    //   2002: ldc2_w 5.0
    //   2005: dstore #18
    //   2007: dconst_1
    //   2008: dstore #20
    //   2010: goto -> 2130
    //   2013: dload #14
    //   2015: ldc2_w 2.0
    //   2018: dcmpl
    //   2019: ifne -> 2033
    //   2022: ldc2_w 15.0
    //   2025: dstore #18
    //   2027: dconst_1
    //   2028: dstore #20
    //   2030: goto -> 2130
    //   2033: dload #14
    //   2035: ldc2_w 3.0
    //   2038: dcmpl
    //   2039: ifne -> 2053
    //   2042: ldc2_w 20.0
    //   2045: dstore #18
    //   2047: dconst_1
    //   2048: dstore #20
    //   2050: goto -> 2130
    //   2053: dload #14
    //   2055: ldc2_w 4.0
    //   2058: dcmpl
    //   2059: ifne -> 2073
    //   2062: ldc2_w 100.0
    //   2065: dstore #18
    //   2067: dconst_0
    //   2068: dstore #20
    //   2070: goto -> 2130
    //   2073: dload #14
    //   2075: ldc2_w 5.0
    //   2078: dcmpl
    //   2079: ifne -> 2093
    //   2082: ldc2_w 200.0
    //   2085: dstore #18
    //   2087: dconst_0
    //   2088: dstore #20
    //   2090: goto -> 2130
    //   2093: dload #14
    //   2095: ldc2_w 6.0
    //   2098: dcmpl
    //   2099: ifne -> 2113
    //   2102: ldc2_w 50.0
    //   2105: dstore #18
    //   2107: dconst_0
    //   2108: dstore #20
    //   2110: goto -> 2130
    //   2113: dload #14
    //   2115: ldc2_w 7.0
    //   2118: dcmpl
    //   2119: ifne -> 2130
    //   2122: ldc2_w 50.0
    //   2125: dstore #18
    //   2127: dconst_0
    //   2128: dstore #20
    //   2130: aload_1
    //   2131: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2134: aload_1
    //   2135: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2138: ldc 'skill'
    //   2140: ldc2_w 4199.0
    //   2143: dload #14
    //   2145: dadd
    //   2146: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2149: aload_1
    //   2150: instanceof net/minecraft/world/entity/LivingEntity
    //   2153: ifeq -> 2201
    //   2156: aload_1
    //   2157: checkcast net/minecraft/world/entity/LivingEntity
    //   2160: astore #40
    //   2162: aload #40
    //   2164: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2167: invokevirtual m_5776_ : ()Z
    //   2170: ifne -> 2201
    //   2173: aload #40
    //   2175: new net/minecraft/world/effect/MobEffectInstance
    //   2178: dup
    //   2179: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2182: invokevirtual get : ()Ljava/lang/Object;
    //   2185: checkcast net/minecraft/world/effect/MobEffect
    //   2188: ldc_w 2147483647
    //   2191: iconst_0
    //   2192: iconst_0
    //   2193: iconst_0
    //   2194: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2197: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2200: pop
    //   2201: dload #20
    //   2203: dconst_0
    //   2204: dcmpl
    //   2205: ifle -> 2399
    //   2208: aload_1
    //   2209: instanceof net/minecraft/world/entity/LivingEntity
    //   2212: ifeq -> 2232
    //   2215: aload_1
    //   2216: checkcast net/minecraft/world/entity/LivingEntity
    //   2219: astore #40
    //   2221: aload #40
    //   2223: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2226: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2229: goto -> 2235
    //   2232: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2235: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2238: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_BODY_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
    //   2241: invokevirtual get : ()Ljava/lang/Object;
    //   2244: if_acmpne -> 2255
    //   2247: dload #18
    //   2249: ldc2_w 0.5
    //   2252: dmul
    //   2253: dstore #18
    //   2255: aload_1
    //   2256: instanceof net/minecraft/world/entity/LivingEntity
    //   2259: ifeq -> 2341
    //   2262: aload_1
    //   2263: checkcast net/minecraft/world/entity/LivingEntity
    //   2266: astore #40
    //   2268: aload #40
    //   2270: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2273: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22283_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2276: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2279: ifeq -> 2341
    //   2282: dload #18
    //   2284: ldc2_w 20.0
    //   2287: ldc2_w 1.7
    //   2290: aload_1
    //   2291: instanceof net/minecraft/world/entity/LivingEntity
    //   2294: ifeq -> 2331
    //   2297: aload_1
    //   2298: checkcast net/minecraft/world/entity/LivingEntity
    //   2301: astore #41
    //   2303: aload #41
    //   2305: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2308: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22283_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2311: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2314: ifeq -> 2331
    //   2317: aload #41
    //   2319: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22283_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2322: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2325: invokevirtual m_22135_ : ()D
    //   2328: goto -> 2332
    //   2331: dconst_0
    //   2332: dsub
    //   2333: dconst_0
    //   2334: invokestatic max : (DD)D
    //   2337: dmul
    //   2338: dadd
    //   2339: dstore #18
    //   2341: aload_1
    //   2342: instanceof net/minecraft/world/entity/LivingEntity
    //   2345: ifeq -> 2396
    //   2348: aload_1
    //   2349: checkcast net/minecraft/world/entity/LivingEntity
    //   2352: astore #40
    //   2354: aload #40
    //   2356: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2359: invokevirtual m_5776_ : ()Z
    //   2362: ifne -> 2396
    //   2365: aload #40
    //   2367: new net/minecraft/world/effect/MobEffectInstance
    //   2370: dup
    //   2371: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   2374: invokevirtual get : ()Ljava/lang/Object;
    //   2377: checkcast net/minecraft/world/effect/MobEffect
    //   2380: dload #18
    //   2382: invokestatic round : (D)J
    //   2385: l2i
    //   2386: iconst_1
    //   2387: iconst_0
    //   2388: iconst_0
    //   2389: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2392: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2395: pop
    //   2396: goto -> 2454
    //   2399: aload_1
    //   2400: instanceof net/minecraft/world/entity/LivingEntity
    //   2403: ifeq -> 2454
    //   2406: aload_1
    //   2407: checkcast net/minecraft/world/entity/LivingEntity
    //   2410: astore #40
    //   2412: aload #40
    //   2414: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2417: invokevirtual m_5776_ : ()Z
    //   2420: ifne -> 2454
    //   2423: aload #40
    //   2425: new net/minecraft/world/effect/MobEffectInstance
    //   2428: dup
    //   2429: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   2432: invokevirtual get : ()Ljava/lang/Object;
    //   2435: checkcast net/minecraft/world/effect/MobEffect
    //   2438: dload #18
    //   2440: invokestatic round : (D)J
    //   2443: l2i
    //   2444: iconst_0
    //   2445: iconst_0
    //   2446: iconst_0
    //   2447: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2450: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2453: pop
    //   2454: aload_1
    //   2455: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2458: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2461: new net/minecraft/resources/ResourceLocation
    //   2464: dup
    //   2465: ldc_w 'jujutsucraft:can_use_domain_amplification'
    //   2468: invokespecial <init> : (Ljava/lang/String;)V
    //   2471: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2474: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2477: ifeq -> 2595
    //   2480: aload_1
    //   2481: instanceof net/minecraft/world/entity/Mob
    //   2484: ifeq -> 2501
    //   2487: aload_1
    //   2488: checkcast net/minecraft/world/entity/Mob
    //   2491: astore #40
    //   2493: aload #40
    //   2495: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2498: goto -> 2502
    //   2501: aconst_null
    //   2502: astore #42
    //   2504: aload #42
    //   2506: instanceof net/minecraft/world/entity/LivingEntity
    //   2509: ifeq -> 2568
    //   2512: aload #42
    //   2514: checkcast net/minecraft/world/entity/LivingEntity
    //   2517: astore #41
    //   2519: aload #41
    //   2521: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   2524: invokevirtual get : ()Ljava/lang/Object;
    //   2527: checkcast net/minecraft/world/effect/MobEffect
    //   2530: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2533: ifeq -> 2568
    //   2536: aload_1
    //   2537: instanceof net/minecraft/world/entity/LivingEntity
    //   2540: ifeq -> 2564
    //   2543: aload_1
    //   2544: checkcast net/minecraft/world/entity/LivingEntity
    //   2547: astore #42
    //   2549: aload #42
    //   2551: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   2554: invokevirtual get : ()Ljava/lang/Object;
    //   2557: checkcast net/minecraft/world/effect/MobEffect
    //   2560: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2563: pop
    //   2564: aload_1
    //   2565: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2568: goto -> 2595
    //   2571: aload_1
    //   2572: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2575: ldc_w 'cnt_x'
    //   2578: aload_1
    //   2579: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2582: ldc_w 'cnt_x'
    //   2585: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2588: dconst_0
    //   2589: invokestatic max : (DD)D
    //   2592: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2595: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 4
    //   #30	-> 5
    //   #31	-> 7
    //   #32	-> 9
    //   #33	-> 12
    //   #34	-> 15
    //   #35	-> 18
    //   #36	-> 21
    //   #37	-> 24
    //   #38	-> 27
    //   #39	-> 30
    //   #40	-> 33
    //   #41	-> 36
    //   #42	-> 39
    //   #43	-> 42
    //   #44	-> 45
    //   #45	-> 48
    //   #46	-> 51
    //   #47	-> 54
    //   #48	-> 57
    //   #49	-> 60
    //   #50	-> 63
    //   #51	-> 66
    //   #52	-> 69
    //   #53	-> 72
    //   #54	-> 75
    //   #55	-> 78
    //   #56	-> 115
    //   #57	-> 176
    //   #58	-> 230
    //   #60	-> 235
    //   #61	-> 241
    //   #62	-> 247
    //   #63	-> 253
    //   #64	-> 269
    //   #65	-> 282
    //   #66	-> 292
    //   #67	-> 300
    //   #68	-> 321
    //   #69	-> 350
    //   #71	-> 371
    //   #72	-> 386
    //   #73	-> 425
    //   #74	-> 456
    //   #75	-> 462
    //   #76	-> 470
    //   #77	-> 479
    //   #78	-> 481
    //   #82	-> 484
    //   #83	-> 493
    //   #84	-> 498
    //   #85	-> 535
    //   #86	-> 558
    //   #87	-> 566
    //   #90	-> 569
    //   #91	-> 607
    //   #92	-> 609
    //   #94	-> 612
    //   #95	-> 643
    //   #96	-> 645
    //   #100	-> 648
    //   #102	-> 651
    //   #104	-> 657
    //   #103	-> 658
    //   #104	-> 687
    //   #107	-> 749
    //   #105	-> 750
    //   #106	-> 774
    //   #107	-> 836
    //   #113	-> 893
    //   #108	-> 894
    //   #109	-> 918
    //   #110	-> 980
    //   #111	-> 1010
    //   #112	-> 1038
    //   #113	-> 1100
    //   #117	-> 1124
    //   #114	-> 1125
    //   #115	-> 1150
    //   #116	-> 1212
    //   #117	-> 1242
    //   #120	-> 1286
    //   #118	-> 1287
    //   #119	-> 1329
    //   #120	-> 1359
    //   #121	-> 1412
    //   #122	-> 1419
    //   #123	-> 1429
    //   #124	-> 1434
    //   #126	-> 1448
    //   #128	-> 1460
    //   #129	-> 1476
    //   #130	-> 1504
    //   #132	-> 1507
    //   #135	-> 1516
    //   #136	-> 1530
    //   #139	-> 1533
    //   #140	-> 1551
    //   #141	-> 1565
    //   #143	-> 1568
    //   #144	-> 1582
    //   #146	-> 1585
    //   #147	-> 1599
    //   #149	-> 1602
    //   #150	-> 1616
    //   #153	-> 1619
    //   #154	-> 1631
    //   #155	-> 1649
    //   #156	-> 1651
    //   #158	-> 1654
    //   #159	-> 1666
    //   #160	-> 1693
    //   #161	-> 1695
    //   #163	-> 1698
    //   #164	-> 1710
    //   #165	-> 1746
    //   #166	-> 1748
    //   #168	-> 1751
    //   #169	-> 1763
    //   #170	-> 1806
    //   #171	-> 1808
    //   #174	-> 1811
    //   #175	-> 1854
    //   #176	-> 1856
    //   #179	-> 1859
    //   #180	-> 1863
    //   #181	-> 1872
    //   #182	-> 1882
    //   #185	-> 1885
    //   #186	-> 1903
    //   #187	-> 1905
    //   #190	-> 1908
    //   #191	-> 1913
    //   #192	-> 1931
    //   #193	-> 1956
    //   #194	-> 1958
    //   #122	-> 1961
    //   #201	-> 1967
    //   #202	-> 1971
    //   #203	-> 1995
    //   #204	-> 2002
    //   #205	-> 2007
    //   #206	-> 2013
    //   #207	-> 2022
    //   #208	-> 2027
    //   #209	-> 2033
    //   #210	-> 2042
    //   #211	-> 2047
    //   #212	-> 2053
    //   #213	-> 2062
    //   #214	-> 2067
    //   #215	-> 2073
    //   #216	-> 2082
    //   #217	-> 2087
    //   #218	-> 2093
    //   #219	-> 2102
    //   #220	-> 2107
    //   #221	-> 2113
    //   #222	-> 2122
    //   #223	-> 2127
    //   #225	-> 2130
    //   #226	-> 2134
    //   #227	-> 2149
    //   #228	-> 2173
    //   #229	-> 2201
    //   #230	-> 2208
    //   #231	-> 2247
    //   #233	-> 2255
    //   #235	-> 2282
    //   #237	-> 2341
    //   #238	-> 2365
    //   #240	-> 2399
    //   #241	-> 2423
    //   #243	-> 2454
    //   #244	-> 2480
    //   #245	-> 2536
    //   #246	-> 2549
    //   #247	-> 2564
    //   #251	-> 2571
    //   #253	-> 2595
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   91	21	40	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   128	37	40	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   199	17	40	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   541	17	46	_livEnt13	Lnet/minecraft/world/entity/LivingEntity;
    //   511	58	45	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   456	192	44	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   386	265	41	_center	Lnet/minecraft/world/phys/Vec3;
    //   425	226	42	_entfound	Ljava/util/List;
    //   700	37	41	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   787	37	42	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   842	17	41	_livEnt23	Lnet/minecraft/world/entity/LivingEntity;
    //   931	37	45	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   986	17	44	_livEnt26	Lnet/minecraft/world/entity/LivingEntity;
    //   1016	17	43	_livEnt27	Lnet/minecraft/world/entity/LivingEntity;
    //   1051	37	42	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1106	11	41	_livEnt29	Lnet/minecraft/world/entity/LivingEntity;
    //   1163	37	43	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1218	17	42	_livEnt32	Lnet/minecraft/world/entity/LivingEntity;
    //   1248	17	41	_livEnt33	Lnet/minecraft/world/entity/LivingEntity;
    //   1335	17	42	_livEnt35	Lnet/minecraft/world/entity/LivingEntity;
    //   1365	17	41	_livEnt36	Lnet/minecraft/world/entity/LivingEntity;
    //   1422	545	41	index0	I
    //   2162	39	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2221	11	40	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2303	28	41	_livingEntity46	Lnet/minecraft/world/entity/LivingEntity;
    //   2268	73	40	_livingEntity45	Lnet/minecraft/world/entity/LivingEntity;
    //   2354	42	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2412	42	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2493	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2549	15	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2519	49	41	_livEnt51	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2596	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2596	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2589	2	success	Z
    //   9	2587	3	danger	Z
    //   12	2584	4	logic_attack	Z
    //   15	2581	5	can_run_attack	Z
    //   18	2578	6	can_bullet_attack	Z
    //   21	2575	7	can_jump_attack	Z
    //   24	2572	8	can_overhead_attack	Z
    //   27	2569	9	can_swim_attack	Z
    //   30	2566	10	cooltime_combat	Z
    //   33	2563	11	can_speed_attack	Z
    //   36	2560	12	cooltime_default	Z
    //   39	2557	13	logic_rifle	Z
    //   42	2554	14	rnd	D
    //   45	2551	16	distance1	D
    //   48	2548	18	ticks	D
    //   51	2545	20	level	D
    //   54	2542	22	weapon_size	D
    //   57	2539	24	range	D
    //   60	2536	26	x_pos	D
    //   63	2533	28	attack_reach	D
    //   66	2530	30	pitch	D
    //   69	2527	32	y_pos	D
    //   72	2524	34	z_pos	D
    //   75	2521	36	yaw	D
    //   78	2518	38	dis	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   425	226	42	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CalculateAttackProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */