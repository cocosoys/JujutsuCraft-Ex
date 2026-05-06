package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SetTagDollsProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: aload_1
    //   11: instanceof net/mcreator/jujutsucraft/entity/Doll1Entity
    //   14: ifeq -> 329
    //   17: dconst_1
    //   18: invokestatic random : ()D
    //   21: invokestatic random : ()D
    //   24: dmul
    //   25: dadd
    //   26: dstore_2
    //   27: invokestatic random : ()D
    //   30: ldc2_w 0.975
    //   33: dcmpg
    //   34: ifge -> 52
    //   37: invokestatic random : ()D
    //   40: ldc2_w 14.0
    //   43: dmul
    //   44: invokestatic ceil : (D)D
    //   47: dstore #4
    //   49: goto -> 68
    //   52: ldc2_w 20.0
    //   55: invokestatic random : ()D
    //   58: ldc2_w 4.0
    //   61: dmul
    //   62: invokestatic floor : (D)D
    //   65: dadd
    //   66: dstore #4
    //   68: aload_1
    //   69: instanceof net/mcreator/jujutsucraft/entity/Doll1Entity
    //   72: ifeq -> 96
    //   75: aload_1
    //   76: checkcast net/mcreator/jujutsucraft/entity/Doll1Entity
    //   79: astore #6
    //   81: aload #6
    //   83: dload #4
    //   85: invokestatic round : (D)J
    //   88: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   93: invokevirtual setTexture : (Ljava/lang/String;)V
    //   96: aload_1
    //   97: instanceof net/minecraft/world/entity/LivingEntity
    //   100: ifeq -> 147
    //   103: aload_1
    //   104: checkcast net/minecraft/world/entity/LivingEntity
    //   107: astore #6
    //   109: aload #6
    //   111: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   114: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   117: invokevirtual get : ()Ljava/lang/Object;
    //   120: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   123: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   126: ifeq -> 147
    //   129: aload #6
    //   131: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   134: invokevirtual get : ()Ljava/lang/Object;
    //   137: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   140: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   143: dload_2
    //   144: invokevirtual m_22100_ : (D)V
    //   147: aload_1
    //   148: instanceof net/minecraft/world/entity/LivingEntity
    //   151: ifeq -> 241
    //   154: aload_1
    //   155: checkcast net/minecraft/world/entity/LivingEntity
    //   158: astore #6
    //   160: aload #6
    //   162: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   165: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22279_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   168: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   171: ifeq -> 241
    //   174: aload #6
    //   176: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22279_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   179: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   182: aload_1
    //   183: instanceof net/minecraft/world/entity/LivingEntity
    //   186: ifeq -> 223
    //   189: aload_1
    //   190: checkcast net/minecraft/world/entity/LivingEntity
    //   193: astore #7
    //   195: aload #7
    //   197: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   200: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22279_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   203: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   206: ifeq -> 223
    //   209: aload #7
    //   211: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22279_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   214: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   217: invokevirtual m_22115_ : ()D
    //   220: goto -> 224
    //   223: dconst_0
    //   224: dload_2
    //   225: dload_2
    //   226: dconst_1
    //   227: dsub
    //   228: dconst_0
    //   229: invokestatic max : (DD)D
    //   232: ldc2_w 0.5
    //   235: dmul
    //   236: dsub
    //   237: ddiv
    //   238: invokevirtual m_22100_ : (D)V
    //   241: aload_1
    //   242: instanceof net/minecraft/world/entity/LivingEntity
    //   245: ifeq -> 284
    //   248: aload_1
    //   249: checkcast net/minecraft/world/entity/LivingEntity
    //   252: astore #6
    //   254: aload #6
    //   256: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   259: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22282_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   262: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   265: ifeq -> 284
    //   268: aload #6
    //   270: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22282_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   273: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   276: dload_2
    //   277: ldc2_w 2.0
    //   280: ddiv
    //   281: invokevirtual m_22100_ : (D)V
    //   284: aload_1
    //   285: instanceof net/minecraft/world/entity/LivingEntity
    //   288: ifeq -> 329
    //   291: aload_1
    //   292: checkcast net/minecraft/world/entity/LivingEntity
    //   295: astore #6
    //   297: aload #6
    //   299: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   302: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   305: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   308: ifeq -> 329
    //   311: aload #6
    //   313: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   316: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   319: dload_2
    //   320: ldc2_w 1.25
    //   323: dmul
    //   324: dconst_1
    //   325: dsub
    //   326: invokevirtual m_22100_ : (D)V
    //   329: aload_0
    //   330: aload_1
    //   331: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   334: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #13	-> 0
    //   #14	-> 4
    //   #15	-> 5
    //   #16	-> 7
    //   #17	-> 10
    //   #18	-> 17
    //   #19	-> 27
    //   #20	-> 37
    //   #22	-> 52
    //   #24	-> 68
    //   #25	-> 81
    //   #26	-> 96
    //   #27	-> 129
    //   #28	-> 147
    //   #29	-> 174
    //   #30	-> 182
    //   #31	-> 229
    //   #30	-> 238
    //   #32	-> 241
    //   #33	-> 268
    //   #34	-> 284
    //   #35	-> 311
    //   #37	-> 329
    //   #38	-> 334
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   81	15	6	animatable	Lnet/mcreator/jujutsucraft/entity/Doll1Entity;
    //   109	38	6	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   195	28	7	_livingEntity3	Lnet/minecraft/world/entity/LivingEntity;
    //   160	81	6	_livingEntity4	Lnet/minecraft/world/entity/LivingEntity;
    //   254	30	6	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
    //   297	32	6	_livingEntity6	Lnet/minecraft/world/entity/LivingEntity;
    //   0	335	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	335	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	328	2	size	D
    //   10	325	4	skin	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SetTagDollsProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */