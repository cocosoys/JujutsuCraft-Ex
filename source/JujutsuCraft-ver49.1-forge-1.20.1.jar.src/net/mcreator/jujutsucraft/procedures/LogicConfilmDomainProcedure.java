package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class LogicConfilmDomainProcedure {
  public static boolean execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 7
    //   5: iconst_0
    //   6: ireturn
    //   7: iconst_0
    //   8: istore #8
    //   10: aconst_null
    //   11: astore #9
    //   13: aload #7
    //   15: instanceof net/minecraft/world/entity/Mob
    //   18: ifeq -> 36
    //   21: aload #7
    //   23: checkcast net/minecraft/world/entity/Mob
    //   26: astore #10
    //   28: aload #10
    //   30: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   33: goto -> 37
    //   36: aconst_null
    //   37: astore #9
    //   39: aload #7
    //   41: instanceof net/minecraft/world/entity/LivingEntity
    //   44: ifeq -> 79
    //   47: aload #7
    //   49: checkcast net/minecraft/world/entity/LivingEntity
    //   52: astore #10
    //   54: aload #10
    //   56: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   59: invokevirtual get : ()Ljava/lang/Object;
    //   62: checkcast net/minecraft/world/effect/MobEffect
    //   65: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   68: ifeq -> 79
    //   71: aload #9
    //   73: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
    //   76: ifne -> 119
    //   79: aload #9
    //   81: instanceof net/minecraft/world/entity/LivingEntity
    //   84: ifeq -> 352
    //   87: aload #9
    //   89: checkcast net/minecraft/world/entity/LivingEntity
    //   92: astore #11
    //   94: aload #11
    //   96: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   99: invokevirtual get : ()Ljava/lang/Object;
    //   102: checkcast net/minecraft/world/effect/MobEffect
    //   105: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   108: ifeq -> 352
    //   111: aload #7
    //   113: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
    //   116: ifeq -> 352
    //   119: aload #9
    //   121: instanceof net/minecraft/world/entity/LivingEntity
    //   124: ifeq -> 411
    //   127: aload #7
    //   129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   132: ldc 'cnt_target'
    //   134: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   137: ldc2_w 600.0
    //   140: dcmpl
    //   141: ifgt -> 161
    //   144: aload #9
    //   146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   149: ldc 'cnt_target'
    //   151: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   154: ldc2_w 600.0
    //   157: dcmpl
    //   158: ifle -> 411
    //   161: aload #7
    //   163: instanceof net/minecraft/world/entity/LivingEntity
    //   166: ifeq -> 193
    //   169: aload #7
    //   171: checkcast net/minecraft/world/entity/LivingEntity
    //   174: astore #12
    //   176: aload #12
    //   178: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   181: invokevirtual get : ()Ljava/lang/Object;
    //   184: checkcast net/minecraft/world/effect/MobEffect
    //   187: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   190: ifne -> 411
    //   193: aload #9
    //   195: instanceof net/minecraft/world/entity/LivingEntity
    //   198: ifeq -> 225
    //   201: aload #9
    //   203: checkcast net/minecraft/world/entity/LivingEntity
    //   206: astore #13
    //   208: aload #13
    //   210: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   213: invokevirtual get : ()Ljava/lang/Object;
    //   216: checkcast net/minecraft/world/effect/MobEffect
    //   219: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   222: ifne -> 411
    //   225: aload #7
    //   227: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   230: ldc 'skill'
    //   232: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   235: dconst_0
    //   236: dcmpl
    //   237: ifne -> 411
    //   240: aload #9
    //   242: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   245: ldc 'skill'
    //   247: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   250: dconst_0
    //   251: dcmpl
    //   252: ifne -> 411
    //   255: aload #9
    //   257: instanceof net/minecraft/world/entity/LivingEntity
    //   260: ifeq -> 346
    //   263: aload #9
    //   265: checkcast net/minecraft/world/entity/LivingEntity
    //   268: astore #14
    //   270: aload #14
    //   272: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   275: invokevirtual get : ()Ljava/lang/Object;
    //   278: checkcast net/minecraft/world/effect/MobEffect
    //   281: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   284: ifeq -> 346
    //   287: aload #9
    //   289: instanceof net/minecraft/world/entity/LivingEntity
    //   292: ifeq -> 339
    //   295: aload #9
    //   297: checkcast net/minecraft/world/entity/LivingEntity
    //   300: astore #15
    //   302: aload #15
    //   304: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   307: invokevirtual get : ()Ljava/lang/Object;
    //   310: checkcast net/minecraft/world/effect/MobEffect
    //   313: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   316: ifeq -> 339
    //   319: aload #15
    //   321: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   324: invokevirtual get : ()Ljava/lang/Object;
    //   327: checkcast net/minecraft/world/effect/MobEffect
    //   330: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   333: invokevirtual m_19557_ : ()I
    //   336: goto -> 340
    //   339: iconst_0
    //   340: sipush #1000
    //   343: if_icmple -> 411
    //   346: iconst_1
    //   347: istore #8
    //   349: goto -> 411
    //   352: aload #7
    //   354: instanceof net/minecraft/world/entity/LivingEntity
    //   357: ifeq -> 404
    //   360: aload #7
    //   362: checkcast net/minecraft/world/entity/LivingEntity
    //   365: astore #12
    //   367: aload #12
    //   369: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   372: invokevirtual get : ()Ljava/lang/Object;
    //   375: checkcast net/minecraft/world/effect/MobEffect
    //   378: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   381: ifeq -> 404
    //   384: aload #12
    //   386: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   389: invokevirtual get : ()Ljava/lang/Object;
    //   392: checkcast net/minecraft/world/effect/MobEffect
    //   395: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   398: invokevirtual m_19564_ : ()I
    //   401: goto -> 405
    //   404: iconst_0
    //   405: ifle -> 411
    //   408: iconst_1
    //   409: istore #8
    //   411: iload #8
    //   413: ifne -> 538
    //   416: aload #9
    //   418: instanceof net/minecraft/world/entity/LivingEntity
    //   421: ifeq -> 522
    //   424: aload #9
    //   426: instanceof net/minecraft/world/entity/LivingEntity
    //   429: ifeq -> 476
    //   432: aload #9
    //   434: checkcast net/minecraft/world/entity/LivingEntity
    //   437: astore #10
    //   439: aload #10
    //   441: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   444: invokevirtual get : ()Ljava/lang/Object;
    //   447: checkcast net/minecraft/world/effect/MobEffect
    //   450: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   453: ifeq -> 476
    //   456: aload #10
    //   458: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   461: invokevirtual get : ()Ljava/lang/Object;
    //   464: checkcast net/minecraft/world/effect/MobEffect
    //   467: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   470: invokevirtual m_19557_ : ()I
    //   473: goto -> 477
    //   476: iconst_0
    //   477: sipush #1000
    //   480: if_icmpgt -> 519
    //   483: aload #9
    //   485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   488: ldc 'select'
    //   490: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   493: dconst_0
    //   494: dcmpl
    //   495: ifne -> 519
    //   498: aload #9
    //   500: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   503: ldc 'skill'
    //   505: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   508: ldc2_w 100.0
    //   511: drem
    //   512: ldc2_w 20.0
    //   515: dcmpl
    //   516: ifne -> 522
    //   519: iconst_1
    //   520: istore #8
    //   522: aload #7
    //   524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   527: ldc 'flag_domain'
    //   529: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   532: ifeq -> 538
    //   535: iconst_1
    //   536: istore #8
    //   538: iload #8
    //   540: ifeq -> 670
    //   543: aload #7
    //   545: instanceof net/minecraft/world/entity/LivingEntity
    //   548: ifeq -> 595
    //   551: aload #7
    //   553: checkcast net/minecraft/world/entity/LivingEntity
    //   556: astore #10
    //   558: aload #10
    //   560: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   563: invokevirtual get : ()Ljava/lang/Object;
    //   566: checkcast net/minecraft/world/effect/MobEffect
    //   569: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   572: ifeq -> 595
    //   575: aload #10
    //   577: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   580: invokevirtual get : ()Ljava/lang/Object;
    //   583: checkcast net/minecraft/world/effect/MobEffect
    //   586: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   589: invokevirtual m_19564_ : ()I
    //   592: goto -> 596
    //   595: iconst_0
    //   596: iconst_2
    //   597: if_icmplt -> 603
    //   600: iconst_0
    //   601: istore #8
    //   603: aload #7
    //   605: instanceof net/minecraft/world/entity/LivingEntity
    //   608: ifeq -> 635
    //   611: aload #7
    //   613: checkcast net/minecraft/world/entity/LivingEntity
    //   616: astore #10
    //   618: aload #10
    //   620: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   623: invokevirtual get : ()Ljava/lang/Object;
    //   626: checkcast net/minecraft/world/effect/MobEffect
    //   629: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   632: ifne -> 667
    //   635: aload #7
    //   637: instanceof net/minecraft/world/entity/LivingEntity
    //   640: ifeq -> 670
    //   643: aload #7
    //   645: checkcast net/minecraft/world/entity/LivingEntity
    //   648: astore #11
    //   650: aload #11
    //   652: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   655: invokevirtual get : ()Ljava/lang/Object;
    //   658: checkcast net/minecraft/world/effect/MobEffect
    //   661: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   664: ifeq -> 670
    //   667: iconst_0
    //   668: istore #8
    //   670: iload #8
    //   672: ifeq -> 698
    //   675: aload #7
    //   677: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   680: aload_0
    //   681: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   684: getfield DomainExpansionRadius : D
    //   687: ldc2_w 4.0
    //   690: dsub
    //   691: dcmpl
    //   692: ifle -> 698
    //   695: iconst_0
    //   696: istore #8
    //   698: iload #8
    //   700: ifeq -> 929
    //   703: aload #7
    //   705: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   708: ldc 'friend_num'
    //   710: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   713: dconst_0
    //   714: dcmpl
    //   715: ifeq -> 929
    //   718: new net/minecraft/world/phys/Vec3
    //   721: dup
    //   722: dload_1
    //   723: dload_3
    //   724: dload #5
    //   726: invokespecial <init> : (DDD)V
    //   729: astore #10
    //   731: aload_0
    //   732: ldc net/minecraft/world/entity/Entity
    //   734: new net/minecraft/world/phys/AABB
    //   737: dup
    //   738: aload #10
    //   740: aload #10
    //   742: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   745: aload_0
    //   746: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   749: getfield DomainExpansionRadius : D
    //   752: ldc2_w 2.0
    //   755: dmul
    //   756: ldc2_w 2.0
    //   759: ddiv
    //   760: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   763: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   768: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   773: astore #11
    //   775: aload #11
    //   777: invokeinterface iterator : ()Ljava/util/Iterator;
    //   782: astore #12
    //   784: aload #12
    //   786: invokeinterface hasNext : ()Z
    //   791: ifeq -> 929
    //   794: aload #12
    //   796: invokeinterface next : ()Ljava/lang/Object;
    //   801: checkcast net/minecraft/world/entity/Entity
    //   804: astore #13
    //   806: aload #7
    //   808: aload #13
    //   810: if_acmpeq -> 926
    //   813: aload #7
    //   815: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   818: ldc 'friend_num'
    //   820: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   823: aload #13
    //   825: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   828: ldc 'friend_num'
    //   830: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   833: dcmpl
    //   834: ifne -> 926
    //   837: aload #13
    //   839: instanceof net/minecraft/world/entity/LivingEntity
    //   842: ifeq -> 869
    //   845: aload #13
    //   847: checkcast net/minecraft/world/entity/LivingEntity
    //   850: astore #14
    //   852: aload #14
    //   854: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   857: invokevirtual get : ()Ljava/lang/Object;
    //   860: checkcast net/minecraft/world/effect/MobEffect
    //   863: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   866: ifne -> 920
    //   869: aload #13
    //   871: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   874: ldc 'skill'
    //   876: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   879: dconst_0
    //   880: dcmpl
    //   881: ifeq -> 926
    //   884: aload #13
    //   886: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   889: ldc 'select'
    //   891: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   894: dconst_0
    //   895: dcmpl
    //   896: ifne -> 920
    //   899: aload #13
    //   901: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   904: ldc 'skill'
    //   906: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   909: ldc2_w 100.0
    //   912: drem
    //   913: ldc2_w 20.0
    //   916: dcmpl
    //   917: ifne -> 926
    //   920: iconst_0
    //   921: istore #8
    //   923: goto -> 929
    //   926: goto -> 784
    //   929: iload #8
    //   931: ifeq -> 945
    //   934: aload #7
    //   936: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   939: ldc 'flag_domain'
    //   941: iconst_0
    //   942: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   945: iload #8
    //   947: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 5
    //   #20	-> 7
    //   #21	-> 10
    //   #22	-> 13
    //   #23	-> 39
    //   #24	-> 87
    //   #25	-> 119
    //   #26	-> 127
    //   #27	-> 161
    //   #28	-> 225
    //   #29	-> 255
    //   #30	-> 287
    //   #31	-> 319
    //   #32	-> 339
    //   #34	-> 346
    //   #41	-> 352
    //   #42	-> 408
    //   #45	-> 411
    //   #46	-> 416
    //   #47	-> 424
    //   #48	-> 485
    //   #49	-> 519
    //   #52	-> 522
    //   #53	-> 535
    //   #56	-> 538
    //   #57	-> 543
    //   #58	-> 600
    //   #60	-> 603
    //   #61	-> 667
    //   #64	-> 670
    //   #65	-> 675
    //   #66	-> 695
    //   #69	-> 698
    //   #70	-> 703
    //   #72	-> 718
    //   #73	-> 731
    //   #74	-> 775
    //   #75	-> 806
    //   #76	-> 813
    //   #77	-> 837
    //   #78	-> 871
    //   #79	-> 920
    //   #80	-> 923
    //   #84	-> 926
    //   #88	-> 929
    //   #89	-> 934
    //   #91	-> 945
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   28	8	10	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   54	25	10	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   94	25	11	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   176	17	12	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   208	17	13	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
    //   302	37	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   270	76	14	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   367	37	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   439	37	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   558	37	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   618	17	10	_livEnt21	Lnet/minecraft/world/entity/LivingEntity;
    //   650	17	11	_livEnt22	Lnet/minecraft/world/entity/LivingEntity;
    //   852	17	14	_livEnt27	Lnet/minecraft/world/entity/LivingEntity;
    //   806	120	13	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   731	198	10	_center	Lnet/minecraft/world/phys/Vec3;
    //   775	154	11	_entfound	Ljava/util/List;
    //   0	948	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	948	1	x	D
    //   0	948	3	y	D
    //   0	948	5	z	D
    //   0	948	7	entity	Lnet/minecraft/world/entity/Entity;
    //   10	938	8	use	Z
    //   13	935	9	target_entity	Lnet/minecraft/world/entity/Entity;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   775	154	11	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicConfilmDomainProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */