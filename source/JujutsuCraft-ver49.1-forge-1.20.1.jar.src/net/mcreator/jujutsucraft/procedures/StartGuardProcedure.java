/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.GameType;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class StartGuardProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: ifnonnull -> 5
/*    */     //   4: return
/*    */     //   5: dconst_0
/*    */     //   6: dstore_2
/*    */     //   7: dconst_0
/*    */     //   8: dstore #4
/*    */     //   10: aload_1
/*    */     //   11: instanceof net/minecraft/world/entity/player/Player
/*    */     //   14: ifeq -> 45
/*    */     //   17: new net/mcreator/jujutsucraft/procedures/StartGuardProcedure$1
/*    */     //   20: dup
/*    */     //   21: invokespecial <init> : ()V
/*    */     //   24: aload_1
/*    */     //   25: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   28: ifne -> 550
/*    */     //   31: new net/mcreator/jujutsucraft/procedures/StartGuardProcedure$2
/*    */     //   34: dup
/*    */     //   35: invokespecial <init> : ()V
/*    */     //   38: aload_1
/*    */     //   39: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   42: ifne -> 550
/*    */     //   45: aload_1
/*    */     //   46: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   49: ifeq -> 75
/*    */     //   52: aload_1
/*    */     //   53: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   56: astore #6
/*    */     //   58: aload #6
/*    */     //   60: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   63: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   66: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   69: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   72: ifne -> 550
/*    */     //   75: aload_1
/*    */     //   76: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   79: ldc 'skill'
/*    */     //   81: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   84: dconst_0
/*    */     //   85: dcmpl
/*    */     //   86: ifne -> 550
/*    */     //   89: aload_1
/*    */     //   90: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   93: ifeq -> 131
/*    */     //   96: aload_1
/*    */     //   97: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   100: astore #7
/*    */     //   102: aload #7
/*    */     //   104: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   107: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   110: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   113: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   116: ifeq -> 131
/*    */     //   119: aload_1
/*    */     //   120: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   123: ldc 'PRESS_M'
/*    */     //   125: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   128: ifne -> 550
/*    */     //   131: aload_1
/*    */     //   132: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   135: ifeq -> 161
/*    */     //   138: aload_1
/*    */     //   139: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   142: astore #8
/*    */     //   144: aload #8
/*    */     //   146: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   149: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   152: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   155: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   158: ifne -> 550
/*    */     //   161: aload_1
/*    */     //   162: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   165: ifeq -> 191
/*    */     //   168: aload_1
/*    */     //   169: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   172: astore #9
/*    */     //   174: aload #9
/*    */     //   176: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DAMAGE_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   179: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   182: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   185: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   188: ifne -> 448
/*    */     //   191: aload_1
/*    */     //   192: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   195: ifeq -> 221
/*    */     //   198: aload_1
/*    */     //   199: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   202: astore #10
/*    */     //   204: aload #10
/*    */     //   206: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   209: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   212: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   215: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   218: ifne -> 448
/*    */     //   221: aload_1
/*    */     //   222: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   225: ifeq -> 278
/*    */     //   228: aload_1
/*    */     //   229: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   232: astore #11
/*    */     //   234: aload #11
/*    */     //   236: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   239: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   242: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   245: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   248: ifeq -> 278
/*    */     //   251: ldc2_w 15.0
/*    */     //   254: dstore #4
/*    */     //   256: ldc2_w -15.0
/*    */     //   259: invokestatic random : ()D
/*    */     //   262: ldc2_w 4.0
/*    */     //   265: dmul
/*    */     //   266: invokestatic ceil : (D)D
/*    */     //   269: dadd
/*    */     //   270: invokestatic round : (D)J
/*    */     //   273: l2d
/*    */     //   274: dstore_2
/*    */     //   275: goto -> 283
/*    */     //   278: ldc2_w 10.0
/*    */     //   281: dstore #4
/*    */     //   283: dload_2
/*    */     //   284: dconst_0
/*    */     //   285: dcmpl
/*    */     //   286: ifeq -> 396
/*    */     //   289: aload_1
/*    */     //   290: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   293: ifeq -> 340
/*    */     //   296: aload_1
/*    */     //   297: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   300: astore #11
/*    */     //   302: aload #11
/*    */     //   304: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   307: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   310: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   313: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   316: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   319: ifeq -> 340
/*    */     //   322: aload #11
/*    */     //   324: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   327: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   330: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   333: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   336: dload_2
/*    */     //   337: invokevirtual m_22100_ : (D)V
/*    */     //   340: aload_1
/*    */     //   341: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   344: ifeq -> 391
/*    */     //   347: aload_1
/*    */     //   348: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   351: astore #11
/*    */     //   353: aload #11
/*    */     //   355: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   358: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   361: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   364: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   367: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   370: ifeq -> 391
/*    */     //   373: aload #11
/*    */     //   375: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   378: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   381: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   384: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   387: dconst_0
/*    */     //   388: invokevirtual m_22100_ : (D)V
/*    */     //   391: aload_0
/*    */     //   392: aload_1
/*    */     //   393: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   396: aload_1
/*    */     //   397: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   400: ifeq -> 448
/*    */     //   403: aload_1
/*    */     //   404: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   407: astore #11
/*    */     //   409: aload #11
/*    */     //   411: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   414: invokevirtual m_5776_ : ()Z
/*    */     //   417: ifne -> 448
/*    */     //   420: aload #11
/*    */     //   422: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   425: dup
/*    */     //   426: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   429: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   432: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   435: dload #4
/*    */     //   437: d2i
/*    */     //   438: iconst_1
/*    */     //   439: iconst_0
/*    */     //   440: iconst_0
/*    */     //   441: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   444: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   447: pop
/*    */     //   448: aload_1
/*    */     //   449: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   452: ifeq -> 499
/*    */     //   455: aload_1
/*    */     //   456: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   459: astore #9
/*    */     //   461: aload #9
/*    */     //   463: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   466: invokevirtual m_5776_ : ()Z
/*    */     //   469: ifne -> 499
/*    */     //   472: aload #9
/*    */     //   474: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   477: dup
/*    */     //   478: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   481: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   484: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   487: bipush #40
/*    */     //   489: iconst_0
/*    */     //   490: iconst_0
/*    */     //   491: iconst_0
/*    */     //   492: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   495: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   498: pop
/*    */     //   499: aload_1
/*    */     //   500: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   503: ifeq -> 550
/*    */     //   506: aload_1
/*    */     //   507: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   510: astore #9
/*    */     //   512: aload #9
/*    */     //   514: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   517: invokevirtual m_5776_ : ()Z
/*    */     //   520: ifne -> 550
/*    */     //   523: aload #9
/*    */     //   525: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   528: dup
/*    */     //   529: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   532: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   535: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   538: bipush #10
/*    */     //   540: iconst_0
/*    */     //   541: iconst_0
/*    */     //   542: iconst_0
/*    */     //   543: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   546: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   549: pop
/*    */     //   550: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #17	-> 0
/*    */     //   #18	-> 4
/*    */     //   #19	-> 5
/*    */     //   #20	-> 7
/*    */     //   #21	-> 10
/*    */     //   #30	-> 25
/*    */     //   #39	-> 39
/*    */     //   #40	-> 45
/*    */     //   #41	-> 89
/*    */     //   #42	-> 138
/*    */     //   #43	-> 161
/*    */     //   #44	-> 198
/*    */     //   #45	-> 221
/*    */     //   #46	-> 251
/*    */     //   #47	-> 256
/*    */     //   #49	-> 278
/*    */     //   #51	-> 283
/*    */     //   #52	-> 289
/*    */     //   #53	-> 322
/*    */     //   #54	-> 340
/*    */     //   #55	-> 373
/*    */     //   #56	-> 391
/*    */     //   #58	-> 396
/*    */     //   #59	-> 420
/*    */     //   #61	-> 448
/*    */     //   #62	-> 472
/*    */     //   #63	-> 499
/*    */     //   #64	-> 523
/*    */     //   #68	-> 550
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   58	17	6	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   102	29	7	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   144	17	8	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   174	17	9	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   204	17	10	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   234	44	11	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   302	38	11	_livingEntity11	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   353	38	11	_livingEntity12	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   409	39	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   461	38	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   512	38	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	551	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	551	1	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   7	544	2	animation_num	D
/*    */     //   10	541	4	tick	D
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\StartGuardProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */