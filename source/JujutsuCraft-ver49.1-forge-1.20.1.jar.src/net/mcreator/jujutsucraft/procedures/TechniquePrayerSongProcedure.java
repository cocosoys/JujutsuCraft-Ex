package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniquePrayerSongProcedure {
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
    //   15: dconst_0
    //   16: dstore #14
    //   18: ldc ''
    //   20: astore #16
    //   22: aload #7
    //   24: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   27: ldc 'cnt1'
    //   29: aload #7
    //   31: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   34: ldc 'cnt1'
    //   36: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   39: dconst_1
    //   40: dadd
    //   41: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   44: aload #7
    //   46: invokevirtual m_20185_ : ()D
    //   49: dstore #8
    //   51: aload #7
    //   53: invokevirtual m_20186_ : ()D
    //   56: aload #7
    //   58: invokevirtual m_20206_ : ()F
    //   61: f2d
    //   62: ldc2_w 0.5
    //   65: dmul
    //   66: dadd
    //   67: dstore #10
    //   69: aload #7
    //   71: invokevirtual m_20189_ : ()D
    //   74: dstore #12
    //   76: aload #7
    //   78: instanceof net/minecraft/world/entity/LivingEntity
    //   81: ifeq -> 123
    //   84: aload #7
    //   86: checkcast net/minecraft/world/entity/LivingEntity
    //   89: astore #17
    //   91: aload #17
    //   93: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   96: invokevirtual m_5776_ : ()Z
    //   99: ifne -> 123
    //   102: aload #17
    //   104: new net/minecraft/world/effect/MobEffectInstance
    //   107: dup
    //   108: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   111: iconst_5
    //   112: bipush #20
    //   114: iconst_0
    //   115: iconst_0
    //   116: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   119: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   122: pop
    //   123: aload #7
    //   125: instanceof net/minecraft/world/entity/LivingEntity
    //   128: ifeq -> 217
    //   131: aload #7
    //   133: checkcast net/minecraft/world/entity/LivingEntity
    //   136: astore #17
    //   138: aload #17
    //   140: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   143: invokevirtual m_5776_ : ()Z
    //   146: ifne -> 217
    //   149: aload #17
    //   151: new net/minecraft/world/effect/MobEffectInstance
    //   154: dup
    //   155: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
    //   158: invokevirtual get : ()Ljava/lang/Object;
    //   161: checkcast net/minecraft/world/effect/MobEffect
    //   164: sipush #3600
    //   167: aload #7
    //   169: instanceof net/minecraft/world/entity/LivingEntity
    //   172: ifeq -> 207
    //   175: aload #7
    //   177: checkcast net/minecraft/world/entity/LivingEntity
    //   180: astore #18
    //   182: aload #18
    //   184: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   187: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   190: ifeq -> 207
    //   193: aload #18
    //   195: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   198: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   201: invokevirtual m_19564_ : ()I
    //   204: goto -> 208
    //   207: iconst_0
    //   208: iconst_1
    //   209: iconst_1
    //   210: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   213: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   216: pop
    //   217: iconst_1
    //   218: istore #17
    //   220: aload #7
    //   222: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   225: aconst_null
    //   226: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   229: iload #17
    //   231: aload #7
    //   233: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   238: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   241: aload_0
    //   242: dload_1
    //   243: dload_3
    //   244: dload #5
    //   246: aload #7
    //   248: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   251: aload #7
    //   253: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   256: ldc 'skill'
    //   258: dconst_0
    //   259: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   262: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 15
    //   #20	-> 18
    //   #21	-> 22
    //   #22	-> 44
    //   #23	-> 51
    //   #24	-> 69
    //   #25	-> 76
    //   #26	-> 102
    //   #27	-> 123
    //   #28	-> 149
    //   #29	-> 167
    //   #28	-> 213
    //   #31	-> 217
    //   #32	-> 220
    //   #37	-> 241
    //   #38	-> 251
    //   #39	-> 262
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   91	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   182	25	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   138	79	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   220	21	17	_setval	Z
    //   0	263	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	263	1	x	D
    //   0	263	3	y	D
    //   0	263	5	z	D
    //   0	263	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	254	8	x_pos	D
    //   12	251	10	y_pos	D
    //   15	248	12	z_pos	D
    //   18	245	14	power	D
    //   22	241	16	STR1	Ljava/lang/String;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniquePrayerSongProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */