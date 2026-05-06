package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIEsoProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: aload #7
    //   20: invokevirtual m_6084_ : ()Z
    //   23: ifeq -> 670
    //   26: aload_0
    //   27: dload_1
    //   28: dload_3
    //   29: dload #5
    //   31: aload #7
    //   33: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   36: aload #7
    //   38: invokevirtual m_20071_ : ()Z
    //   41: ifeq -> 121
    //   44: aload #7
    //   46: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   49: ldc 'COOLDOWN_TICKS'
    //   51: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   54: dstore #11
    //   56: aload #7
    //   58: instanceof net/minecraft/world/entity/LivingEntity
    //   61: ifeq -> 109
    //   64: aload #7
    //   66: checkcast net/minecraft/world/entity/LivingEntity
    //   69: astore #15
    //   71: aload #15
    //   73: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   76: invokevirtual m_5776_ : ()Z
    //   79: ifne -> 109
    //   82: aload #15
    //   84: new net/minecraft/world/effect/MobEffectInstance
    //   87: dup
    //   88: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   91: invokevirtual get : ()Ljava/lang/Object;
    //   94: checkcast net/minecraft/world/effect/MobEffect
    //   97: bipush #20
    //   99: iconst_0
    //   100: iconst_0
    //   101: iconst_0
    //   102: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   105: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   108: pop
    //   109: aload #7
    //   111: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   114: ldc 'COOLDOWN_TICKS'
    //   116: dload #11
    //   118: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   121: aload #7
    //   123: instanceof net/minecraft/world/entity/LivingEntity
    //   126: ifeq -> 147
    //   129: aload #7
    //   131: checkcast net/minecraft/world/entity/LivingEntity
    //   134: astore #15
    //   136: aload #15
    //   138: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   141: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   144: ifne -> 195
    //   147: aload #7
    //   149: instanceof net/minecraft/world/entity/LivingEntity
    //   152: ifeq -> 195
    //   155: aload #7
    //   157: checkcast net/minecraft/world/entity/LivingEntity
    //   160: astore #16
    //   162: aload #16
    //   164: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   167: invokevirtual m_5776_ : ()Z
    //   170: ifne -> 195
    //   173: aload #16
    //   175: new net/minecraft/world/effect/MobEffectInstance
    //   178: dup
    //   179: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   182: ldc 2147483647
    //   184: bipush #9
    //   186: iconst_0
    //   187: iconst_0
    //   188: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   191: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   194: pop
    //   195: aload #7
    //   197: instanceof net/minecraft/world/entity/LivingEntity
    //   200: ifeq -> 221
    //   203: aload #7
    //   205: checkcast net/minecraft/world/entity/LivingEntity
    //   208: astore #15
    //   210: aload #15
    //   212: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   215: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   218: ifne -> 268
    //   221: aload #7
    //   223: instanceof net/minecraft/world/entity/LivingEntity
    //   226: ifeq -> 268
    //   229: aload #7
    //   231: checkcast net/minecraft/world/entity/LivingEntity
    //   234: astore #16
    //   236: aload #16
    //   238: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   241: invokevirtual m_5776_ : ()Z
    //   244: ifne -> 268
    //   247: aload #16
    //   249: new net/minecraft/world/effect/MobEffectInstance
    //   252: dup
    //   253: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   256: ldc 2147483647
    //   258: iconst_2
    //   259: iconst_0
    //   260: iconst_0
    //   261: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   264: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   267: pop
    //   268: aload #7
    //   270: instanceof net/minecraft/world/entity/LivingEntity
    //   273: ifeq -> 294
    //   276: aload #7
    //   278: checkcast net/minecraft/world/entity/LivingEntity
    //   281: astore #15
    //   283: aload #15
    //   285: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   288: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   291: goto -> 297
    //   294: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   297: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   300: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.WING_KING_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
    //   303: invokevirtual get : ()Ljava/lang/Object;
    //   306: if_acmpne -> 398
    //   309: aload #7
    //   311: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   314: ifeq -> 326
    //   317: aload_0
    //   318: aload #7
    //   320: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   323: goto -> 398
    //   326: aload #7
    //   328: astore #16
    //   330: aload #16
    //   332: instanceof net/minecraft/world/entity/player/Player
    //   335: ifeq -> 372
    //   338: aload #16
    //   340: checkcast net/minecraft/world/entity/player/Player
    //   343: astore #17
    //   345: aload #17
    //   347: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   350: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   353: iconst_2
    //   354: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   357: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   360: pop
    //   361: aload #17
    //   363: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   366: invokevirtual m_6596_ : ()V
    //   369: goto -> 398
    //   372: aload #16
    //   374: instanceof net/minecraft/world/entity/LivingEntity
    //   377: ifeq -> 398
    //   380: aload #16
    //   382: checkcast net/minecraft/world/entity/LivingEntity
    //   385: astore #18
    //   387: aload #18
    //   389: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   392: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   395: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   398: aload #7
    //   400: instanceof net/minecraft/world/entity/Mob
    //   403: ifeq -> 421
    //   406: aload #7
    //   408: checkcast net/minecraft/world/entity/Mob
    //   411: astore #15
    //   413: aload #15
    //   415: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   418: goto -> 422
    //   421: aconst_null
    //   422: instanceof net/minecraft/world/entity/LivingEntity
    //   425: ifeq -> 659
    //   428: aload #7
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'cnt_x'
    //   435: aload #7
    //   437: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   440: ldc 'cnt_x'
    //   442: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   445: dconst_1
    //   446: dadd
    //   447: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   450: aload #7
    //   452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   455: ldc 'cnt_x'
    //   457: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   460: ldc2_w 10.0
    //   463: dcmpl
    //   464: ifle -> 670
    //   467: aload #7
    //   469: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   472: ldc 'skill'
    //   474: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   477: dconst_0
    //   478: dcmpl
    //   479: ifne -> 670
    //   482: aload #7
    //   484: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   487: ldc 'cnt_x'
    //   489: dconst_0
    //   490: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   493: aload #7
    //   495: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   498: aload #7
    //   500: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   503: ifeq -> 650
    //   506: aload #7
    //   508: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   511: ldc2_w 6.0
    //   514: dcmpl
    //   515: ifgt -> 528
    //   518: invokestatic random : ()D
    //   521: ldc2_w 0.7
    //   524: dcmpl
    //   525: ifle -> 650
    //   528: aload #7
    //   530: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   533: ldc 'skill'
    //   535: ldc2_w 1018.0
    //   538: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   541: aload #7
    //   543: instanceof net/minecraft/world/entity/LivingEntity
    //   546: ifeq -> 594
    //   549: aload #7
    //   551: checkcast net/minecraft/world/entity/LivingEntity
    //   554: astore #16
    //   556: aload #16
    //   558: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   561: invokevirtual m_5776_ : ()Z
    //   564: ifne -> 594
    //   567: aload #16
    //   569: new net/minecraft/world/effect/MobEffectInstance
    //   572: dup
    //   573: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   576: invokevirtual get : ()Ljava/lang/Object;
    //   579: checkcast net/minecraft/world/effect/MobEffect
    //   582: ldc 2147483647
    //   584: iconst_0
    //   585: iconst_0
    //   586: iconst_0
    //   587: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   590: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   593: pop
    //   594: aload #7
    //   596: instanceof net/minecraft/world/entity/LivingEntity
    //   599: ifeq -> 647
    //   602: aload #7
    //   604: checkcast net/minecraft/world/entity/LivingEntity
    //   607: astore #16
    //   609: aload #16
    //   611: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   614: invokevirtual m_5776_ : ()Z
    //   617: ifne -> 647
    //   620: aload #16
    //   622: new net/minecraft/world/effect/MobEffectInstance
    //   625: dup
    //   626: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   629: invokevirtual get : ()Ljava/lang/Object;
    //   632: checkcast net/minecraft/world/effect/MobEffect
    //   635: bipush #75
    //   637: iconst_0
    //   638: iconst_0
    //   639: iconst_0
    //   640: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   643: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   646: pop
    //   647: goto -> 670
    //   650: aload_0
    //   651: aload #7
    //   653: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   656: goto -> 670
    //   659: aload #7
    //   661: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   664: ldc 'cnt_x'
    //   666: dconst_0
    //   667: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   670: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 5
    //   #20	-> 6
    //   #21	-> 9
    //   #22	-> 12
    //   #23	-> 15
    //   #24	-> 18
    //   #25	-> 26
    //   #26	-> 36
    //   #27	-> 44
    //   #28	-> 56
    //   #29	-> 82
    //   #30	-> 109
    //   #32	-> 121
    //   #33	-> 147
    //   #34	-> 173
    //   #36	-> 195
    //   #37	-> 221
    //   #38	-> 247
    //   #40	-> 268
    //   #41	-> 309
    //   #42	-> 317
    //   #45	-> 326
    //   #46	-> 330
    //   #47	-> 345
    //   #48	-> 361
    //   #49	-> 372
    //   #50	-> 387
    //   #55	-> 398
    //   #56	-> 428
    //   #57	-> 450
    //   #58	-> 482
    //   #59	-> 493
    //   #60	-> 498
    //   #61	-> 528
    //   #62	-> 541
    //   #63	-> 567
    //   #64	-> 594
    //   #65	-> 620
    //   #67	-> 650
    //   #71	-> 659
    //   #74	-> 670
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   71	38	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   136	11	15	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   162	33	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   210	11	15	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   236	32	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   283	11	15	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   345	27	17	_player	Lnet/minecraft/world/entity/player/Player;
    //   387	11	18	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   330	68	16	_entity	Lnet/minecraft/world/entity/Entity;
    //   413	8	15	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   556	38	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   609	38	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	671	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	671	1	x	D
    //   0	671	3	y	D
    //   0	671	5	z	D
    //   0	671	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	662	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	659	9	rnd	D
    //   15	656	11	old_cool	D
    //   18	653	13	timer	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIEsoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */