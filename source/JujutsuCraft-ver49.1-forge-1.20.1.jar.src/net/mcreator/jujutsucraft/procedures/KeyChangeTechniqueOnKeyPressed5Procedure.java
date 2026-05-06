/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class KeyChangeTechniqueOnKeyPressed5Procedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, double playerCT, double playerSelect) {
/*   9 */     if (entity == null)
/*     */       return; 
/*  11 */     String name = "";
/*  12 */     String STR1 = "";
/*  13 */     boolean reChange = false;
/*  14 */     boolean p_passive = false;
/*  15 */     boolean p_physical = false;
/*  16 */     double cost = 0.0D;
/*  17 */     double old_select = 0.0D;
/*  18 */     double PlayerCurseTechnique = 0.0D;
/*  19 */     double NUM1 = 0.0D;
/*  20 */     double NUM2 = 0.0D;
/*  21 */     double p_skill1 = 0.0D;
/*  22 */     double p_selectNumber = 0.0D;
/*  23 */     p_skill1 = playerCT;
/*  24 */     p_selectNumber = playerSelect;
/*  25 */     if (p_skill1 <= 50.0D) {
/*  26 */       name = "-----";
/*  27 */       for (int index0 = 0; index0 < 25; index0++) {
/*  28 */         p_passive = false;
/*  29 */         p_physical = false;
/*  30 */         if (p_skill1 == 41.0D) {
/*  31 */           if (p_selectNumber == 5.0D) {
/*  32 */             name = Component.m_237115_("jujutsu.technique.kaori2").getString();
/*  33 */             cost = 75.0D;
/*  34 */           } else if (p_selectNumber == 10.0D) {
/*  35 */             name = Component.m_237115_("jujutsu.technique.kaori1").getString();
/*  36 */             cost = 150.0D;
/*  37 */           } else if (p_selectNumber == 20.0D) {
/*  38 */             name = Component.m_237115_("effect.domain_expansion").getString();
/*  39 */             cost = 1250.0D;
/*     */           } 
/*  41 */         } else if (p_skill1 == 42.0D) {
/*  42 */           cost = 0.0D;
/*  43 */         } else if (p_skill1 == 43.0D) {
/*  44 */           if (p_selectNumber == 3.0D) {
/*  45 */             p_physical = true;
/*  46 */             name = Component.m_237115_("jujutsu.technique.attack4").getString();
/*  47 */             cost = 50.0D;
/*  48 */           } else if (p_selectNumber == 4.0D) {
/*  49 */             p_physical = true;
/*  50 */             name = Component.m_237115_("jujutsu.technique.attack7").getString();
/*  51 */             cost = 50.0D;
/*  52 */           } else if (p_selectNumber == 5.0D) {
/*  53 */             name = Component.m_237115_("entity.jujutsucraft.rozetsu_shikigami").getString();
/*  54 */             cost = 200.0D;
/*  55 */           } else if (p_selectNumber == 6.0D) {
/*  56 */             name = Component.m_237115_("entity.jujutsucraft.rozetsu_shikigami_vessel").getString();
/*  57 */             cost = 250.0D;
/*  58 */           } else if (p_selectNumber == 7.0D) {
/*  59 */             name = Component.m_237115_("entity.jujutsucraft.rozetsu_shikigami_vessel_2").getString();
/*  60 */             cost = 400.0D;
/*  61 */           } else if (p_selectNumber == 20.0D) {
/*  62 */             name = Component.m_237115_("jujutsu.technique.rozetsu_domain").getString();
/*  63 */             cost = 1250.0D;
/*     */           } 
/*  65 */         } else if (p_skill1 == 44.0D) {
/*  66 */           if (p_selectNumber == 5.0D) {
/*  67 */             name = Component.m_237115_("item.jujutsucraft.kitchen_knife").getString();
/*  68 */             cost = 50.0D;
/*  69 */           } else if (p_selectNumber == 10.0D) {
/*  70 */             name = Component.m_237115_("entity.jujutsucraft.car").getString();
/*  71 */             cost = 200.0D;
/*  72 */           } else if (p_selectNumber == 11.0D) {
/*  73 */             name = Component.m_237115_("entity.jujutsucraft.truck").getString();
/*  74 */             cost = 300.0D;
/*  75 */           } else if (p_selectNumber == 15.0D) {
/*  76 */             name = Component.m_237115_("entity.jujutsucraft.entity_house").getString();
/*  77 */             cost = 600.0D;
/*  78 */           } else if (p_selectNumber == 20.0D) {
/*  79 */             name = Component.m_237115_("effect.domain_expansion").getString();
/*  80 */             cost = 1000.0D;
/*     */           } 
/*  82 */         } else if (p_skill1 == 45.0D) {
/*  83 */           if (p_selectNumber == 5.0D) {
/*  84 */             name = Component.m_237115_("item.jujutsucraft.tooth").getString();
/*  85 */             cost = 100.0D;
/*  86 */           } else if (p_selectNumber == 10.0D) {
/*  87 */             name = Component.m_237115_("item.jujutsucraft.eye").getString();
/*  88 */             cost = 400.0D;
/*  89 */           } else if (p_selectNumber == 20.0D) {
/*  90 */             name = Component.m_237115_("effect.domain_expansion").getString();
/*  91 */             cost = 1000.0D;
/*     */           } 
/*  93 */         } else if (p_skill1 == 46.0D) {
/*  94 */           if (p_selectNumber == 10.0D) {
/*  95 */             name = Component.m_237115_("entity.jujutsucraft.entity_eye_ranta").getString();
/*  96 */             cost = 250.0D;
/*  97 */           } else if (p_selectNumber == 20.0D) {
/*  98 */             name = Component.m_237115_("effect.domain_expansion").getString();
/*  99 */             cost = 1000.0D;
/*     */           } 
/* 101 */         } else if (p_skill1 == 47.0D) {
/* 102 */           if (p_selectNumber == 4.0D) {
/* 103 */             p_physical = true;
/* 104 */             name = Component.m_237115_("jujutsu.technique.attack7").getString();
/* 105 */             cost = 50.0D;
/* 106 */           } else if (p_selectNumber == 5.0D) {
/* 107 */             p_physical = true;
/* 108 */             name = Component.m_237115_("jujutsu.technique.crystal1").getString();
/* 109 */             cost = 100.0D;
/* 110 */           } else if (p_selectNumber == 6.0D) {
/* 111 */             name = Component.m_237115_("jujutsu.technique.crystal2").getString();
/* 112 */             cost = 50.0D;
/* 113 */           } else if (p_selectNumber == 7.0D) {
/* 114 */             name = Component.m_237115_("jujutsu.technique.crystal3").getString();
/* 115 */             cost = 100.0D;
/* 116 */           } else if (p_selectNumber == 8.0D) {
/* 117 */             name = Component.m_237115_("jujutsu.technique.crystal4").getString();
/* 118 */             cost = 400.0D;
/* 119 */           } else if (p_selectNumber == 9.0D) {
/* 120 */             name = Component.m_237115_("jujutsu.technique.crystal5").getString();
/* 121 */             cost = 300.0D;
/* 122 */           } else if (p_selectNumber == 10.0D) {
/* 123 */             name = Component.m_237115_("jujutsu.technique.crystal6").getString();
/* 124 */             cost = 100.0D;
/* 125 */           } else if (p_selectNumber == 15.0D) {
/* 126 */             name = Component.m_237115_("jujutsu.technique.crystal7").getString();
/* 127 */             cost = 500.0D;
/* 128 */           } else if (p_selectNumber == 20.0D) {
/* 129 */             name = Component.m_237115_("effect.domain_expansion").getString();
/* 130 */             cost = 1000.0D;
/*     */           } 
/* 132 */         } else if (p_skill1 == 48.0D) {
/* 133 */           cost = 0.0D;
/* 134 */         } else if (p_skill1 == 49.0D) {
/* 135 */           cost = 0.0D;
/* 136 */         } else if (p_skill1 == 50.0D) {
/* 137 */           cost = 0.0D;
/*     */         } 
/* 139 */         if (p_selectNumber >= 0.0D && p_selectNumber <= 2.0D) {
/* 140 */           name = Component.m_237115_("jujutsu.technique.attack" + Math.round(p_selectNumber + 1.0D)).getString();
/* 141 */           p_physical = true;
/* 142 */           cost = 0.0D;
/* 143 */         } else if (p_selectNumber == 21.0D) {
/* 144 */           name = Component.m_237115_("jujutsu.technique.cancel_domain").getString();
/* 145 */           p_physical = true;
/* 146 */           p_passive = true;
/* 147 */           cost = 0.0D;
/*     */         } 
/* 149 */         if (!name.equals("-----")) {
/* 150 */           if (ChangeTechniqueTestProcedure.execute(world, x, y, z, entity, p_skill1, p_selectNumber)) {
/* 151 */             name = "-----";
/*     */           } else {
/*     */             break;
/*     */           } 
/*     */         }
/* 156 */         p_selectNumber += (entity.m_6144_() ? -1 : true);
/* 157 */         if (p_selectNumber < 0.0D) {
/* 158 */           p_selectNumber = 21.0D;
/* 159 */         } else if (p_selectNumber > 21.0D) {
/* 160 */           p_selectNumber = 0.0D;
/*     */         } 
/*     */       } 
/* 163 */       TechniqueDecideProcedure.execute(entity, p_passive, p_physical, cost, p_skill1, p_selectNumber, name);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KeyChangeTechniqueOnKeyPressed5Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */