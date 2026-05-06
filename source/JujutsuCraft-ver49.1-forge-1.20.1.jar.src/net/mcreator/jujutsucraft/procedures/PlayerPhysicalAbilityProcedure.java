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
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class PlayerPhysicalAbilityProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
/* 28 */     if (event.phase == TickEvent.Phase.END) {
/* 29 */       execute((Event)event, (Entity)event.player);
/*    */     }
/*    */   }
/*    */   
/*    */   public static void execute(Entity entity) {
/* 34 */     execute(null, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: ifnonnull -> 5
/*    */     //   4: return
/*    */     //   5: dconst_0
/*    */     //   6: dstore_2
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
/*    */     //   28: dconst_0
/*    */     //   29: dstore #18
/*    */     //   31: dconst_0
/*    */     //   32: dstore #20
/*    */     //   34: dconst_0
/*    */     //   35: dstore #22
/*    */     //   37: dconst_0
/*    */     //   38: dstore #24
/*    */     //   40: dconst_0
/*    */     //   41: dstore #26
/*    */     //   43: dconst_0
/*    */     //   44: dstore #28
/*    */     //   46: dconst_0
/*    */     //   47: dstore #30
/*    */     //   49: dconst_0
/*    */     //   50: dstore #32
/*    */     //   52: iconst_0
/*    */     //   53: istore #34
/*    */     //   55: iconst_0
/*    */     //   56: istore #35
/*    */     //   58: iconst_0
/*    */     //   59: istore #36
/*    */     //   61: iconst_0
/*    */     //   62: istore #37
/*    */     //   64: iconst_0
/*    */     //   65: istore #38
/*    */     //   67: iconst_0
/*    */     //   68: istore #39
/*    */     //   70: aload_1
/*    */     //   71: invokevirtual m_6084_ : ()Z
/*    */     //   74: ifeq -> 3122
/*    */     //   77: aload_1
/*    */     //   78: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   81: ifeq -> 3122
/*    */     //   84: aload_1
/*    */     //   85: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   88: astore #40
/*    */     //   90: aload #40
/*    */     //   92: getfield f_19797_ : I
/*    */     //   95: iconst_2
/*    */     //   96: irem
/*    */     //   97: ifne -> 3122
/*    */     //   100: aload_1
/*    */     //   101: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   104: aconst_null
/*    */     //   105: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   108: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   111: dup
/*    */     //   112: invokespecial <init> : ()V
/*    */     //   115: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   118: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   121: astore #41
/*    */     //   123: aload #41
/*    */     //   125: getfield PlayerLevel : D
/*    */     //   128: dstore #8
/*    */     //   130: aload #41
/*    */     //   132: getfield PlayerCurseTechnique : D
/*    */     //   135: dstore #4
/*    */     //   137: aload #41
/*    */     //   139: getfield PlayerCurseTechnique2 : D
/*    */     //   142: dstore #30
/*    */     //   144: dload #4
/*    */     //   146: dconst_0
/*    */     //   147: dcmpl
/*    */     //   148: ifeq -> 3122
/*    */     //   151: aload_1
/*    */     //   152: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   155: ifeq -> 185
/*    */     //   158: aload_1
/*    */     //   159: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   162: astore #42
/*    */     //   164: aload #42
/*    */     //   166: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.MYTHICAL_BEAST_AMBER_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   169: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   172: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   175: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   178: ifeq -> 185
/*    */     //   181: iconst_1
/*    */     //   182: goto -> 186
/*    */     //   185: iconst_0
/*    */     //   186: istore #35
/*    */     //   188: dload #4
/*    */     //   190: ldc2_w 21.0
/*    */     //   193: dcmpl
/*    */     //   194: ifeq -> 206
/*    */     //   197: dload #30
/*    */     //   199: ldc2_w 21.0
/*    */     //   202: dcmpl
/*    */     //   203: ifne -> 210
/*    */     //   206: iconst_1
/*    */     //   207: goto -> 211
/*    */     //   210: iconst_0
/*    */     //   211: istore #37
/*    */     //   213: dload #4
/*    */     //   215: ldc2_w 2.0
/*    */     //   218: dcmpl
/*    */     //   219: ifeq -> 231
/*    */     //   222: dload #30
/*    */     //   224: ldc2_w 2.0
/*    */     //   227: dcmpl
/*    */     //   228: ifne -> 303
/*    */     //   231: aload_1
/*    */     //   232: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   235: ifeq -> 300
/*    */     //   238: aload_1
/*    */     //   239: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   242: ifeq -> 300
/*    */     //   245: aload_1
/*    */     //   246: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   249: astore #42
/*    */     //   251: aload #42
/*    */     //   253: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   256: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   259: ifeq -> 300
/*    */     //   262: aload #42
/*    */     //   264: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   267: aload #42
/*    */     //   269: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   272: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   275: new net/minecraft/resources/ResourceLocation
/*    */     //   278: dup
/*    */     //   279: ldc 'jujutsucraft:skill_high_speed'
/*    */     //   281: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   284: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   287: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   290: invokevirtual m_8193_ : ()Z
/*    */     //   293: ifeq -> 300
/*    */     //   296: iconst_1
/*    */     //   297: goto -> 301
/*    */     //   300: iconst_0
/*    */     //   301: istore #36
/*    */     //   303: dload #4
/*    */     //   305: ldc2_w 19.0
/*    */     //   308: dcmpl
/*    */     //   309: ifeq -> 321
/*    */     //   312: dload #30
/*    */     //   314: ldc2_w 19.0
/*    */     //   317: dcmpl
/*    */     //   318: ifne -> 327
/*    */     //   321: aload_1
/*    */     //   322: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   325: istore #34
/*    */     //   327: iload #37
/*    */     //   329: ifeq -> 349
/*    */     //   332: dload #8
/*    */     //   334: ldc2_w 3.0
/*    */     //   337: dadd
/*    */     //   338: dload #8
/*    */     //   340: ldc2_w 1.2
/*    */     //   343: dmul
/*    */     //   344: invokestatic max : (DD)D
/*    */     //   347: dstore #8
/*    */     //   349: aload #40
/*    */     //   351: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   354: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   357: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   360: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   363: ifeq -> 473
/*    */     //   366: aload #40
/*    */     //   368: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   371: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   374: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   377: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   380: invokevirtual m_19564_ : ()I
/*    */     //   383: iconst_1
/*    */     //   384: iadd
/*    */     //   385: bipush #20
/*    */     //   387: invokestatic min : (II)I
/*    */     //   390: i2d
/*    */     //   391: dstore #14
/*    */     //   393: dload #14
/*    */     //   395: ldc2_w 10.0
/*    */     //   398: dcmpg
/*    */     //   399: ifgt -> 429
/*    */     //   402: dload #8
/*    */     //   404: ldc2_w 15
/*    */     //   407: dload #14
/*    */     //   409: ldc2_w 0.5
/*    */     //   412: dmul
/*    */     //   413: invokestatic floor : (D)D
/*    */     //   416: invokestatic round : (D)J
/*    */     //   419: ladd
/*    */     //   420: l2d
/*    */     //   421: invokestatic max : (DD)D
/*    */     //   424: dstore #8
/*    */     //   426: goto -> 473
/*    */     //   429: dload #14
/*    */     //   431: ldc2_w 19.0
/*    */     //   434: dcmpg
/*    */     //   435: ifgt -> 463
/*    */     //   438: dload #8
/*    */     //   440: ldc2_w 10
/*    */     //   443: dload #14
/*    */     //   445: dconst_1
/*    */     //   446: dmul
/*    */     //   447: invokestatic floor : (D)D
/*    */     //   450: invokestatic round : (D)J
/*    */     //   453: ladd
/*    */     //   454: l2d
/*    */     //   455: invokestatic max : (DD)D
/*    */     //   458: dstore #8
/*    */     //   460: goto -> 473
/*    */     //   463: dload #8
/*    */     //   465: ldc2_w 35.0
/*    */     //   468: invokestatic max : (DD)D
/*    */     //   471: dstore #8
/*    */     //   473: aload #41
/*    */     //   475: getfield PlayerCursePowerFormer : D
/*    */     //   478: dconst_0
/*    */     //   479: dcmpl
/*    */     //   480: ifne -> 508
/*    */     //   483: dload #8
/*    */     //   485: ldc2_w 6.0
/*    */     //   488: dadd
/*    */     //   489: dload #8
/*    */     //   491: ldc2_w 1.3
/*    */     //   494: dmul
/*    */     //   495: invokestatic max : (DD)D
/*    */     //   498: dstore #8
/*    */     //   500: ldc2_w 5.0
/*    */     //   503: dstore #22
/*    */     //   505: goto -> 540
/*    */     //   508: aload #41
/*    */     //   510: getfield PlayerCursePowerFormer : D
/*    */     //   513: ldc2_w 100.0
/*    */     //   516: dcmpg
/*    */     //   517: ifge -> 540
/*    */     //   520: dload #8
/*    */     //   522: ldc2_w 3.0
/*    */     //   525: dadd
/*    */     //   526: dload #8
/*    */     //   528: ldc2_w 1.2
/*    */     //   531: dmul
/*    */     //   532: invokestatic max : (DD)D
/*    */     //   535: dstore #8
/*    */     //   537: dconst_1
/*    */     //   538: dstore #22
/*    */     //   540: dload #8
/*    */     //   542: dconst_0
/*    */     //   543: dcmpl
/*    */     //   544: ifle -> 2428
/*    */     //   547: dload #8
/*    */     //   549: dconst_1
/*    */     //   550: dsub
/*    */     //   551: dconst_0
/*    */     //   552: invokestatic max : (DD)D
/*    */     //   555: dstore #8
/*    */     //   557: dload #8
/*    */     //   559: invokestatic round : (D)J
/*    */     //   562: l2d
/*    */     //   563: dstore #24
/*    */     //   565: dload #24
/*    */     //   567: ldc2_w 3.0
/*    */     //   570: dcmpg
/*    */     //   571: ifge -> 583
/*    */     //   574: dload #24
/*    */     //   576: dconst_1
/*    */     //   577: invokestatic min : (DD)D
/*    */     //   580: goto -> 585
/*    */     //   583: dload #24
/*    */     //   585: dstore #24
/*    */     //   587: dload #8
/*    */     //   589: ldc2_w 3.0
/*    */     //   592: dcmpg
/*    */     //   593: ifge -> 600
/*    */     //   596: dconst_0
/*    */     //   597: goto -> 612
/*    */     //   600: dload #8
/*    */     //   602: ldc2_w 4.0
/*    */     //   605: ddiv
/*    */     //   606: ldc2_w 3.0
/*    */     //   609: invokestatic min : (DD)D
/*    */     //   612: invokestatic round : (D)J
/*    */     //   615: l2d
/*    */     //   616: dstore #26
/*    */     //   618: dload #8
/*    */     //   620: ldc2_w 19.0
/*    */     //   623: dcmpl
/*    */     //   624: iflt -> 633
/*    */     //   627: ldc2_w 9.0
/*    */     //   630: goto -> 645
/*    */     //   633: dload #8
/*    */     //   635: ldc2_w 3.0
/*    */     //   638: ddiv
/*    */     //   639: ldc2_w 4.0
/*    */     //   642: invokestatic min : (DD)D
/*    */     //   645: invokestatic round : (D)J
/*    */     //   648: l2d
/*    */     //   649: dstore #32
/*    */     //   651: dload #14
/*    */     //   653: dconst_0
/*    */     //   654: dcmpl
/*    */     //   655: ifle -> 672
/*    */     //   658: dload #32
/*    */     //   660: ldc2_w 14.0
/*    */     //   663: invokestatic max : (DD)D
/*    */     //   666: invokestatic round : (D)J
/*    */     //   669: l2d
/*    */     //   670: dstore #32
/*    */     //   672: dload #8
/*    */     //   674: dconst_0
/*    */     //   675: dcmpl
/*    */     //   676: ifle -> 1172
/*    */     //   679: aload_1
/*    */     //   680: invokevirtual m_20142_ : ()Z
/*    */     //   683: ifeq -> 1009
/*    */     //   686: dload #8
/*    */     //   688: ldc2_w 0.5
/*    */     //   691: dmul
/*    */     //   692: dstore #18
/*    */     //   694: iload #34
/*    */     //   696: ifeq -> 726
/*    */     //   699: dload #18
/*    */     //   701: ldc2_w 3.0
/*    */     //   704: dmul
/*    */     //   705: ldc2_w 10.0
/*    */     //   708: invokestatic max : (DD)D
/*    */     //   711: ldc2_w 120.0
/*    */     //   714: invokestatic min : (DD)D
/*    */     //   717: invokestatic round : (D)J
/*    */     //   720: l2d
/*    */     //   721: dstore #18
/*    */     //   723: goto -> 789
/*    */     //   726: dload #22
/*    */     //   728: dconst_0
/*    */     //   729: dcmpl
/*    */     //   730: ifgt -> 748
/*    */     //   733: iload #37
/*    */     //   735: ifne -> 748
/*    */     //   738: iload #35
/*    */     //   740: ifne -> 748
/*    */     //   743: iload #36
/*    */     //   745: ifeq -> 775
/*    */     //   748: dload #18
/*    */     //   750: ldc2_w 2.0
/*    */     //   753: dmul
/*    */     //   754: ldc2_w 3.0
/*    */     //   757: invokestatic max : (DD)D
/*    */     //   760: ldc2_w 30.0
/*    */     //   763: invokestatic min : (DD)D
/*    */     //   766: invokestatic round : (D)J
/*    */     //   769: l2d
/*    */     //   770: dstore #18
/*    */     //   772: goto -> 789
/*    */     //   775: dload #18
/*    */     //   777: ldc2_w 15.0
/*    */     //   780: invokestatic min : (DD)D
/*    */     //   783: invokestatic round : (D)J
/*    */     //   786: l2d
/*    */     //   787: dstore #18
/*    */     //   789: aload #40
/*    */     //   791: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   794: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   797: istore #38
/*    */     //   799: iload #38
/*    */     //   801: ifeq -> 819
/*    */     //   804: aload #40
/*    */     //   806: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   809: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   812: invokevirtual m_19564_ : ()I
/*    */     //   815: i2d
/*    */     //   816: goto -> 820
/*    */     //   819: dconst_0
/*    */     //   820: dstore #12
/*    */     //   822: iload #38
/*    */     //   824: ifne -> 928
/*    */     //   827: aload_1
/*    */     //   828: invokevirtual m_20096_ : ()Z
/*    */     //   831: ifeq -> 1009
/*    */     //   834: dload #4
/*    */     //   836: dconst_0
/*    */     //   837: dcmpl
/*    */     //   838: iflt -> 898
/*    */     //   841: dload #30
/*    */     //   843: dconst_0
/*    */     //   844: dcmpl
/*    */     //   845: iflt -> 898
/*    */     //   848: iload #34
/*    */     //   850: ifeq -> 861
/*    */     //   853: ldc2_w 10.0
/*    */     //   856: dstore #12
/*    */     //   858: goto -> 902
/*    */     //   861: iload #36
/*    */     //   863: ifeq -> 874
/*    */     //   866: ldc2_w 5.0
/*    */     //   869: dstore #12
/*    */     //   871: goto -> 902
/*    */     //   874: iload #37
/*    */     //   876: ifne -> 884
/*    */     //   879: iload #35
/*    */     //   881: ifeq -> 892
/*    */     //   884: ldc2_w 3.0
/*    */     //   887: dstore #12
/*    */     //   889: goto -> 902
/*    */     //   892: dconst_0
/*    */     //   893: dstore #12
/*    */     //   895: goto -> 902
/*    */     //   898: dload #22
/*    */     //   900: dstore #12
/*    */     //   902: aload #40
/*    */     //   904: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   907: dup
/*    */     //   908: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   911: bipush #20
/*    */     //   913: dload #12
/*    */     //   915: d2i
/*    */     //   916: iconst_0
/*    */     //   917: iconst_0
/*    */     //   918: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   921: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   924: pop
/*    */     //   925: goto -> 1009
/*    */     //   928: dload #12
/*    */     //   930: dload #22
/*    */     //   932: dconst_0
/*    */     //   933: dcmpl
/*    */     //   934: ifgt -> 957
/*    */     //   937: iload #37
/*    */     //   939: ifne -> 957
/*    */     //   942: iload #35
/*    */     //   944: ifne -> 957
/*    */     //   947: iload #34
/*    */     //   949: ifne -> 957
/*    */     //   952: iload #36
/*    */     //   954: ifeq -> 961
/*    */     //   957: iconst_2
/*    */     //   958: goto -> 962
/*    */     //   961: iconst_1
/*    */     //   962: i2d
/*    */     //   963: dadd
/*    */     //   964: dstore #12
/*    */     //   966: aload #40
/*    */     //   968: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   971: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   974: invokevirtual m_19557_ : ()I
/*    */     //   977: iconst_5
/*    */     //   978: if_icmpgt -> 1009
/*    */     //   981: aload #40
/*    */     //   983: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   986: dup
/*    */     //   987: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   990: bipush #10
/*    */     //   992: dload #12
/*    */     //   994: dload #18
/*    */     //   996: invokestatic min : (DD)D
/*    */     //   999: d2i
/*    */     //   1000: iconst_0
/*    */     //   1001: iconst_0
/*    */     //   1002: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1005: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1008: pop
/*    */     //   1009: aload_1
/*    */     //   1010: invokevirtual m_6144_ : ()Z
/*    */     //   1013: ifne -> 1023
/*    */     //   1016: aload_1
/*    */     //   1017: invokevirtual m_20096_ : ()Z
/*    */     //   1020: ifne -> 1172
/*    */     //   1023: aload #40
/*    */     //   1025: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1028: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1031: istore #39
/*    */     //   1033: aload_1
/*    */     //   1034: invokevirtual m_6144_ : ()Z
/*    */     //   1037: ifeq -> 1097
/*    */     //   1040: dload #8
/*    */     //   1042: ldc2_w 4.0
/*    */     //   1045: ddiv
/*    */     //   1046: ldc2_w 6.0
/*    */     //   1049: invokestatic min : (DD)D
/*    */     //   1052: invokestatic round : (D)J
/*    */     //   1055: l2d
/*    */     //   1056: dstore #28
/*    */     //   1058: iload #39
/*    */     //   1060: ifeq -> 1078
/*    */     //   1063: aload #40
/*    */     //   1065: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1068: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   1071: invokevirtual m_19564_ : ()I
/*    */     //   1074: i2d
/*    */     //   1075: goto -> 1079
/*    */     //   1078: dconst_0
/*    */     //   1079: dstore_2
/*    */     //   1080: dload_2
/*    */     //   1081: dconst_1
/*    */     //   1082: dadd
/*    */     //   1083: dstore_2
/*    */     //   1084: iload #39
/*    */     //   1086: ifne -> 1121
/*    */     //   1089: dload #12
/*    */     //   1091: dconst_1
/*    */     //   1092: dsub
/*    */     //   1093: dstore_2
/*    */     //   1094: goto -> 1121
/*    */     //   1097: dload #12
/*    */     //   1099: ldc2_w 4.0
/*    */     //   1102: ddiv
/*    */     //   1103: dload #8
/*    */     //   1105: ldc2_w 4.0
/*    */     //   1108: ddiv
/*    */     //   1109: invokestatic min : (DD)D
/*    */     //   1112: invokestatic round : (D)J
/*    */     //   1115: l2d
/*    */     //   1116: dstore #28
/*    */     //   1118: dload #28
/*    */     //   1120: dstore_2
/*    */     //   1121: iload #39
/*    */     //   1123: ifeq -> 1140
/*    */     //   1126: aload #40
/*    */     //   1128: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1131: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   1134: invokevirtual m_19557_ : ()I
/*    */     //   1137: goto -> 1141
/*    */     //   1140: iconst_0
/*    */     //   1141: iconst_5
/*    */     //   1142: if_icmpgt -> 1172
/*    */     //   1145: aload #40
/*    */     //   1147: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1150: dup
/*    */     //   1151: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1154: bipush #10
/*    */     //   1156: dload #28
/*    */     //   1158: dload_2
/*    */     //   1159: invokestatic min : (DD)D
/*    */     //   1162: d2i
/*    */     //   1163: iconst_0
/*    */     //   1164: iconst_0
/*    */     //   1165: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1168: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1171: pop
/*    */     //   1172: aload #40
/*    */     //   1174: getfield f_19797_ : I
/*    */     //   1177: bipush #100
/*    */     //   1179: irem
/*    */     //   1180: bipush #10
/*    */     //   1182: if_icmpne -> 2428
/*    */     //   1185: aload #40
/*    */     //   1187: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1190: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1193: ifeq -> 1214
/*    */     //   1196: aload #40
/*    */     //   1198: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1201: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   1204: invokevirtual m_19564_ : ()I
/*    */     //   1207: i2d
/*    */     //   1208: dload #24
/*    */     //   1210: dcmpg
/*    */     //   1211: ifge -> 1327
/*    */     //   1214: aload_1
/*    */     //   1215: astore #42
/*    */     //   1217: aload #42
/*    */     //   1219: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1222: invokevirtual m_5776_ : ()Z
/*    */     //   1225: ifne -> 1327
/*    */     //   1228: aload #42
/*    */     //   1230: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1233: ifnull -> 1327
/*    */     //   1236: aload #42
/*    */     //   1238: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1241: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1244: new net/minecraft/commands/CommandSourceStack
/*    */     //   1247: dup
/*    */     //   1248: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1251: aload #42
/*    */     //   1253: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1256: aload #42
/*    */     //   1258: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1261: aload #42
/*    */     //   1263: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1266: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1269: ifeq -> 1283
/*    */     //   1272: aload #42
/*    */     //   1274: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1277: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1280: goto -> 1284
/*    */     //   1283: aconst_null
/*    */     //   1284: iconst_4
/*    */     //   1285: aload #42
/*    */     //   1287: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1290: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1295: aload #42
/*    */     //   1297: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1300: aload #42
/*    */     //   1302: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1305: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1308: aload #42
/*    */     //   1310: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1313: dload #24
/*    */     //   1315: invokestatic round : (D)J
/*    */     //   1318: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   1323: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1326: pop
/*    */     //   1327: aload #40
/*    */     //   1329: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1332: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1335: ifeq -> 1356
/*    */     //   1338: aload #40
/*    */     //   1340: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1343: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   1346: invokevirtual m_19564_ : ()I
/*    */     //   1349: i2d
/*    */     //   1350: dload #26
/*    */     //   1352: dcmpg
/*    */     //   1353: ifge -> 1469
/*    */     //   1356: aload_1
/*    */     //   1357: astore #42
/*    */     //   1359: aload #42
/*    */     //   1361: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1364: invokevirtual m_5776_ : ()Z
/*    */     //   1367: ifne -> 1469
/*    */     //   1370: aload #42
/*    */     //   1372: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1375: ifnull -> 1469
/*    */     //   1378: aload #42
/*    */     //   1380: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1383: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1386: new net/minecraft/commands/CommandSourceStack
/*    */     //   1389: dup
/*    */     //   1390: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1393: aload #42
/*    */     //   1395: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1398: aload #42
/*    */     //   1400: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1403: aload #42
/*    */     //   1405: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1408: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1411: ifeq -> 1425
/*    */     //   1414: aload #42
/*    */     //   1416: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1419: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1422: goto -> 1426
/*    */     //   1425: aconst_null
/*    */     //   1426: iconst_4
/*    */     //   1427: aload #42
/*    */     //   1429: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1432: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1437: aload #42
/*    */     //   1439: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1442: aload #42
/*    */     //   1444: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1447: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1450: aload #42
/*    */     //   1452: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1455: dload #26
/*    */     //   1457: invokestatic round : (D)J
/*    */     //   1460: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   1465: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1468: pop
/*    */     //   1469: aload #40
/*    */     //   1471: getstatic net/minecraft/world/effect/MobEffects.f_19616_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1474: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1477: ifeq -> 1498
/*    */     //   1480: aload #40
/*    */     //   1482: getstatic net/minecraft/world/effect/MobEffects.f_19616_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1485: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   1488: invokevirtual m_19564_ : ()I
/*    */     //   1491: i2d
/*    */     //   1492: dload #32
/*    */     //   1494: dcmpg
/*    */     //   1495: ifge -> 1709
/*    */     //   1498: aload_1
/*    */     //   1499: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1502: ifeq -> 1519
/*    */     //   1505: aload_1
/*    */     //   1506: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1509: astore #43
/*    */     //   1511: aload #43
/*    */     //   1513: invokevirtual m_21223_ : ()F
/*    */     //   1516: goto -> 1522
/*    */     //   1519: ldc_w -1.0
/*    */     //   1522: f2d
/*    */     //   1523: ldc2_w 4.0
/*    */     //   1526: dload #32
/*    */     //   1528: aload_1
/*    */     //   1529: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1532: ifeq -> 1566
/*    */     //   1535: aload_1
/*    */     //   1536: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1539: astore #42
/*    */     //   1541: aload #42
/*    */     //   1543: getstatic net/minecraft/world/effect/MobEffects.f_19616_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1546: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1549: ifeq -> 1566
/*    */     //   1552: aload #42
/*    */     //   1554: getstatic net/minecraft/world/effect/MobEffects.f_19616_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1557: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   1560: invokevirtual m_19564_ : ()I
/*    */     //   1563: goto -> 1567
/*    */     //   1566: iconst_0
/*    */     //   1567: i2d
/*    */     //   1568: dsub
/*    */     //   1569: dconst_1
/*    */     //   1570: dadd
/*    */     //   1571: dmul
/*    */     //   1572: dadd
/*    */     //   1573: dstore #10
/*    */     //   1575: aload_1
/*    */     //   1576: astore #42
/*    */     //   1578: aload #42
/*    */     //   1580: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1583: invokevirtual m_5776_ : ()Z
/*    */     //   1586: ifne -> 1688
/*    */     //   1589: aload #42
/*    */     //   1591: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1594: ifnull -> 1688
/*    */     //   1597: aload #42
/*    */     //   1599: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1602: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1605: new net/minecraft/commands/CommandSourceStack
/*    */     //   1608: dup
/*    */     //   1609: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1612: aload #42
/*    */     //   1614: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1617: aload #42
/*    */     //   1619: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1622: aload #42
/*    */     //   1624: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1627: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1630: ifeq -> 1644
/*    */     //   1633: aload #42
/*    */     //   1635: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1638: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1641: goto -> 1645
/*    */     //   1644: aconst_null
/*    */     //   1645: iconst_4
/*    */     //   1646: aload #42
/*    */     //   1648: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1651: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1656: aload #42
/*    */     //   1658: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1661: aload #42
/*    */     //   1663: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1666: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1669: aload #42
/*    */     //   1671: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1674: dload #32
/*    */     //   1676: invokestatic round : (D)J
/*    */     //   1679: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   1684: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1687: pop
/*    */     //   1688: aload_1
/*    */     //   1689: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1692: ifeq -> 1709
/*    */     //   1695: aload_1
/*    */     //   1696: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1699: astore #42
/*    */     //   1701: aload #42
/*    */     //   1703: dload #10
/*    */     //   1705: d2f
/*    */     //   1706: invokevirtual m_21153_ : (F)V
/*    */     //   1709: dload #8
/*    */     //   1711: dconst_1
/*    */     //   1712: dmul
/*    */     //   1713: dstore #6
/*    */     //   1715: dload #8
/*    */     //   1717: ldc2_w 0.15
/*    */     //   1720: dmul
/*    */     //   1721: dstore #20
/*    */     //   1723: iload #37
/*    */     //   1725: ifeq -> 1744
/*    */     //   1728: dload #6
/*    */     //   1730: ldc2_w 4.0
/*    */     //   1733: dadd
/*    */     //   1734: dstore #6
/*    */     //   1736: dload #20
/*    */     //   1738: ldc2_w 0.5
/*    */     //   1741: dadd
/*    */     //   1742: dstore #20
/*    */     //   1744: dload #6
/*    */     //   1746: ldc2_w 30.0
/*    */     //   1749: invokestatic min : (DD)D
/*    */     //   1752: dstore #6
/*    */     //   1754: dload #20
/*    */     //   1756: ldc2_w 20.0
/*    */     //   1759: invokestatic min : (DD)D
/*    */     //   1762: dstore #20
/*    */     //   1764: aload #40
/*    */     //   1766: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22284_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   1769: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   1772: ifnull -> 1802
/*    */     //   1775: dload #6
/*    */     //   1777: aload #40
/*    */     //   1779: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22284_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   1782: invokevirtual m_21133_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)D
/*    */     //   1785: dcmpl
/*    */     //   1786: ifle -> 1802
/*    */     //   1789: aload #40
/*    */     //   1791: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22284_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   1794: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   1797: dload #6
/*    */     //   1799: invokevirtual m_22100_ : (D)V
/*    */     //   1802: aload #40
/*    */     //   1804: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   1807: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   1810: ifnull -> 1840
/*    */     //   1813: dload #20
/*    */     //   1815: aload #40
/*    */     //   1817: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   1820: invokevirtual m_21133_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)D
/*    */     //   1823: dcmpl
/*    */     //   1824: ifle -> 1840
/*    */     //   1827: aload #40
/*    */     //   1829: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   1832: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   1835: dload #20
/*    */     //   1837: invokevirtual m_22100_ : (D)V
/*    */     //   1840: dload #4
/*    */     //   1842: dconst_0
/*    */     //   1843: dcmpl
/*    */     //   1844: iflt -> 2261
/*    */     //   1847: dload #30
/*    */     //   1849: dconst_0
/*    */     //   1850: dcmpl
/*    */     //   1851: iflt -> 2261
/*    */     //   1854: dload #4
/*    */     //   1856: dconst_1
/*    */     //   1857: dcmpl
/*    */     //   1858: ifeq -> 1886
/*    */     //   1861: dload #30
/*    */     //   1863: dconst_1
/*    */     //   1864: dcmpl
/*    */     //   1865: ifeq -> 1886
/*    */     //   1868: dload #4
/*    */     //   1870: ldc2_w 4.0
/*    */     //   1873: dcmpl
/*    */     //   1874: ifeq -> 1886
/*    */     //   1877: dload #30
/*    */     //   1879: ldc2_w 4.0
/*    */     //   1882: dcmpl
/*    */     //   1883: ifne -> 2006
/*    */     //   1886: aload #40
/*    */     //   1888: getstatic net/minecraft/world/effect/MobEffects.f_19607_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1891: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1894: ifne -> 2428
/*    */     //   1897: aload_1
/*    */     //   1898: astore #42
/*    */     //   1900: aload #42
/*    */     //   1902: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1905: invokevirtual m_5776_ : ()Z
/*    */     //   1908: ifne -> 2003
/*    */     //   1911: aload #42
/*    */     //   1913: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1916: ifnull -> 2003
/*    */     //   1919: aload #42
/*    */     //   1921: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1924: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1927: new net/minecraft/commands/CommandSourceStack
/*    */     //   1930: dup
/*    */     //   1931: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1934: aload #42
/*    */     //   1936: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1939: aload #42
/*    */     //   1941: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1944: aload #42
/*    */     //   1946: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1949: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1952: ifeq -> 1966
/*    */     //   1955: aload #42
/*    */     //   1957: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1960: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1963: goto -> 1967
/*    */     //   1966: aconst_null
/*    */     //   1967: iconst_4
/*    */     //   1968: aload #42
/*    */     //   1970: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1973: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1978: aload #42
/*    */     //   1980: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1983: aload #42
/*    */     //   1985: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1988: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1991: aload #42
/*    */     //   1993: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1996: ldc_w 'effect give @s minecraft:fire_resistance infinite 0 true'
/*    */     //   1999: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   2002: pop
/*    */     //   2003: goto -> 2428
/*    */     //   2006: dload #4
/*    */     //   2008: ldc2_w 8.0
/*    */     //   2011: dcmpl
/*    */     //   2012: ifeq -> 2024
/*    */     //   2015: dload #30
/*    */     //   2017: ldc2_w 8.0
/*    */     //   2020: dcmpl
/*    */     //   2021: ifne -> 2428
/*    */     //   2024: aload #40
/*    */     //   2026: getstatic net/minecraft/world/effect/MobEffects.f_19593_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   2029: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2032: ifne -> 2141
/*    */     //   2035: aload_1
/*    */     //   2036: astore #42
/*    */     //   2038: aload #42
/*    */     //   2040: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2043: invokevirtual m_5776_ : ()Z
/*    */     //   2046: ifne -> 2141
/*    */     //   2049: aload #42
/*    */     //   2051: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2054: ifnull -> 2141
/*    */     //   2057: aload #42
/*    */     //   2059: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2062: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   2065: new net/minecraft/commands/CommandSourceStack
/*    */     //   2068: dup
/*    */     //   2069: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   2072: aload #42
/*    */     //   2074: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2077: aload #42
/*    */     //   2079: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   2082: aload #42
/*    */     //   2084: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2087: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   2090: ifeq -> 2104
/*    */     //   2093: aload #42
/*    */     //   2095: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2098: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   2101: goto -> 2105
/*    */     //   2104: aconst_null
/*    */     //   2105: iconst_4
/*    */     //   2106: aload #42
/*    */     //   2108: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   2111: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   2116: aload #42
/*    */     //   2118: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   2121: aload #42
/*    */     //   2123: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2126: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2129: aload #42
/*    */     //   2131: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2134: ldc_w 'effect give @s minecraft:dolphins_grace infinite 4 true'
/*    */     //   2137: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   2140: pop
/*    */     //   2141: aload #40
/*    */     //   2143: getstatic net/minecraft/world/effect/MobEffects.f_19608_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   2146: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2149: ifne -> 2428
/*    */     //   2152: aload_1
/*    */     //   2153: astore #42
/*    */     //   2155: aload #42
/*    */     //   2157: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2160: invokevirtual m_5776_ : ()Z
/*    */     //   2163: ifne -> 2258
/*    */     //   2166: aload #42
/*    */     //   2168: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2171: ifnull -> 2258
/*    */     //   2174: aload #42
/*    */     //   2176: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2179: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   2182: new net/minecraft/commands/CommandSourceStack
/*    */     //   2185: dup
/*    */     //   2186: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   2189: aload #42
/*    */     //   2191: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2194: aload #42
/*    */     //   2196: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   2199: aload #42
/*    */     //   2201: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2204: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   2207: ifeq -> 2221
/*    */     //   2210: aload #42
/*    */     //   2212: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2215: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   2218: goto -> 2222
/*    */     //   2221: aconst_null
/*    */     //   2222: iconst_4
/*    */     //   2223: aload #42
/*    */     //   2225: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   2228: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   2233: aload #42
/*    */     //   2235: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   2238: aload #42
/*    */     //   2240: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2243: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2246: aload #42
/*    */     //   2248: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2251: ldc_w 'effect give @s minecraft:water_breathing infinite 0 true'
/*    */     //   2254: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   2257: pop
/*    */     //   2258: goto -> 2428
/*    */     //   2261: dload #22
/*    */     //   2263: dconst_0
/*    */     //   2264: dcmpl
/*    */     //   2265: ifle -> 2428
/*    */     //   2268: dload #22
/*    */     //   2270: dconst_1
/*    */     //   2271: dsub
/*    */     //   2272: dstore #22
/*    */     //   2274: aload #40
/*    */     //   2276: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2279: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2282: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2285: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2288: ifeq -> 2315
/*    */     //   2291: aload #40
/*    */     //   2293: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2296: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2299: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2302: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   2305: invokevirtual m_19564_ : ()I
/*    */     //   2308: i2d
/*    */     //   2309: dload #22
/*    */     //   2311: dcmpg
/*    */     //   2312: ifge -> 2428
/*    */     //   2315: aload_1
/*    */     //   2316: astore #42
/*    */     //   2318: aload #42
/*    */     //   2320: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2323: invokevirtual m_5776_ : ()Z
/*    */     //   2326: ifne -> 2428
/*    */     //   2329: aload #42
/*    */     //   2331: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2334: ifnull -> 2428
/*    */     //   2337: aload #42
/*    */     //   2339: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2342: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   2345: new net/minecraft/commands/CommandSourceStack
/*    */     //   2348: dup
/*    */     //   2349: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   2352: aload #42
/*    */     //   2354: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2357: aload #42
/*    */     //   2359: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   2362: aload #42
/*    */     //   2364: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2367: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   2370: ifeq -> 2384
/*    */     //   2373: aload #42
/*    */     //   2375: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2378: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   2381: goto -> 2385
/*    */     //   2384: aconst_null
/*    */     //   2385: iconst_4
/*    */     //   2386: aload #42
/*    */     //   2388: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   2391: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   2396: aload #42
/*    */     //   2398: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   2401: aload #42
/*    */     //   2403: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2406: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2409: aload #42
/*    */     //   2411: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2414: dload #22
/*    */     //   2416: invokestatic round : (D)J
/*    */     //   2419: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   2424: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   2427: pop
/*    */     //   2428: aload #40
/*    */     //   2430: getfield f_19797_ : I
/*    */     //   2433: bipush #10
/*    */     //   2435: irem
/*    */     //   2436: ifne -> 2520
/*    */     //   2439: dload #4
/*    */     //   2441: ldc2_w 10.0
/*    */     //   2444: dcmpl
/*    */     //   2445: ifne -> 2520
/*    */     //   2448: aload_1
/*    */     //   2449: invokevirtual m_20071_ : ()Z
/*    */     //   2452: ifeq -> 2520
/*    */     //   2455: aload #40
/*    */     //   2457: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2460: ldc_w 'COOLDOWN_TICKS'
/*    */     //   2463: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2466: dstore #16
/*    */     //   2468: aload #40
/*    */     //   2470: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   2473: dup
/*    */     //   2474: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2477: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2480: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2483: bipush #20
/*    */     //   2485: iconst_0
/*    */     //   2486: iconst_0
/*    */     //   2487: iconst_0
/*    */     //   2488: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   2491: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   2494: pop
/*    */     //   2495: aload_1
/*    */     //   2496: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2499: ldc_w 'COOLDOWN_TICKS'
/*    */     //   2502: dload #16
/*    */     //   2504: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   2507: aload #40
/*    */     //   2509: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2512: ldc_w 'COOLDOWN_TICKS'
/*    */     //   2515: dload #16
/*    */     //   2517: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   2520: aload #40
/*    */     //   2522: getfield f_19797_ : I
/*    */     //   2525: bipush #100
/*    */     //   2527: irem
/*    */     //   2528: bipush #10
/*    */     //   2530: if_icmpne -> 2964
/*    */     //   2533: aload #41
/*    */     //   2535: getfield FlagSixEyes : Z
/*    */     //   2538: ifeq -> 2664
/*    */     //   2541: aload #40
/*    */     //   2543: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIX_EYES : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2546: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2549: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2552: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2555: ifne -> 2664
/*    */     //   2558: aload_1
/*    */     //   2559: astore #42
/*    */     //   2561: aload #42
/*    */     //   2563: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2566: invokevirtual m_5776_ : ()Z
/*    */     //   2569: ifne -> 2664
/*    */     //   2572: aload #42
/*    */     //   2574: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2577: ifnull -> 2664
/*    */     //   2580: aload #42
/*    */     //   2582: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2585: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   2588: new net/minecraft/commands/CommandSourceStack
/*    */     //   2591: dup
/*    */     //   2592: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   2595: aload #42
/*    */     //   2597: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2600: aload #42
/*    */     //   2602: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   2605: aload #42
/*    */     //   2607: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2610: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   2613: ifeq -> 2627
/*    */     //   2616: aload #42
/*    */     //   2618: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2621: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   2624: goto -> 2628
/*    */     //   2627: aconst_null
/*    */     //   2628: iconst_4
/*    */     //   2629: aload #42
/*    */     //   2631: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   2634: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   2639: aload #42
/*    */     //   2641: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   2644: aload #42
/*    */     //   2646: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2649: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2652: aload #42
/*    */     //   2654: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2657: ldc_w 'effect give @s jujutsucraft:six_eyes infinite 0 true'
/*    */     //   2660: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   2663: pop
/*    */     //   2664: aload #40
/*    */     //   2666: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2669: ldc_w 'CursedSpirit'
/*    */     //   2672: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   2675: ifeq -> 2795
/*    */     //   2678: aload #40
/*    */     //   2680: getstatic net/minecraft/world/effect/MobEffects.f_19611_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   2683: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2686: ifne -> 2795
/*    */     //   2689: aload_1
/*    */     //   2690: astore #42
/*    */     //   2692: aload #42
/*    */     //   2694: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2697: invokevirtual m_5776_ : ()Z
/*    */     //   2700: ifne -> 2795
/*    */     //   2703: aload #42
/*    */     //   2705: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2708: ifnull -> 2795
/*    */     //   2711: aload #42
/*    */     //   2713: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2716: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   2719: new net/minecraft/commands/CommandSourceStack
/*    */     //   2722: dup
/*    */     //   2723: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   2726: aload #42
/*    */     //   2728: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2731: aload #42
/*    */     //   2733: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   2736: aload #42
/*    */     //   2738: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2741: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   2744: ifeq -> 2758
/*    */     //   2747: aload #42
/*    */     //   2749: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2752: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   2755: goto -> 2759
/*    */     //   2758: aconst_null
/*    */     //   2759: iconst_4
/*    */     //   2760: aload #42
/*    */     //   2762: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   2765: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   2770: aload #42
/*    */     //   2772: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   2775: aload #42
/*    */     //   2777: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2780: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2783: aload #42
/*    */     //   2785: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2788: ldc_w 'effect give @s minecraft:night_vision infinite 0 true'
/*    */     //   2791: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   2794: pop
/*    */     //   2795: aload #41
/*    */     //   2797: getfield flag_sukuna : Z
/*    */     //   2800: ifeq -> 2964
/*    */     //   2803: aload #40
/*    */     //   2805: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2808: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2811: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2814: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2817: ifne -> 2964
/*    */     //   2820: aload_1
/*    */     //   2821: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*    */     //   2824: dstore #14
/*    */     //   2826: dload #14
/*    */     //   2828: dconst_0
/*    */     //   2829: dcmpl
/*    */     //   2830: ifle -> 2964
/*    */     //   2833: dload #14
/*    */     //   2835: dconst_1
/*    */     //   2836: invokestatic max : (DD)D
/*    */     //   2839: ldc2_w 20.0
/*    */     //   2842: invokestatic min : (DD)D
/*    */     //   2845: invokestatic round : (D)J
/*    */     //   2848: l2d
/*    */     //   2849: dstore #14
/*    */     //   2851: aload_1
/*    */     //   2852: astore #42
/*    */     //   2854: aload #42
/*    */     //   2856: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2859: invokevirtual m_5776_ : ()Z
/*    */     //   2862: ifne -> 2964
/*    */     //   2865: aload #42
/*    */     //   2867: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2870: ifnull -> 2964
/*    */     //   2873: aload #42
/*    */     //   2875: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2878: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   2881: new net/minecraft/commands/CommandSourceStack
/*    */     //   2884: dup
/*    */     //   2885: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   2888: aload #42
/*    */     //   2890: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2893: aload #42
/*    */     //   2895: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   2898: aload #42
/*    */     //   2900: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2903: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   2906: ifeq -> 2920
/*    */     //   2909: aload #42
/*    */     //   2911: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2914: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   2917: goto -> 2921
/*    */     //   2920: aconst_null
/*    */     //   2921: iconst_4
/*    */     //   2922: aload #42
/*    */     //   2924: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   2927: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   2932: aload #42
/*    */     //   2934: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   2937: aload #42
/*    */     //   2939: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2942: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   2945: aload #42
/*    */     //   2947: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2950: dload #14
/*    */     //   2952: invokestatic round : (D)J
/*    */     //   2955: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   2960: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   2963: pop
/*    */     //   2964: dload #30
/*    */     //   2966: ldc2_w 38.0
/*    */     //   2969: dcmpl
/*    */     //   2970: ifeq -> 2982
/*    */     //   2973: dload #4
/*    */     //   2975: ldc2_w 38.0
/*    */     //   2978: dcmpl
/*    */     //   2979: ifne -> 3122
/*    */     //   2982: aload_1
/*    */     //   2983: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   2986: ifeq -> 3122
/*    */     //   2989: aload #40
/*    */     //   2991: fconst_0
/*    */     //   2992: putfield f_19789_ : F
/*    */     //   2995: aload_1
/*    */     //   2996: invokevirtual m_20096_ : ()Z
/*    */     //   2999: ifne -> 3009
/*    */     //   3002: aload_1
/*    */     //   3003: invokevirtual m_20069_ : ()Z
/*    */     //   3006: ifeq -> 3122
/*    */     //   3009: aload #40
/*    */     //   3011: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3014: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3017: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3020: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3023: ifeq -> 3046
/*    */     //   3026: aload #40
/*    */     //   3028: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3031: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3034: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3037: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   3040: invokevirtual m_19564_ : ()I
/*    */     //   3043: goto -> 3047
/*    */     //   3046: iconst_0
/*    */     //   3047: iconst_5
/*    */     //   3048: if_icmpge -> 3122
/*    */     //   3051: aload #40
/*    */     //   3053: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   3056: dup
/*    */     //   3057: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3060: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3063: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3066: aload #40
/*    */     //   3068: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3071: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3074: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3077: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3080: ifeq -> 3103
/*    */     //   3083: aload #40
/*    */     //   3085: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3088: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3091: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3094: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   3097: invokevirtual m_19557_ : ()I
/*    */     //   3100: goto -> 3104
/*    */     //   3103: iconst_0
/*    */     //   3104: bipush #10
/*    */     //   3106: iadd
/*    */     //   3107: bipush #60
/*    */     //   3109: invokestatic min : (II)I
/*    */     //   3112: iconst_0
/*    */     //   3113: iconst_1
/*    */     //   3114: iconst_1
/*    */     //   3115: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   3118: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   3121: pop
/*    */     //   3122: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #38	-> 0
/*    */     //   #39	-> 4
/*    */     //   #40	-> 5
/*    */     //   #41	-> 7
/*    */     //   #42	-> 10
/*    */     //   #43	-> 13
/*    */     //   #44	-> 16
/*    */     //   #45	-> 19
/*    */     //   #46	-> 22
/*    */     //   #47	-> 25
/*    */     //   #48	-> 28
/*    */     //   #49	-> 31
/*    */     //   #50	-> 34
/*    */     //   #51	-> 37
/*    */     //   #52	-> 40
/*    */     //   #53	-> 43
/*    */     //   #54	-> 46
/*    */     //   #55	-> 49
/*    */     //   #56	-> 52
/*    */     //   #57	-> 55
/*    */     //   #58	-> 58
/*    */     //   #59	-> 61
/*    */     //   #60	-> 64
/*    */     //   #61	-> 67
/*    */     //   #62	-> 70
/*    */     //   #63	-> 77
/*    */     //   #64	-> 100
/*    */     //   #65	-> 123
/*    */     //   #66	-> 130
/*    */     //   #67	-> 137
/*    */     //   #68	-> 144
/*    */     //   #69	-> 151
/*    */     //   #70	-> 188
/*    */     //   #71	-> 213
/*    */     //   #73	-> 231
/*    */     //   #72	-> 232
/*    */     //   #73	-> 264
/*    */     //   #75	-> 303
/*    */     //   #76	-> 321
/*    */     //   #78	-> 327
/*    */     //   #79	-> 332
/*    */     //   #81	-> 349
/*    */     //   #82	-> 366
/*    */     //   #83	-> 393
/*    */     //   #84	-> 402
/*    */     //   #85	-> 429
/*    */     //   #86	-> 438
/*    */     //   #88	-> 463
/*    */     //   #91	-> 473
/*    */     //   #92	-> 483
/*    */     //   #93	-> 500
/*    */     //   #94	-> 508
/*    */     //   #95	-> 520
/*    */     //   #96	-> 537
/*    */     //   #98	-> 540
/*    */     //   #99	-> 547
/*    */     //   #100	-> 557
/*    */     //   #101	-> 565
/*    */     //   #102	-> 587
/*    */     //   #103	-> 618
/*    */     //   #104	-> 651
/*    */     //   #105	-> 658
/*    */     //   #107	-> 672
/*    */     //   #108	-> 679
/*    */     //   #109	-> 686
/*    */     //   #110	-> 694
/*    */     //   #111	-> 699
/*    */     //   #112	-> 726
/*    */     //   #113	-> 748
/*    */     //   #115	-> 775
/*    */     //   #117	-> 789
/*    */     //   #118	-> 799
/*    */     //   #119	-> 822
/*    */     //   #120	-> 827
/*    */     //   #121	-> 834
/*    */     //   #122	-> 848
/*    */     //   #123	-> 853
/*    */     //   #124	-> 861
/*    */     //   #125	-> 866
/*    */     //   #126	-> 874
/*    */     //   #127	-> 884
/*    */     //   #129	-> 892
/*    */     //   #132	-> 898
/*    */     //   #134	-> 902
/*    */     //   #137	-> 928
/*    */     //   #138	-> 966
/*    */     //   #139	-> 981
/*    */     //   #143	-> 1009
/*    */     //   #144	-> 1023
/*    */     //   #145	-> 1033
/*    */     //   #146	-> 1040
/*    */     //   #147	-> 1058
/*    */     //   #148	-> 1080
/*    */     //   #149	-> 1084
/*    */     //   #150	-> 1089
/*    */     //   #153	-> 1097
/*    */     //   #154	-> 1118
/*    */     //   #156	-> 1121
/*    */     //   #157	-> 1145
/*    */     //   #161	-> 1172
/*    */     //   #162	-> 1185
/*    */     //   #164	-> 1214
/*    */     //   #165	-> 1217
/*    */     //   #166	-> 1236
/*    */     //   #167	-> 1261
/*    */     //   #168	-> 1315
/*    */     //   #166	-> 1323
/*    */     //   #172	-> 1327
/*    */     //   #174	-> 1356
/*    */     //   #175	-> 1359
/*    */     //   #176	-> 1378
/*    */     //   #177	-> 1403
/*    */     //   #178	-> 1457
/*    */     //   #176	-> 1465
/*    */     //   #182	-> 1469
/*    */     //   #183	-> 1498
/*    */     //   #184	-> 1528
/*    */     //   #186	-> 1575
/*    */     //   #187	-> 1578
/*    */     //   #188	-> 1597
/*    */     //   #189	-> 1622
/*    */     //   #190	-> 1676
/*    */     //   #188	-> 1684
/*    */     //   #193	-> 1688
/*    */     //   #194	-> 1701
/*    */     //   #196	-> 1709
/*    */     //   #197	-> 1715
/*    */     //   #198	-> 1723
/*    */     //   #199	-> 1728
/*    */     //   #200	-> 1736
/*    */     //   #202	-> 1744
/*    */     //   #203	-> 1754
/*    */     //   #204	-> 1764
/*    */     //   #205	-> 1789
/*    */     //   #207	-> 1802
/*    */     //   #208	-> 1827
/*    */     //   #210	-> 1840
/*    */     //   #211	-> 1854
/*    */     //   #212	-> 1886
/*    */     //   #214	-> 1897
/*    */     //   #215	-> 1900
/*    */     //   #216	-> 1919
/*    */     //   #217	-> 1944
/*    */     //   #216	-> 1999
/*    */     //   #220	-> 2003
/*    */     //   #222	-> 2006
/*    */     //   #223	-> 2024
/*    */     //   #225	-> 2035
/*    */     //   #226	-> 2038
/*    */     //   #227	-> 2057
/*    */     //   #228	-> 2082
/*    */     //   #227	-> 2137
/*    */     //   #233	-> 2141
/*    */     //   #235	-> 2152
/*    */     //   #236	-> 2155
/*    */     //   #237	-> 2174
/*    */     //   #238	-> 2199
/*    */     //   #237	-> 2254
/*    */     //   #241	-> 2258
/*    */     //   #245	-> 2261
/*    */     //   #246	-> 2268
/*    */     //   #247	-> 2274
/*    */     //   #249	-> 2315
/*    */     //   #250	-> 2318
/*    */     //   #251	-> 2337
/*    */     //   #253	-> 2354
/*    */     //   #254	-> 2388
/*    */     //   #255	-> 2416
/*    */     //   #252	-> 2424
/*    */     //   #263	-> 2428
/*    */     //   #264	-> 2439
/*    */     //   #265	-> 2448
/*    */     //   #266	-> 2455
/*    */     //   #267	-> 2468
/*    */     //   #268	-> 2495
/*    */     //   #269	-> 2507
/*    */     //   #273	-> 2520
/*    */     //   #274	-> 2533
/*    */     //   #275	-> 2541
/*    */     //   #277	-> 2558
/*    */     //   #278	-> 2561
/*    */     //   #279	-> 2580
/*    */     //   #280	-> 2605
/*    */     //   #279	-> 2660
/*    */     //   #286	-> 2664
/*    */     //   #288	-> 2689
/*    */     //   #289	-> 2692
/*    */     //   #290	-> 2711
/*    */     //   #291	-> 2762
/*    */     //   #290	-> 2791
/*    */     //   #295	-> 2795
/*    */     //   #296	-> 2803
/*    */     //   #297	-> 2820
/*    */     //   #298	-> 2826
/*    */     //   #299	-> 2833
/*    */     //   #301	-> 2851
/*    */     //   #302	-> 2854
/*    */     //   #303	-> 2873
/*    */     //   #304	-> 2898
/*    */     //   #305	-> 2952
/*    */     //   #303	-> 2960
/*    */     //   #312	-> 2964
/*    */     //   #313	-> 2982
/*    */     //   #314	-> 2989
/*    */     //   #315	-> 2995
/*    */     //   #316	-> 3009
/*    */     //   #317	-> 3051
/*    */     //   #318	-> 3066
/*    */     //   #317	-> 3118
/*    */     //   #326	-> 3122
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   164	21	42	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   251	49	42	_plr2	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   1217	110	42	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   1359	110	42	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   1511	8	43	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1541	25	42	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1578	110	42	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   1701	8	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1900	103	42	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   2038	103	42	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   2155	103	42	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   2318	110	42	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   2561	103	42	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   2692	103	42	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   2854	110	42	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   123	2999	41	playerVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
/*    */     //   90	3032	40	serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   0	3123	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	3123	1	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   7	3116	2	level_jump_set	D
/*    */     //   10	3113	4	PlayerCT1	D
/*    */     //   13	3110	6	level_armor	D
/*    */     //   16	3107	8	level	D
/*    */     //   19	3104	10	old_health	D
/*    */     //   22	3101	12	level_speed_set	D
/*    */     //   25	3098	14	level_sukuna	D
/*    */     //   28	3095	16	old_cool	D
/*    */     //   31	3092	18	level_speed	D
/*    */     //   34	3089	20	level_armorToughness	D
/*    */     //   37	3086	22	level_physicalGifted	D
/*    */     //   40	3083	24	level_power	D
/*    */     //   43	3080	26	level_resistance	D
/*    */     //   46	3077	28	level_jump	D
/*    */     //   49	3074	30	PlayerCT2	D
/*    */     //   52	3071	32	level_health	D
/*    */     //   55	3068	34	projectionSorcery	Z
/*    */     //   58	3065	35	MythricalBeastAmberEffect	Z
/*    */     //   61	3062	36	blue	Z
/*    */     //   64	3059	37	YujiItadori	Z
/*    */     //   67	3056	38	hasSpeed	Z
/*    */     //   70	3053	39	hasJump	Z
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PlayerPhysicalAbilityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */