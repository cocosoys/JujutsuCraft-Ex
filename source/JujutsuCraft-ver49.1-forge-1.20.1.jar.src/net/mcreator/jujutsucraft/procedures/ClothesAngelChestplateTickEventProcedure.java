/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraftforge.event.TickEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class ClothesAngelChestplateTickEventProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
/* 27 */     if (event.phase == TickEvent.Phase.END) {
/* 28 */       execute((Event)event, (Entity)event.player);
/*    */     }
/*    */   }
/*    */   
/*    */   public static void execute(Entity entity) {
/* 33 */     execute(null, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: ifnonnull -> 5
/*    */     //   4: return
/*    */     //   5: iconst_0
/*    */     //   6: istore_2
/*    */     //   7: aload_1
/*    */     //   8: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   11: ifeq -> 29
/*    */     //   14: aload_1
/*    */     //   15: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   18: astore_3
/*    */     //   19: aload_3
/*    */     //   20: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   23: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   26: goto -> 32
/*    */     //   29: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   32: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   35: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   38: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   41: if_acmpeq -> 574
/*    */     //   44: aload_1
/*    */     //   45: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   48: ifeq -> 68
/*    */     //   51: aload_1
/*    */     //   52: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   55: astore #4
/*    */     //   57: aload #4
/*    */     //   59: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   62: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   65: goto -> 71
/*    */     //   68: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   71: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   74: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CLOTHES_ANGEL_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   77: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   80: if_acmpne -> 187
/*    */     //   83: iconst_1
/*    */     //   84: istore_2
/*    */     //   85: aload_1
/*    */     //   86: invokevirtual m_20096_ : ()Z
/*    */     //   89: ifne -> 327
/*    */     //   92: aload_1
/*    */     //   93: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   96: ifeq -> 116
/*    */     //   99: aload_1
/*    */     //   100: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   103: astore #6
/*    */     //   105: aload #6
/*    */     //   107: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   110: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   113: goto -> 119
/*    */     //   116: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   119: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   122: astore #9
/*    */     //   124: aload #9
/*    */     //   126: instanceof net/mcreator/jujutsucraft/item/ClothesDagonItem
/*    */     //   129: ifeq -> 184
/*    */     //   132: aload #9
/*    */     //   134: checkcast net/mcreator/jujutsucraft/item/ClothesDagonItem
/*    */     //   137: astore #7
/*    */     //   139: aload #7
/*    */     //   141: instanceof software/bernie/geckolib/animatable/GeoItem
/*    */     //   144: ifeq -> 184
/*    */     //   147: aload_1
/*    */     //   148: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   151: ifeq -> 171
/*    */     //   154: aload_1
/*    */     //   155: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   158: astore #8
/*    */     //   160: aload #8
/*    */     //   162: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   165: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   168: goto -> 174
/*    */     //   171: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   174: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   177: ldc 'geckoAnim'
/*    */     //   179: ldc 'flying'
/*    */     //   181: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   184: goto -> 327
/*    */     //   187: aload_1
/*    */     //   188: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   191: ifeq -> 211
/*    */     //   194: aload_1
/*    */     //   195: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   198: astore #5
/*    */     //   200: aload #5
/*    */     //   202: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   205: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   208: goto -> 214
/*    */     //   211: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   214: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   217: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CLOTHES_DAGON_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   220: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   223: if_acmpne -> 327
/*    */     //   226: iconst_1
/*    */     //   227: istore_2
/*    */     //   228: aload_1
/*    */     //   229: invokevirtual m_20096_ : ()Z
/*    */     //   232: ifne -> 327
/*    */     //   235: aload_1
/*    */     //   236: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   239: ifeq -> 259
/*    */     //   242: aload_1
/*    */     //   243: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   246: astore #6
/*    */     //   248: aload #6
/*    */     //   250: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   253: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   256: goto -> 262
/*    */     //   259: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   262: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   265: astore #9
/*    */     //   267: aload #9
/*    */     //   269: instanceof net/mcreator/jujutsucraft/item/ClothesDagonItem
/*    */     //   272: ifeq -> 327
/*    */     //   275: aload #9
/*    */     //   277: checkcast net/mcreator/jujutsucraft/item/ClothesDagonItem
/*    */     //   280: astore #7
/*    */     //   282: aload #7
/*    */     //   284: instanceof software/bernie/geckolib/animatable/GeoItem
/*    */     //   287: ifeq -> 327
/*    */     //   290: aload_1
/*    */     //   291: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   294: ifeq -> 314
/*    */     //   297: aload_1
/*    */     //   298: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   301: astore #8
/*    */     //   303: aload #8
/*    */     //   305: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   308: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   311: goto -> 317
/*    */     //   314: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   317: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   320: ldc 'geckoAnim'
/*    */     //   322: ldc 'flying'
/*    */     //   324: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   327: aload_1
/*    */     //   328: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   331: ifeq -> 351
/*    */     //   334: aload_1
/*    */     //   335: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   338: astore #4
/*    */     //   340: aload #4
/*    */     //   342: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   345: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   348: goto -> 354
/*    */     //   351: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   354: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   357: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INSECT_ARMOR_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   360: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   363: if_acmpne -> 467
/*    */     //   366: iconst_1
/*    */     //   367: istore_2
/*    */     //   368: aload_1
/*    */     //   369: invokevirtual m_20096_ : ()Z
/*    */     //   372: ifne -> 467
/*    */     //   375: aload_1
/*    */     //   376: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   379: ifeq -> 399
/*    */     //   382: aload_1
/*    */     //   383: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   386: astore #5
/*    */     //   388: aload #5
/*    */     //   390: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   393: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   396: goto -> 402
/*    */     //   399: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   402: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   405: astore #8
/*    */     //   407: aload #8
/*    */     //   409: instanceof net/mcreator/jujutsucraft/item/InsectArmorItem
/*    */     //   412: ifeq -> 467
/*    */     //   415: aload #8
/*    */     //   417: checkcast net/mcreator/jujutsucraft/item/InsectArmorItem
/*    */     //   420: astore #6
/*    */     //   422: aload #6
/*    */     //   424: instanceof software/bernie/geckolib/animatable/GeoItem
/*    */     //   427: ifeq -> 467
/*    */     //   430: aload_1
/*    */     //   431: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   434: ifeq -> 454
/*    */     //   437: aload_1
/*    */     //   438: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   441: astore #7
/*    */     //   443: aload #7
/*    */     //   445: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   448: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   451: goto -> 457
/*    */     //   454: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   457: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   460: ldc 'geckoAnim'
/*    */     //   462: ldc 'fly'
/*    */     //   464: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   467: aload_1
/*    */     //   468: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   471: ifeq -> 491
/*    */     //   474: aload_1
/*    */     //   475: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   478: astore #4
/*    */     //   480: aload #4
/*    */     //   482: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   485: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   488: goto -> 494
/*    */     //   491: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   494: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   497: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.WING_KING_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   500: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   503: if_acmpne -> 574
/*    */     //   506: iconst_1
/*    */     //   507: istore_2
/*    */     //   508: aload_1
/*    */     //   509: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   512: ifne -> 574
/*    */     //   515: aload_1
/*    */     //   516: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   519: ifeq -> 543
/*    */     //   522: aload_1
/*    */     //   523: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   526: astore #5
/*    */     //   528: aload #5
/*    */     //   530: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   533: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   536: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   539: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   542: pop
/*    */     //   543: aload_1
/*    */     //   544: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   547: ifeq -> 567
/*    */     //   550: aload_1
/*    */     //   551: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   554: astore #5
/*    */     //   556: aload #5
/*    */     //   558: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   561: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   564: goto -> 570
/*    */     //   567: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   570: iconst_1
/*    */     //   571: invokevirtual m_41774_ : (I)V
/*    */     //   574: iload_2
/*    */     //   575: ifeq -> 756
/*    */     //   578: aload_1
/*    */     //   579: fconst_0
/*    */     //   580: putfield f_19789_ : F
/*    */     //   583: aload_1
/*    */     //   584: invokevirtual m_20096_ : ()Z
/*    */     //   587: ifne -> 597
/*    */     //   590: aload_1
/*    */     //   591: invokevirtual m_20069_ : ()Z
/*    */     //   594: ifeq -> 756
/*    */     //   597: aload_1
/*    */     //   598: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   601: ifeq -> 644
/*    */     //   604: aload_1
/*    */     //   605: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   608: astore_3
/*    */     //   609: aload_3
/*    */     //   610: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   613: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   616: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   619: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   622: ifeq -> 644
/*    */     //   625: aload_3
/*    */     //   626: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   629: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   632: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   635: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   638: invokevirtual m_19564_ : ()I
/*    */     //   641: goto -> 645
/*    */     //   644: iconst_0
/*    */     //   645: iconst_5
/*    */     //   646: if_icmpge -> 756
/*    */     //   649: aload_1
/*    */     //   650: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   653: ifeq -> 756
/*    */     //   656: aload_1
/*    */     //   657: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   660: astore #4
/*    */     //   662: aload #4
/*    */     //   664: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   667: invokevirtual m_5776_ : ()Z
/*    */     //   670: ifne -> 756
/*    */     //   673: aload #4
/*    */     //   675: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   678: dup
/*    */     //   679: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   682: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   685: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   688: aload_1
/*    */     //   689: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   692: ifeq -> 738
/*    */     //   695: aload_1
/*    */     //   696: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   699: astore #5
/*    */     //   701: aload #5
/*    */     //   703: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   706: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   709: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   712: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   715: ifeq -> 738
/*    */     //   718: aload #5
/*    */     //   720: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   723: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   726: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   729: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   732: invokevirtual m_19557_ : ()I
/*    */     //   735: goto -> 739
/*    */     //   738: iconst_0
/*    */     //   739: iconst_4
/*    */     //   740: iadd
/*    */     //   741: bipush #60
/*    */     //   743: invokestatic min : (II)I
/*    */     //   746: iconst_0
/*    */     //   747: iconst_1
/*    */     //   748: iconst_1
/*    */     //   749: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   752: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   755: pop
/*    */     //   756: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #37	-> 0
/*    */     //   #38	-> 4
/*    */     //   #39	-> 5
/*    */     //   #40	-> 7
/*    */     //   #41	-> 44
/*    */     //   #42	-> 83
/*    */     //   #43	-> 85
/*    */     //   #44	-> 92
/*    */     //   #45	-> 147
/*    */     //   #47	-> 187
/*    */     //   #48	-> 226
/*    */     //   #49	-> 228
/*    */     //   #50	-> 235
/*    */     //   #51	-> 290
/*    */     //   #54	-> 327
/*    */     //   #55	-> 366
/*    */     //   #56	-> 368
/*    */     //   #57	-> 375
/*    */     //   #58	-> 430
/*    */     //   #61	-> 467
/*    */     //   #62	-> 506
/*    */     //   #63	-> 508
/*    */     //   #64	-> 515
/*    */     //   #65	-> 528
/*    */     //   #66	-> 543
/*    */     //   #70	-> 574
/*    */     //   #71	-> 578
/*    */     //   #72	-> 583
/*    */     //   #73	-> 597
/*    */     //   #74	-> 649
/*    */     //   #75	-> 673
/*    */     //   #76	-> 688
/*    */     //   #75	-> 752
/*    */     //   #81	-> 756
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   19	10	3	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   57	11	4	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   105	11	6	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   160	11	8	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   139	45	7	armor	Lnet/mcreator/jujutsucraft/item/ClothesDagonItem;
/*    */     //   200	11	5	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   248	11	6	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   303	11	8	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   282	45	7	armor	Lnet/mcreator/jujutsucraft/item/ClothesDagonItem;
/*    */     //   340	11	4	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   388	11	5	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   443	11	7	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   422	45	6	armor	Lnet/mcreator/jujutsucraft/item/InsectArmorItem;
/*    */     //   480	11	4	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   528	15	5	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   556	11	5	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   609	35	3	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   701	37	5	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   662	94	4	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	757	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	757	1	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   7	750	2	can_fly	Z
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ClothesAngelChestplateTickEventProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */