/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraftforge.event.entity.item.ItemTossEvent;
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
/*    */ @EventBusSubscriber
/*    */ public class WhenItemDroppedProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onGemDropped(ItemTossEvent event) {
/* 27 */     execute((Event)event, (Entity)event.getPlayer(), event.getEntity().m_32055_());
/*    */   }
/*    */   
/*    */   public static void execute(Entity entity, ItemStack itemstack) {
/* 31 */     execute(null, entity, itemstack);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, Entity entity, ItemStack itemstack) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: ifnonnull -> 5
/*    */     //   4: return
/*    */     //   5: iconst_0
/*    */     //   6: istore_3
/*    */     //   7: ldc ''
/*    */     //   9: astore #4
/*    */     //   11: ldc ''
/*    */     //   13: astore #5
/*    */     //   15: ldc ''
/*    */     //   17: astore #6
/*    */     //   19: ldc ''
/*    */     //   21: astore #7
/*    */     //   23: aload_1
/*    */     //   24: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   27: ifeq -> 73
/*    */     //   30: aload_1
/*    */     //   31: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   34: astore #8
/*    */     //   36: aload #8
/*    */     //   38: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   41: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   44: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   47: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   50: ifeq -> 73
/*    */     //   53: aload #8
/*    */     //   55: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   58: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   61: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   64: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   67: invokevirtual m_19564_ : ()I
/*    */     //   70: goto -> 74
/*    */     //   73: iconst_0
/*    */     //   74: iconst_1
/*    */     //   75: if_icmplt -> 95
/*    */     //   78: aload_0
/*    */     //   79: ifnull -> 94
/*    */     //   82: aload_0
/*    */     //   83: invokevirtual isCancelable : ()Z
/*    */     //   86: ifeq -> 94
/*    */     //   89: aload_0
/*    */     //   90: iconst_1
/*    */     //   91: invokevirtual setCanceled : (Z)V
/*    */     //   94: return
/*    */     //   95: aload_2
/*    */     //   96: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   99: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   102: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   105: if_acmpeq -> 134
/*    */     //   108: aload_2
/*    */     //   109: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   112: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   115: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   118: if_acmpeq -> 134
/*    */     //   121: aload_2
/*    */     //   122: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   125: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   128: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   131: if_acmpne -> 136
/*    */     //   134: iconst_1
/*    */     //   135: istore_3
/*    */     //   136: aload_2
/*    */     //   137: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   140: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SWORD_OKKOTSU_YUTA : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   143: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   146: if_acmpne -> 165
/*    */     //   149: aload_2
/*    */     //   150: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   153: ldc 'skill'
/*    */     //   155: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   158: dconst_0
/*    */     //   159: dcmpl
/*    */     //   160: ifeq -> 165
/*    */     //   163: iconst_1
/*    */     //   164: istore_3
/*    */     //   165: aload_2
/*    */     //   166: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   169: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.COPIED_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   172: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   175: if_acmpne -> 180
/*    */     //   178: iconst_1
/*    */     //   179: istore_3
/*    */     //   180: iload_3
/*    */     //   181: ifeq -> 206
/*    */     //   184: aload_2
/*    */     //   185: iconst_0
/*    */     //   186: invokevirtual m_41764_ : (I)V
/*    */     //   189: aload_0
/*    */     //   190: ifnull -> 205
/*    */     //   193: aload_0
/*    */     //   194: invokevirtual isCancelable : ()Z
/*    */     //   197: ifeq -> 205
/*    */     //   200: aload_0
/*    */     //   201: iconst_1
/*    */     //   202: invokevirtual setCanceled : (Z)V
/*    */     //   205: return
/*    */     //   206: aload_1
/*    */     //   207: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   210: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   213: new net/minecraft/resources/ResourceLocation
/*    */     //   216: dup
/*    */     //   217: ldc 'forge:ranged_ammo'
/*    */     //   219: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   222: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   225: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   228: ifne -> 426
/*    */     //   231: aload_1
/*    */     //   232: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   235: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   238: new net/minecraft/resources/ResourceLocation
/*    */     //   241: dup
/*    */     //   242: ldc 'forge:not_living'
/*    */     //   244: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   247: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   250: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   253: ifne -> 426
/*    */     //   256: aload_1
/*    */     //   257: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   260: ldc 'crime2'
/*    */     //   262: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   265: invokevirtual isEmpty : ()Z
/*    */     //   268: ifne -> 281
/*    */     //   271: invokestatic random : ()D
/*    */     //   274: ldc2_w 0.1
/*    */     //   277: dcmpg
/*    */     //   278: ifge -> 426
/*    */     //   281: ldc 'jujutsu.message.higuruma_date'
/*    */     //   283: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   286: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   289: astore #6
/*    */     //   291: new java/text/SimpleDateFormat
/*    */     //   294: dup
/*    */     //   295: ldc 'yyyy'
/*    */     //   297: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   300: invokestatic getInstance : ()Ljava/util/Calendar;
/*    */     //   303: invokevirtual getTime : ()Ljava/util/Date;
/*    */     //   306: invokevirtual format : (Ljava/util/Date;)Ljava/lang/String;
/*    */     //   309: astore #7
/*    */     //   311: new java/text/SimpleDateFormat
/*    */     //   314: dup
/*    */     //   315: ldc 'MM'
/*    */     //   317: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   320: invokestatic getInstance : ()Ljava/util/Calendar;
/*    */     //   323: invokevirtual getTime : ()Ljava/util/Date;
/*    */     //   326: invokevirtual format : (Ljava/util/Date;)Ljava/lang/String;
/*    */     //   329: astore #5
/*    */     //   331: new java/text/SimpleDateFormat
/*    */     //   334: dup
/*    */     //   335: ldc 'dd'
/*    */     //   337: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   340: invokestatic getInstance : ()Ljava/util/Calendar;
/*    */     //   343: invokevirtual getTime : ()Ljava/util/Date;
/*    */     //   346: invokevirtual format : (Ljava/util/Date;)Ljava/lang/String;
/*    */     //   349: astore #4
/*    */     //   351: aload_1
/*    */     //   352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   355: ldc 'crime2'
/*    */     //   357: ldc 'jujutsu.message.higuruma10'
/*    */     //   359: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   362: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   365: ldc '[guilt]'
/*    */     //   367: ldc 'jujutsu.message.higuruma13'
/*    */     //   369: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   372: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   375: ldc '[item]'
/*    */     //   377: aload_2
/*    */     //   378: invokevirtual m_41611_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   381: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   386: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*    */     //   389: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*    */     //   392: ldc '[date]'
/*    */     //   394: aload #6
/*    */     //   396: ldc 'yyyy'
/*    */     //   398: aload #7
/*    */     //   400: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*    */     //   403: ldc 'MM'
/*    */     //   405: aload #5
/*    */     //   407: invokestatic execute : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   410: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*    */     //   413: ldc 'dd'
/*    */     //   415: aload #4
/*    */     //   417: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*    */     //   420: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*    */     //   423: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   426: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #35	-> 0
/*    */     //   #36	-> 4
/*    */     //   #37	-> 5
/*    */     //   #38	-> 7
/*    */     //   #39	-> 11
/*    */     //   #40	-> 15
/*    */     //   #41	-> 19
/*    */     //   #42	-> 23
/*    */     //   #43	-> 78
/*    */     //   #44	-> 89
/*    */     //   #46	-> 94
/*    */     //   #48	-> 95
/*    */     //   #49	-> 122
/*    */     //   #50	-> 134
/*    */     //   #52	-> 136
/*    */     //   #53	-> 149
/*    */     //   #54	-> 163
/*    */     //   #57	-> 165
/*    */     //   #58	-> 178
/*    */     //   #60	-> 180
/*    */     //   #61	-> 184
/*    */     //   #62	-> 189
/*    */     //   #63	-> 200
/*    */     //   #65	-> 205
/*    */     //   #67	-> 206
/*    */     //   #68	-> 256
/*    */     //   #69	-> 281
/*    */     //   #70	-> 291
/*    */     //   #71	-> 311
/*    */     //   #72	-> 331
/*    */     //   #73	-> 351
/*    */     //   #74	-> 359
/*    */     //   #75	-> 400
/*    */     //   #73	-> 423
/*    */     //   #78	-> 426
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   36	37	8	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	427	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	427	1	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   0	427	2	itemstack	Lnet/minecraft/world/item/ItemStack;
/*    */     //   7	420	3	remove_item	Z
/*    */     //   11	416	4	dd	Ljava/lang/String;
/*    */     //   15	412	5	MM	Ljava/lang/String;
/*    */     //   19	408	6	pattern	Ljava/lang/String;
/*    */     //   23	404	7	yyyy	Ljava/lang/String;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenItemDroppedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */