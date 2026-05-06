/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.event.entity.living.LivingEvent;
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
/*    */ @EventBusSubscriber
/*    */ public class WhenBackStepProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onEntityJump(LivingEvent.LivingJumpEvent event) {
/* 24 */     execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), (Entity)event.getEntity());
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 28 */     execute(null, world, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_2
/*    */     //   1: ifnonnull -> 5
/*    */     //   4: return
/*    */     //   5: iconst_0
/*    */     //   6: istore_3
/*    */     //   7: dconst_0
/*    */     //   8: dstore #4
/*    */     //   10: dconst_0
/*    */     //   11: dstore #6
/*    */     //   13: dconst_0
/*    */     //   14: dstore #8
/*    */     //   16: dconst_0
/*    */     //   17: dstore #10
/*    */     //   19: dconst_0
/*    */     //   20: dstore #12
/*    */     //   22: dconst_0
/*    */     //   23: dstore #14
/*    */     //   25: dconst_0
/*    */     //   26: dstore #16
/*    */     //   28: aload_2
/*    */     //   29: instanceof net/minecraft/world/entity/player/Player
/*    */     //   32: istore_3
/*    */     //   33: iload_3
/*    */     //   34: ifeq -> 44
/*    */     //   37: aload_2
/*    */     //   38: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   41: ifeq -> 970
/*    */     //   44: aload_2
/*    */     //   45: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   48: ldc 'PRESS_S'
/*    */     //   50: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   53: ifeq -> 970
/*    */     //   56: aload_2
/*    */     //   57: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   60: ifeq -> 86
/*    */     //   63: aload_2
/*    */     //   64: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   67: astore #18
/*    */     //   69: aload #18
/*    */     //   71: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   74: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   77: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   80: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   83: ifne -> 970
/*    */     //   86: aload_2
/*    */     //   87: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   90: ifeq -> 116
/*    */     //   93: aload_2
/*    */     //   94: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   97: astore #19
/*    */     //   99: aload #19
/*    */     //   101: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DAMAGE_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   104: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   107: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   110: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   113: ifne -> 970
/*    */     //   116: aload_2
/*    */     //   117: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   120: ifeq -> 154
/*    */     //   123: aload_2
/*    */     //   124: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   127: astore #20
/*    */     //   129: aload #20
/*    */     //   131: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   134: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   137: ifeq -> 154
/*    */     //   140: aload #20
/*    */     //   142: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   145: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   148: invokevirtual m_19564_ : ()I
/*    */     //   151: goto -> 155
/*    */     //   154: iconst_0
/*    */     //   155: bipush #7
/*    */     //   157: if_icmpge -> 970
/*    */     //   160: ldc2_w 5.0
/*    */     //   163: dstore #8
/*    */     //   165: aload_2
/*    */     //   166: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   169: ifeq -> 195
/*    */     //   172: aload_2
/*    */     //   173: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   176: astore #22
/*    */     //   178: aload #22
/*    */     //   180: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   183: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   186: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   189: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   192: ifne -> 199
/*    */     //   195: iconst_0
/*    */     //   196: goto -> 252
/*    */     //   199: aload_2
/*    */     //   200: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   203: ifeq -> 249
/*    */     //   206: aload_2
/*    */     //   207: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   210: astore #21
/*    */     //   212: aload #21
/*    */     //   214: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   217: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   220: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   223: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   226: ifeq -> 249
/*    */     //   229: aload #21
/*    */     //   231: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   234: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   237: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   240: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   243: invokevirtual m_19564_ : ()I
/*    */     //   246: goto -> 250
/*    */     //   249: iconst_0
/*    */     //   250: iconst_1
/*    */     //   251: iadd
/*    */     //   252: i2d
/*    */     //   253: dstore #6
/*    */     //   255: dload #6
/*    */     //   257: dload #8
/*    */     //   259: dcmpg
/*    */     //   260: ifge -> 970
/*    */     //   263: aload_2
/*    */     //   264: invokevirtual m_146908_ : ()F
/*    */     //   267: f2d
/*    */     //   268: dstore #14
/*    */     //   270: aload_2
/*    */     //   271: invokevirtual m_146909_ : ()F
/*    */     //   274: f2d
/*    */     //   275: dstore #10
/*    */     //   277: iload_3
/*    */     //   278: ifeq -> 377
/*    */     //   281: aload_2
/*    */     //   282: astore #21
/*    */     //   284: aload #21
/*    */     //   286: aload_2
/*    */     //   287: invokevirtual m_146908_ : ()F
/*    */     //   290: invokevirtual m_146922_ : (F)V
/*    */     //   293: aload #21
/*    */     //   295: fconst_0
/*    */     //   296: invokevirtual m_146926_ : (F)V
/*    */     //   299: aload #21
/*    */     //   301: aload #21
/*    */     //   303: invokevirtual m_146908_ : ()F
/*    */     //   306: invokevirtual m_5618_ : (F)V
/*    */     //   309: aload #21
/*    */     //   311: aload #21
/*    */     //   313: invokevirtual m_146908_ : ()F
/*    */     //   316: invokevirtual m_5616_ : (F)V
/*    */     //   319: aload #21
/*    */     //   321: aload #21
/*    */     //   323: invokevirtual m_146908_ : ()F
/*    */     //   326: putfield f_19859_ : F
/*    */     //   329: aload #21
/*    */     //   331: aload #21
/*    */     //   333: invokevirtual m_146909_ : ()F
/*    */     //   336: putfield f_19860_ : F
/*    */     //   339: aload #21
/*    */     //   341: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   344: ifeq -> 374
/*    */     //   347: aload #21
/*    */     //   349: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   352: astore #22
/*    */     //   354: aload #22
/*    */     //   356: aload #22
/*    */     //   358: invokevirtual m_146908_ : ()F
/*    */     //   361: putfield f_20884_ : F
/*    */     //   364: aload #22
/*    */     //   366: aload #22
/*    */     //   368: invokevirtual m_146908_ : ()F
/*    */     //   371: putfield f_20886_ : F
/*    */     //   374: goto -> 485
/*    */     //   377: aload_2
/*    */     //   378: astore #21
/*    */     //   380: aload #21
/*    */     //   382: aload_2
/*    */     //   383: invokevirtual m_146908_ : ()F
/*    */     //   386: f2d
/*    */     //   387: invokestatic random : ()D
/*    */     //   390: ldc2_w 0.5
/*    */     //   393: dsub
/*    */     //   394: ldc2_w 145.0
/*    */     //   397: dmul
/*    */     //   398: dadd
/*    */     //   399: d2f
/*    */     //   400: invokevirtual m_146922_ : (F)V
/*    */     //   403: aload #21
/*    */     //   405: ldc 11.25
/*    */     //   407: invokevirtual m_146926_ : (F)V
/*    */     //   410: aload #21
/*    */     //   412: aload #21
/*    */     //   414: invokevirtual m_146908_ : ()F
/*    */     //   417: invokevirtual m_5618_ : (F)V
/*    */     //   420: aload #21
/*    */     //   422: aload #21
/*    */     //   424: invokevirtual m_146908_ : ()F
/*    */     //   427: invokevirtual m_5616_ : (F)V
/*    */     //   430: aload #21
/*    */     //   432: aload #21
/*    */     //   434: invokevirtual m_146908_ : ()F
/*    */     //   437: putfield f_19859_ : F
/*    */     //   440: aload #21
/*    */     //   442: aload #21
/*    */     //   444: invokevirtual m_146909_ : ()F
/*    */     //   447: putfield f_19860_ : F
/*    */     //   450: aload #21
/*    */     //   452: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   455: ifeq -> 485
/*    */     //   458: aload #21
/*    */     //   460: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   463: astore #22
/*    */     //   465: aload #22
/*    */     //   467: aload #22
/*    */     //   469: invokevirtual m_146908_ : ()F
/*    */     //   472: putfield f_20884_ : F
/*    */     //   475: aload #22
/*    */     //   477: aload #22
/*    */     //   479: invokevirtual m_146908_ : ()F
/*    */     //   482: putfield f_20886_ : F
/*    */     //   485: aload_2
/*    */     //   486: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   489: ldc 'x_power'
/*    */     //   491: aload_2
/*    */     //   492: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   495: getfield f_82479_ : D
/*    */     //   498: ldc2_w -3.0
/*    */     //   501: dmul
/*    */     //   502: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   505: aload_2
/*    */     //   506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   509: ldc 'y_power'
/*    */     //   511: aload_2
/*    */     //   512: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   515: getfield f_82480_ : D
/*    */     //   518: ldc2_w -3.0
/*    */     //   521: dmul
/*    */     //   522: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   525: aload_2
/*    */     //   526: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   529: ldc 'z_power'
/*    */     //   531: aload_2
/*    */     //   532: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   535: getfield f_82481_ : D
/*    */     //   538: ldc2_w -3.0
/*    */     //   541: dmul
/*    */     //   542: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   545: aload_2
/*    */     //   546: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   549: iload_3
/*    */     //   550: ifeq -> 563
/*    */     //   553: aload_2
/*    */     //   554: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   557: invokevirtual m_7098_ : ()D
/*    */     //   560: goto -> 576
/*    */     //   563: aload_2
/*    */     //   564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   567: ldc 'y_power'
/*    */     //   569: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   572: ldc2_w 0.5
/*    */     //   575: dmul
/*    */     //   576: dstore #4
/*    */     //   578: ldc2_w 0.5
/*    */     //   581: dstore #16
/*    */     //   583: aload_2
/*    */     //   584: aload_2
/*    */     //   585: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   588: invokevirtual m_7096_ : ()D
/*    */     //   591: aload_2
/*    */     //   592: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   595: ldc 'x_power'
/*    */     //   597: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   600: dload #16
/*    */     //   602: dmul
/*    */     //   603: dadd
/*    */     //   604: dload #4
/*    */     //   606: aload_2
/*    */     //   607: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   610: invokevirtual m_7094_ : ()D
/*    */     //   613: aload_2
/*    */     //   614: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   617: ldc 'z_power'
/*    */     //   619: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   622: dload #16
/*    */     //   624: dmul
/*    */     //   625: dadd
/*    */     //   626: invokestatic execute : (Lnet/minecraft/world/entity/Entity;DDD)V
/*    */     //   629: aload_2
/*    */     //   630: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   633: ifeq -> 713
/*    */     //   636: aload_2
/*    */     //   637: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   640: astore #21
/*    */     //   642: aload #21
/*    */     //   644: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   647: invokevirtual m_5776_ : ()Z
/*    */     //   650: ifne -> 713
/*    */     //   653: aload #21
/*    */     //   655: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   658: dup
/*    */     //   659: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   662: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   665: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   668: bipush #100
/*    */     //   670: dload #6
/*    */     //   672: invokestatic round : (D)J
/*    */     //   675: l2i
/*    */     //   676: dload #6
/*    */     //   678: dload #8
/*    */     //   680: dconst_1
/*    */     //   681: dsub
/*    */     //   682: dcmpl
/*    */     //   683: iflt -> 690
/*    */     //   686: iconst_1
/*    */     //   687: goto -> 691
/*    */     //   690: iconst_0
/*    */     //   691: dload #6
/*    */     //   693: dload #8
/*    */     //   695: dconst_1
/*    */     //   696: dsub
/*    */     //   697: dcmpl
/*    */     //   698: iflt -> 705
/*    */     //   701: iconst_1
/*    */     //   702: goto -> 706
/*    */     //   705: iconst_0
/*    */     //   706: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   709: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   712: pop
/*    */     //   713: aload_2
/*    */     //   714: astore #21
/*    */     //   716: aload #21
/*    */     //   718: dload #14
/*    */     //   720: d2f
/*    */     //   721: invokevirtual m_146922_ : (F)V
/*    */     //   724: aload #21
/*    */     //   726: dload #10
/*    */     //   728: d2f
/*    */     //   729: invokevirtual m_146926_ : (F)V
/*    */     //   732: aload #21
/*    */     //   734: aload #21
/*    */     //   736: invokevirtual m_146908_ : ()F
/*    */     //   739: invokevirtual m_5618_ : (F)V
/*    */     //   742: aload #21
/*    */     //   744: aload #21
/*    */     //   746: invokevirtual m_146908_ : ()F
/*    */     //   749: invokevirtual m_5616_ : (F)V
/*    */     //   752: aload #21
/*    */     //   754: aload #21
/*    */     //   756: invokevirtual m_146908_ : ()F
/*    */     //   759: putfield f_19859_ : F
/*    */     //   762: aload #21
/*    */     //   764: aload #21
/*    */     //   766: invokevirtual m_146909_ : ()F
/*    */     //   769: putfield f_19860_ : F
/*    */     //   772: aload #21
/*    */     //   774: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   777: ifeq -> 807
/*    */     //   780: aload #21
/*    */     //   782: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   785: astore #22
/*    */     //   787: aload #22
/*    */     //   789: aload #22
/*    */     //   791: invokevirtual m_146908_ : ()F
/*    */     //   794: putfield f_20884_ : F
/*    */     //   797: aload #22
/*    */     //   799: aload #22
/*    */     //   801: invokevirtual m_146908_ : ()F
/*    */     //   804: putfield f_20886_ : F
/*    */     //   807: ldc2_w -1.0
/*    */     //   810: dstore #12
/*    */     //   812: aload_2
/*    */     //   813: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   816: ifeq -> 913
/*    */     //   819: aload_2
/*    */     //   820: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   823: astore #21
/*    */     //   825: aload #21
/*    */     //   827: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   830: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   833: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   836: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   839: ifeq -> 913
/*    */     //   842: ldc2_w -15.0
/*    */     //   845: invokestatic random : ()D
/*    */     //   848: ldc2_w 4.0
/*    */     //   851: dmul
/*    */     //   852: invokestatic ceil : (D)D
/*    */     //   855: dadd
/*    */     //   856: invokestatic round : (D)J
/*    */     //   859: l2d
/*    */     //   860: dstore #12
/*    */     //   862: aload_2
/*    */     //   863: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   866: ifeq -> 913
/*    */     //   869: aload_2
/*    */     //   870: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   873: astore #22
/*    */     //   875: aload #22
/*    */     //   877: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   880: invokevirtual m_5776_ : ()Z
/*    */     //   883: ifne -> 913
/*    */     //   886: aload #22
/*    */     //   888: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   891: dup
/*    */     //   892: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   895: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   898: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   901: bipush #15
/*    */     //   903: iconst_1
/*    */     //   904: iconst_0
/*    */     //   905: iconst_0
/*    */     //   906: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   909: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   912: pop
/*    */     //   913: aload_2
/*    */     //   914: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   917: ifeq -> 965
/*    */     //   920: aload_2
/*    */     //   921: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   924: astore #21
/*    */     //   926: aload #21
/*    */     //   928: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   931: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   934: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   937: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   940: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   943: ifeq -> 965
/*    */     //   946: aload #21
/*    */     //   948: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   951: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   954: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   957: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   960: dload #12
/*    */     //   962: invokevirtual m_22100_ : (D)V
/*    */     //   965: aload_1
/*    */     //   966: aload_2
/*    */     //   967: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   970: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #32	-> 0
/*    */     //   #33	-> 4
/*    */     //   #34	-> 5
/*    */     //   #35	-> 7
/*    */     //   #36	-> 10
/*    */     //   #37	-> 13
/*    */     //   #38	-> 16
/*    */     //   #39	-> 19
/*    */     //   #40	-> 22
/*    */     //   #41	-> 25
/*    */     //   #42	-> 28
/*    */     //   #43	-> 33
/*    */     //   #44	-> 44
/*    */     //   #45	-> 56
/*    */     //   #46	-> 116
/*    */     //   #47	-> 160
/*    */     //   #48	-> 165
/*    */     //   #49	-> 195
/*    */     //   #50	-> 199
/*    */     //   #51	-> 255
/*    */     //   #52	-> 263
/*    */     //   #53	-> 270
/*    */     //   #54	-> 277
/*    */     //   #56	-> 281
/*    */     //   #57	-> 284
/*    */     //   #58	-> 293
/*    */     //   #59	-> 299
/*    */     //   #60	-> 309
/*    */     //   #61	-> 319
/*    */     //   #62	-> 329
/*    */     //   #63	-> 339
/*    */     //   #64	-> 354
/*    */     //   #65	-> 364
/*    */     //   #67	-> 374
/*    */     //   #70	-> 377
/*    */     //   #71	-> 380
/*    */     //   #72	-> 403
/*    */     //   #73	-> 410
/*    */     //   #74	-> 420
/*    */     //   #75	-> 430
/*    */     //   #76	-> 440
/*    */     //   #77	-> 450
/*    */     //   #78	-> 465
/*    */     //   #79	-> 475
/*    */     //   #83	-> 485
/*    */     //   #84	-> 505
/*    */     //   #85	-> 525
/*    */     //   #86	-> 545
/*    */     //   #87	-> 549
/*    */     //   #88	-> 578
/*    */     //   #89	-> 583
/*    */     //   #90	-> 629
/*    */     //   #91	-> 653
/*    */     //   #93	-> 713
/*    */     //   #94	-> 716
/*    */     //   #95	-> 724
/*    */     //   #96	-> 732
/*    */     //   #97	-> 742
/*    */     //   #98	-> 752
/*    */     //   #99	-> 762
/*    */     //   #100	-> 772
/*    */     //   #101	-> 787
/*    */     //   #102	-> 797
/*    */     //   #105	-> 807
/*    */     //   #106	-> 812
/*    */     //   #107	-> 842
/*    */     //   #108	-> 862
/*    */     //   #109	-> 886
/*    */     //   #111	-> 913
/*    */     //   #112	-> 946
/*    */     //   #113	-> 965
/*    */     //   #118	-> 970
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   69	17	18	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   99	17	19	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   129	25	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   178	17	22	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   212	37	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   199	53	22	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   354	20	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   284	90	21	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   465	20	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   380	105	21	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   642	71	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   787	20	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   716	91	21	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   875	38	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   825	88	21	_livEnt27	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   926	39	21	_livingEntity29	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	971	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	971	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	971	2	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   7	964	3	player	Z
/*    */     //   10	961	4	y_power	D
/*    */     //   13	958	6	level	D
/*    */     //   16	955	8	LIMIT_NUM	D
/*    */     //   19	952	10	pitch	D
/*    */     //   22	949	12	animation_num	D
/*    */     //   25	946	14	yaw	D
/*    */     //   28	943	16	power	D
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenBackStepProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */