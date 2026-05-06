package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.entity.CrowEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIMeiMeiProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: aload #7
    //   17: invokevirtual m_6084_ : ()Z
    //   20: ifeq -> 909
    //   23: aload_0
    //   24: dload_1
    //   25: dload_3
    //   26: dload #5
    //   28: aload #7
    //   30: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   33: aload #7
    //   35: instanceof net/minecraft/world/entity/LivingEntity
    //   38: ifeq -> 59
    //   41: aload #7
    //   43: checkcast net/minecraft/world/entity/LivingEntity
    //   46: astore #14
    //   48: aload #14
    //   50: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   53: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   56: ifne -> 107
    //   59: aload #7
    //   61: instanceof net/minecraft/world/entity/LivingEntity
    //   64: ifeq -> 107
    //   67: aload #7
    //   69: checkcast net/minecraft/world/entity/LivingEntity
    //   72: astore #15
    //   74: aload #15
    //   76: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   79: invokevirtual m_5776_ : ()Z
    //   82: ifne -> 107
    //   85: aload #15
    //   87: new net/minecraft/world/effect/MobEffectInstance
    //   90: dup
    //   91: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   94: ldc 2147483647
    //   96: bipush #11
    //   98: iconst_0
    //   99: iconst_0
    //   100: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   103: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   106: pop
    //   107: aload #7
    //   109: instanceof net/minecraft/world/entity/LivingEntity
    //   112: ifeq -> 133
    //   115: aload #7
    //   117: checkcast net/minecraft/world/entity/LivingEntity
    //   120: astore #14
    //   122: aload #14
    //   124: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   127: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   130: ifne -> 180
    //   133: aload #7
    //   135: instanceof net/minecraft/world/entity/LivingEntity
    //   138: ifeq -> 180
    //   141: aload #7
    //   143: checkcast net/minecraft/world/entity/LivingEntity
    //   146: astore #15
    //   148: aload #15
    //   150: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   153: invokevirtual m_5776_ : ()Z
    //   156: ifne -> 180
    //   159: aload #15
    //   161: new net/minecraft/world/effect/MobEffectInstance
    //   164: dup
    //   165: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   168: ldc 2147483647
    //   170: iconst_3
    //   171: iconst_0
    //   172: iconst_0
    //   173: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   176: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   179: pop
    //   180: aload #7
    //   182: instanceof net/minecraft/world/entity/Mob
    //   185: ifeq -> 203
    //   188: aload #7
    //   190: checkcast net/minecraft/world/entity/Mob
    //   193: astore #14
    //   195: aload #14
    //   197: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   200: goto -> 204
    //   203: aconst_null
    //   204: instanceof net/minecraft/world/entity/LivingEntity
    //   207: ifeq -> 898
    //   210: aload #7
    //   212: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   215: ldc 'cnt_x'
    //   217: aload #7
    //   219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   222: ldc 'cnt_x'
    //   224: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   227: dconst_1
    //   228: dadd
    //   229: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   232: aload #7
    //   234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   237: ldc 'cnt_x'
    //   239: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   242: ldc2_w 10.0
    //   245: dcmpl
    //   246: ifle -> 909
    //   249: aload #7
    //   251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   254: ldc 'skill'
    //   256: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   259: dconst_0
    //   260: dcmpl
    //   261: ifne -> 909
    //   264: aload #7
    //   266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   269: ldc 'cnt_x'
    //   271: dconst_0
    //   272: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   275: aload #7
    //   277: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   280: aload #7
    //   282: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   285: dstore #10
    //   287: invokestatic random : ()D
    //   290: ldc2_w 0.5
    //   293: dcmpl
    //   294: ifle -> 471
    //   297: aload #7
    //   299: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   302: ifeq -> 471
    //   305: aload_0
    //   306: ldc net/mcreator/jujutsucraft/entity/CrowEntity
    //   308: new net/minecraft/world/phys/Vec3
    //   311: dup
    //   312: dload_1
    //   313: dload_3
    //   314: dload #5
    //   316: invokespecial <init> : (DDD)V
    //   319: ldc2_w 48.0
    //   322: ldc2_w 48.0
    //   325: ldc2_w 48.0
    //   328: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
    //   331: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   336: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   341: invokeinterface isEmpty : ()Z
    //   346: ifne -> 471
    //   349: aload #7
    //   351: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   354: ldc 'skill'
    //   356: ldc2_w 1115.0
    //   359: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   362: aload #7
    //   364: instanceof net/minecraft/world/entity/LivingEntity
    //   367: ifeq -> 415
    //   370: aload #7
    //   372: checkcast net/minecraft/world/entity/LivingEntity
    //   375: astore #17
    //   377: aload #17
    //   379: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   382: invokevirtual m_5776_ : ()Z
    //   385: ifne -> 415
    //   388: aload #17
    //   390: new net/minecraft/world/effect/MobEffectInstance
    //   393: dup
    //   394: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   397: invokevirtual get : ()Ljava/lang/Object;
    //   400: checkcast net/minecraft/world/effect/MobEffect
    //   403: bipush #100
    //   405: iconst_0
    //   406: iconst_0
    //   407: iconst_0
    //   408: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   411: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   414: pop
    //   415: aload #7
    //   417: instanceof net/minecraft/world/entity/LivingEntity
    //   420: ifeq -> 468
    //   423: aload #7
    //   425: checkcast net/minecraft/world/entity/LivingEntity
    //   428: astore #17
    //   430: aload #17
    //   432: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   435: invokevirtual m_5776_ : ()Z
    //   438: ifne -> 468
    //   441: aload #17
    //   443: new net/minecraft/world/effect/MobEffectInstance
    //   446: dup
    //   447: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   450: invokevirtual get : ()Ljava/lang/Object;
    //   453: checkcast net/minecraft/world/effect/MobEffect
    //   456: ldc 2147483647
    //   458: iconst_0
    //   459: iconst_0
    //   460: iconst_0
    //   461: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   464: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   467: pop
    //   468: goto -> 841
    //   471: aload #7
    //   473: instanceof net/minecraft/world/entity/LivingEntity
    //   476: ifeq -> 503
    //   479: aload #7
    //   481: checkcast net/minecraft/world/entity/LivingEntity
    //   484: astore #15
    //   486: aload #15
    //   488: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   491: invokevirtual get : ()Ljava/lang/Object;
    //   494: checkcast net/minecraft/world/effect/MobEffect
    //   497: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   500: ifne -> 653
    //   503: invokestatic random : ()D
    //   506: ldc2_w 0.2
    //   509: dcmpg
    //   510: ifge -> 653
    //   513: dload #10
    //   515: ldc2_w 8.0
    //   518: dcmpg
    //   519: ifge -> 653
    //   522: aload #7
    //   524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   527: ldc 'skill'
    //   529: ldc 1106.0
    //   531: invokestatic round : (F)I
    //   534: i2d
    //   535: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   538: ldc2_w 50.0
    //   541: dstore #12
    //   543: aload #7
    //   545: instanceof net/minecraft/world/entity/LivingEntity
    //   548: ifeq -> 596
    //   551: aload #7
    //   553: checkcast net/minecraft/world/entity/LivingEntity
    //   556: astore #17
    //   558: aload #17
    //   560: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   563: invokevirtual m_5776_ : ()Z
    //   566: ifne -> 596
    //   569: aload #17
    //   571: new net/minecraft/world/effect/MobEffectInstance
    //   574: dup
    //   575: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   578: invokevirtual get : ()Ljava/lang/Object;
    //   581: checkcast net/minecraft/world/effect/MobEffect
    //   584: ldc 2147483647
    //   586: iconst_0
    //   587: iconst_0
    //   588: iconst_0
    //   589: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   592: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   595: pop
    //   596: aload #7
    //   598: instanceof net/minecraft/world/entity/LivingEntity
    //   601: ifeq -> 650
    //   604: aload #7
    //   606: checkcast net/minecraft/world/entity/LivingEntity
    //   609: astore #17
    //   611: aload #17
    //   613: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   616: invokevirtual m_5776_ : ()Z
    //   619: ifne -> 650
    //   622: aload #17
    //   624: new net/minecraft/world/effect/MobEffectInstance
    //   627: dup
    //   628: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   631: invokevirtual get : ()Ljava/lang/Object;
    //   634: checkcast net/minecraft/world/effect/MobEffect
    //   637: dload #12
    //   639: d2i
    //   640: iconst_0
    //   641: iconst_0
    //   642: iconst_0
    //   643: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   646: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   649: pop
    //   650: goto -> 841
    //   653: aload #7
    //   655: instanceof net/minecraft/world/entity/LivingEntity
    //   658: ifeq -> 685
    //   661: aload #7
    //   663: checkcast net/minecraft/world/entity/LivingEntity
    //   666: astore #16
    //   668: aload #16
    //   670: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   673: invokevirtual get : ()Ljava/lang/Object;
    //   676: checkcast net/minecraft/world/effect/MobEffect
    //   679: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   682: ifne -> 835
    //   685: invokestatic random : ()D
    //   688: ldc2_w 0.2
    //   691: dcmpg
    //   692: ifge -> 835
    //   695: dload #10
    //   697: ldc2_w 12.0
    //   700: dcmpg
    //   701: ifge -> 835
    //   704: aload #7
    //   706: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   709: ldc 'skill'
    //   711: ldc 1107.0
    //   713: invokestatic round : (F)I
    //   716: i2d
    //   717: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   720: ldc2_w 50.0
    //   723: dstore #12
    //   725: aload #7
    //   727: instanceof net/minecraft/world/entity/LivingEntity
    //   730: ifeq -> 778
    //   733: aload #7
    //   735: checkcast net/minecraft/world/entity/LivingEntity
    //   738: astore #17
    //   740: aload #17
    //   742: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   745: invokevirtual m_5776_ : ()Z
    //   748: ifne -> 778
    //   751: aload #17
    //   753: new net/minecraft/world/effect/MobEffectInstance
    //   756: dup
    //   757: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   760: invokevirtual get : ()Ljava/lang/Object;
    //   763: checkcast net/minecraft/world/effect/MobEffect
    //   766: ldc 2147483647
    //   768: iconst_0
    //   769: iconst_0
    //   770: iconst_0
    //   771: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   774: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   777: pop
    //   778: aload #7
    //   780: instanceof net/minecraft/world/entity/LivingEntity
    //   783: ifeq -> 832
    //   786: aload #7
    //   788: checkcast net/minecraft/world/entity/LivingEntity
    //   791: astore #17
    //   793: aload #17
    //   795: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   798: invokevirtual m_5776_ : ()Z
    //   801: ifne -> 832
    //   804: aload #17
    //   806: new net/minecraft/world/effect/MobEffectInstance
    //   809: dup
    //   810: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   813: invokevirtual get : ()Ljava/lang/Object;
    //   816: checkcast net/minecraft/world/effect/MobEffect
    //   819: dload #12
    //   821: d2i
    //   822: iconst_0
    //   823: iconst_0
    //   824: iconst_0
    //   825: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   828: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   831: pop
    //   832: goto -> 841
    //   835: aload_0
    //   836: aload #7
    //   838: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   841: aload_0
    //   842: ldc net/mcreator/jujutsucraft/entity/CrowEntity
    //   844: new net/minecraft/world/phys/Vec3
    //   847: dup
    //   848: dload_1
    //   849: dload_3
    //   850: dload #5
    //   852: invokespecial <init> : (DDD)V
    //   855: ldc2_w 48.0
    //   858: ldc2_w 48.0
    //   861: ldc2_w 48.0
    //   864: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
    //   867: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   872: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   877: invokeinterface isEmpty : ()Z
    //   882: ifeq -> 909
    //   885: aload_0
    //   886: dload_1
    //   887: dload_3
    //   888: dload #5
    //   890: aload #7
    //   892: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   895: goto -> 909
    //   898: aload #7
    //   900: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   903: ldc 'cnt_x'
    //   905: dconst_0
    //   906: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   909: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 5
    //   #19	-> 6
    //   #20	-> 9
    //   #21	-> 12
    //   #22	-> 15
    //   #23	-> 23
    //   #24	-> 33
    //   #25	-> 59
    //   #26	-> 85
    //   #28	-> 107
    //   #29	-> 133
    //   #30	-> 159
    //   #32	-> 180
    //   #33	-> 210
    //   #34	-> 232
    //   #35	-> 264
    //   #36	-> 275
    //   #37	-> 280
    //   #38	-> 287
    //   #39	-> 349
    //   #40	-> 362
    //   #41	-> 388
    //   #42	-> 415
    //   #43	-> 441
    //   #44	-> 471
    //   #45	-> 522
    //   #46	-> 538
    //   #47	-> 543
    //   #48	-> 569
    //   #49	-> 596
    //   #50	-> 622
    //   #51	-> 653
    //   #52	-> 704
    //   #53	-> 720
    //   #54	-> 725
    //   #55	-> 751
    //   #56	-> 778
    //   #57	-> 804
    //   #59	-> 835
    //   #61	-> 841
    //   #62	-> 885
    //   #66	-> 898
    //   #69	-> 909
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   48	11	14	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   74	33	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   122	11	14	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   148	32	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   195	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   377	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   430	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   486	17	15	_livEnt16	Lnet/minecraft/world/entity/LivingEntity;
    //   558	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   611	39	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   668	17	16	_livEnt20	Lnet/minecraft/world/entity/LivingEntity;
    //   740	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   793	39	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	910	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	910	1	x	D
    //   0	910	3	y	D
    //   0	910	5	z	D
    //   0	910	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	901	8	rnd	D
    //   12	898	10	distance	D
    //   15	895	12	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMeiMeiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */