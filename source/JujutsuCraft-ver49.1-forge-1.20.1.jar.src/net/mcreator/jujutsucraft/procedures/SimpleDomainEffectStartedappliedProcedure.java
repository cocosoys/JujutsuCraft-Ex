package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SimpleDomainEffectStartedappliedProcedure {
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
    //   18: dconst_0
    //   19: dstore #16
    //   21: dconst_0
    //   22: dstore #18
    //   24: dconst_0
    //   25: dstore #20
    //   27: dconst_0
    //   28: dstore #22
    //   30: dconst_0
    //   31: dstore #24
    //   33: aload #7
    //   35: instanceof net/minecraft/world/entity/LivingEntity
    //   38: ifeq -> 85
    //   41: aload #7
    //   43: checkcast net/minecraft/world/entity/LivingEntity
    //   46: astore #26
    //   48: aload #26
    //   50: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   53: invokevirtual get : ()Ljava/lang/Object;
    //   56: checkcast net/minecraft/world/effect/MobEffect
    //   59: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   62: ifeq -> 85
    //   65: aload #26
    //   67: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   70: invokevirtual get : ()Ljava/lang/Object;
    //   73: checkcast net/minecraft/world/effect/MobEffect
    //   76: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   79: invokevirtual m_19564_ : ()I
    //   82: goto -> 86
    //   85: iconst_0
    //   86: ifle -> 323
    //   89: invokestatic execute : ()Z
    //   92: ifeq -> 323
    //   95: aload #7
    //   97: invokevirtual m_20205_ : ()F
    //   100: f2d
    //   101: ldc2_w 0.025
    //   104: aload #7
    //   106: instanceof net/minecraft/world/entity/LivingEntity
    //   109: ifeq -> 156
    //   112: aload #7
    //   114: checkcast net/minecraft/world/entity/LivingEntity
    //   117: astore #27
    //   119: aload #27
    //   121: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   124: invokevirtual get : ()Ljava/lang/Object;
    //   127: checkcast net/minecraft/world/effect/MobEffect
    //   130: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   133: ifeq -> 156
    //   136: aload #27
    //   138: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   141: invokevirtual get : ()Ljava/lang/Object;
    //   144: checkcast net/minecraft/world/effect/MobEffect
    //   147: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   150: invokevirtual m_19557_ : ()I
    //   153: goto -> 157
    //   156: iconst_0
    //   157: i2d
    //   158: dmul
    //   159: dadd
    //   160: dstore #16
    //   162: dload #16
    //   164: aload #7
    //   166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   169: ldc 'skill'
    //   171: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   174: ldc2_w 3105.0
    //   177: dcmpl
    //   178: ifne -> 187
    //   181: ldc2_w 16.0
    //   184: goto -> 190
    //   187: ldc2_w 4.0
    //   190: invokestatic min : (DD)D
    //   193: dstore #16
    //   195: iconst_0
    //   196: istore #27
    //   198: iload #27
    //   200: bipush #72
    //   202: if_icmpge -> 323
    //   205: invokestatic random : ()D
    //   208: ldc2_w 360.0
    //   211: dmul
    //   212: invokestatic toRadians : (D)D
    //   215: dstore #14
    //   217: dload_1
    //   218: dload #14
    //   220: invokestatic sin : (D)D
    //   223: dload #16
    //   225: dmul
    //   226: dadd
    //   227: dstore #8
    //   229: dload_3
    //   230: dstore #10
    //   232: dload #5
    //   234: dload #14
    //   236: invokestatic cos : (D)D
    //   239: dload #16
    //   241: dmul
    //   242: dadd
    //   243: dstore #12
    //   245: aload_0
    //   246: instanceof net/minecraft/server/level/ServerLevel
    //   249: ifeq -> 317
    //   252: aload_0
    //   253: checkcast net/minecraft/server/level/ServerLevel
    //   256: astore #28
    //   258: aload #28
    //   260: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   263: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   266: new net/minecraft/commands/CommandSourceStack
    //   269: dup
    //   270: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   273: new net/minecraft/world/phys/Vec3
    //   276: dup
    //   277: dload #8
    //   279: dload #10
    //   281: dload #12
    //   283: invokespecial <init> : (DDD)V
    //   286: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   289: aload #28
    //   291: iconst_4
    //   292: ldc ''
    //   294: ldc ''
    //   296: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   299: aload #28
    //   301: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   304: aconst_null
    //   305: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   308: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   311: ldc 'particle dust 0.749 0.984 1.000 1 ~ ~ ~ 0 0 0 1 1 force'
    //   313: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   316: pop
    //   317: iinc #27, 1
    //   320: goto -> 198
    //   323: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 5
    //   #19	-> 6
    //   #20	-> 9
    //   #21	-> 12
    //   #22	-> 15
    //   #23	-> 18
    //   #24	-> 21
    //   #25	-> 24
    //   #26	-> 27
    //   #27	-> 30
    //   #28	-> 33
    //   #29	-> 89
    //   #30	-> 95
    //   #31	-> 162
    //   #32	-> 195
    //   #33	-> 205
    //   #34	-> 217
    //   #35	-> 229
    //   #36	-> 232
    //   #37	-> 245
    //   #38	-> 258
    //   #39	-> 296
    //   #38	-> 313
    //   #32	-> 317
    //   #44	-> 323
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   48	37	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   119	37	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   258	59	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   198	125	27	index0	I
    //   0	324	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	324	1	x	D
    //   0	324	3	y	D
    //   0	324	5	z	D
    //   0	324	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	315	8	x_pos	D
    //   12	312	10	y_pos	D
    //   15	309	12	z_pos	D
    //   18	306	14	num1	D
    //   21	303	16	num2	D
    //   24	300	18	num3	D
    //   27	297	20	pitch	D
    //   30	294	22	yaw	D
    //   33	291	24	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SimpleDomainEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */