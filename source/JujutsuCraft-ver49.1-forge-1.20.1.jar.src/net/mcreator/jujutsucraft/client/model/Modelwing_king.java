/*     */ package net.mcreator.jujutsucraft.client.model;
/*     */ 
/*     */ import com.mojang.blaze3d.vertex.PoseStack;
/*     */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*     */ import net.minecraft.client.model.EntityModel;
/*     */ import net.minecraft.client.model.geom.ModelLayerLocation;
/*     */ import net.minecraft.client.model.geom.ModelPart;
/*     */ import net.minecraft.client.model.geom.PartPose;
/*     */ import net.minecraft.client.model.geom.builders.CubeDeformation;
/*     */ import net.minecraft.client.model.geom.builders.CubeListBuilder;
/*     */ import net.minecraft.client.model.geom.builders.LayerDefinition;
/*     */ import net.minecraft.client.model.geom.builders.MeshDefinition;
/*     */ import net.minecraft.client.model.geom.builders.PartDefinition;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Modelwing_king<T extends Entity>
/*     */   extends EntityModel<T>
/*     */ {
/*  24 */   public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("jujutsucraft", "modelwing_king"), "main");
/*     */   public final ModelPart head;
/*     */   public final ModelPart body;
/*     */   public final ModelPart bone2;
/*     */   public final ModelPart cube_r1;
/*     */   public final ModelPart cube_r2;
/*     */   public final ModelPart cube_r3;
/*     */   public final ModelPart cube_r4;
/*     */   public final ModelPart cube_r5;
/*     */   public final ModelPart cube_r6;
/*     */   public final ModelPart cube_r7;
/*     */   public final ModelPart cube_r8;
/*     */   public final ModelPart cube_r9;
/*     */   public final ModelPart cube_r10;
/*     */   public final ModelPart cube_r11;
/*     */   public final ModelPart cube_r12;
/*     */   public final ModelPart cube_r13;
/*     */   public final ModelPart cube_r14;
/*     */   public final ModelPart cube_r15;
/*     */   public final ModelPart cube_r16;
/*     */   public final ModelPart cube_r17;
/*     */   public final ModelPart cube_r18;
/*     */   public final ModelPart cube_r19;
/*     */   public final ModelPart cube_r20;
/*     */   public final ModelPart cube_r21;
/*     */   public final ModelPart cube_r22;
/*     */   public final ModelPart cube_r23;
/*     */   public final ModelPart cube_r24;
/*     */   public final ModelPart cube_r25;
/*     */   public final ModelPart cube_r26;
/*     */   public final ModelPart cube_r27;
/*     */   public final ModelPart cube_r28;
/*     */   public final ModelPart cube_r29;
/*     */   public final ModelPart cube_r30;
/*     */   public final ModelPart cube_r31;
/*     */   public final ModelPart cube_r32;
/*     */   public final ModelPart cube_r33;
/*     */   public final ModelPart cube_r34;
/*     */   public final ModelPart cube_r35;
/*     */   public final ModelPart cube_r36;
/*     */   public final ModelPart cube_r37;
/*     */   public final ModelPart cube_r38;
/*     */   public final ModelPart cube_r39;
/*     */   public final ModelPart cube_r40;
/*     */   public final ModelPart cube_r41;
/*     */   public final ModelPart cube_r42;
/*     */   public final ModelPart cube_r43;
/*     */   public final ModelPart cube_r44;
/*     */   public final ModelPart cube_r45;
/*     */   public final ModelPart cube_r46;
/*     */   public final ModelPart cube_r47;
/*     */   public final ModelPart cube_r48;
/*     */   public final ModelPart cube_r49;
/*     */   public final ModelPart cube_r50;
/*     */   public final ModelPart cube_r51;
/*     */   public final ModelPart cube_r52;
/*     */   public final ModelPart cube_r53;
/*     */   public final ModelPart cube_r54;
/*     */   public final ModelPart cube_r55;
/*     */   public final ModelPart cube_r56;
/*     */   public final ModelPart cube_r57;
/*     */   public final ModelPart cube_r58;
/*     */   public final ModelPart cube_r59;
/*     */   public final ModelPart bone3;
/*     */   public final ModelPart cube_r60;
/*     */   public final ModelPart cube_r61;
/*     */   public final ModelPart cube_r62;
/*     */   public final ModelPart cube_r63;
/*     */   public final ModelPart cube_r64;
/*     */   public final ModelPart cube_r65;
/*     */   public final ModelPart cube_r66;
/*     */   public final ModelPart cube_r67;
/*     */   public final ModelPart cube_r68;
/*     */   public final ModelPart cube_r69;
/*     */   public final ModelPart cube_r70;
/*     */   public final ModelPart cube_r71;
/*     */   public final ModelPart cube_r72;
/*     */   public final ModelPart cube_r73;
/*     */   public final ModelPart cube_r74;
/*     */   public final ModelPart cube_r75;
/*     */   public final ModelPart cube_r76;
/*     */   public final ModelPart cube_r77;
/*     */   public final ModelPart cube_r78;
/*     */   public final ModelPart cube_r79;
/*     */   public final ModelPart cube_r80;
/*     */   public final ModelPart cube_r81;
/*     */   public final ModelPart cube_r82;
/*     */   public final ModelPart cube_r83;
/*     */   public final ModelPart cube_r84;
/*     */   public final ModelPart cube_r85;
/*     */   public final ModelPart cube_r86;
/*     */   public final ModelPart cube_r87;
/*     */   public final ModelPart cube_r88;
/*     */   public final ModelPart cube_r89;
/*     */   public final ModelPart cube_r90;
/*     */   public final ModelPart cube_r91;
/*     */   public final ModelPart cube_r92;
/*     */   public final ModelPart cube_r93;
/*     */   public final ModelPart cube_r94;
/*     */   public final ModelPart cube_r95;
/*     */   public final ModelPart cube_r96;
/*     */   public final ModelPart cube_r97;
/*     */   public final ModelPart cube_r98;
/*     */   public final ModelPart cube_r99;
/*     */   public final ModelPart cube_r100;
/*     */   public final ModelPart cube_r101;
/*     */   public final ModelPart cube_r102;
/*     */   public final ModelPart cube_r103;
/*     */   public final ModelPart cube_r104;
/*     */   public final ModelPart cube_r105;
/*     */   public final ModelPart cube_r106;
/*     */   public final ModelPart cube_r107;
/*     */   public final ModelPart cube_r108;
/*     */   public final ModelPart cube_r109;
/*     */   public final ModelPart cube_r110;
/*     */   public final ModelPart cube_r111;
/*     */   public final ModelPart cube_r112;
/*     */   public final ModelPart cube_r113;
/*     */   public final ModelPart cube_r114;
/*     */   public final ModelPart cube_r115;
/*     */   public final ModelPart cube_r116;
/*     */   public final ModelPart cube_r117;
/*     */   public final ModelPart cube_r118;
/*     */   public final ModelPart right_arm;
/*     */   public final ModelPart left_arm;
/*     */   
/*     */   public Modelwing_king(ModelPart root) {
/* 151 */     this.head = root.m_171324_("head");
/* 152 */     this.body = root.m_171324_("body");
/* 153 */     this.bone2 = this.body.m_171324_("bone2");
/* 154 */     this.cube_r1 = this.bone2.m_171324_("cube_r1");
/* 155 */     this.cube_r2 = this.bone2.m_171324_("cube_r2");
/* 156 */     this.cube_r3 = this.bone2.m_171324_("cube_r3");
/* 157 */     this.cube_r4 = this.bone2.m_171324_("cube_r4");
/* 158 */     this.cube_r5 = this.bone2.m_171324_("cube_r5");
/* 159 */     this.cube_r6 = this.bone2.m_171324_("cube_r6");
/* 160 */     this.cube_r7 = this.bone2.m_171324_("cube_r7");
/* 161 */     this.cube_r8 = this.bone2.m_171324_("cube_r8");
/* 162 */     this.cube_r9 = this.bone2.m_171324_("cube_r9");
/* 163 */     this.cube_r10 = this.bone2.m_171324_("cube_r10");
/* 164 */     this.cube_r11 = this.bone2.m_171324_("cube_r11");
/* 165 */     this.cube_r12 = this.bone2.m_171324_("cube_r12");
/* 166 */     this.cube_r13 = this.bone2.m_171324_("cube_r13");
/* 167 */     this.cube_r14 = this.bone2.m_171324_("cube_r14");
/* 168 */     this.cube_r15 = this.bone2.m_171324_("cube_r15");
/* 169 */     this.cube_r16 = this.bone2.m_171324_("cube_r16");
/* 170 */     this.cube_r17 = this.bone2.m_171324_("cube_r17");
/* 171 */     this.cube_r18 = this.bone2.m_171324_("cube_r18");
/* 172 */     this.cube_r19 = this.bone2.m_171324_("cube_r19");
/* 173 */     this.cube_r20 = this.bone2.m_171324_("cube_r20");
/* 174 */     this.cube_r21 = this.bone2.m_171324_("cube_r21");
/* 175 */     this.cube_r22 = this.bone2.m_171324_("cube_r22");
/* 176 */     this.cube_r23 = this.bone2.m_171324_("cube_r23");
/* 177 */     this.cube_r24 = this.bone2.m_171324_("cube_r24");
/* 178 */     this.cube_r25 = this.bone2.m_171324_("cube_r25");
/* 179 */     this.cube_r26 = this.bone2.m_171324_("cube_r26");
/* 180 */     this.cube_r27 = this.bone2.m_171324_("cube_r27");
/* 181 */     this.cube_r28 = this.bone2.m_171324_("cube_r28");
/* 182 */     this.cube_r29 = this.bone2.m_171324_("cube_r29");
/* 183 */     this.cube_r30 = this.bone2.m_171324_("cube_r30");
/* 184 */     this.cube_r31 = this.bone2.m_171324_("cube_r31");
/* 185 */     this.cube_r32 = this.bone2.m_171324_("cube_r32");
/* 186 */     this.cube_r33 = this.bone2.m_171324_("cube_r33");
/* 187 */     this.cube_r34 = this.bone2.m_171324_("cube_r34");
/* 188 */     this.cube_r35 = this.bone2.m_171324_("cube_r35");
/* 189 */     this.cube_r36 = this.bone2.m_171324_("cube_r36");
/* 190 */     this.cube_r37 = this.bone2.m_171324_("cube_r37");
/* 191 */     this.cube_r38 = this.bone2.m_171324_("cube_r38");
/* 192 */     this.cube_r39 = this.bone2.m_171324_("cube_r39");
/* 193 */     this.cube_r40 = this.bone2.m_171324_("cube_r40");
/* 194 */     this.cube_r41 = this.bone2.m_171324_("cube_r41");
/* 195 */     this.cube_r42 = this.bone2.m_171324_("cube_r42");
/* 196 */     this.cube_r43 = this.bone2.m_171324_("cube_r43");
/* 197 */     this.cube_r44 = this.bone2.m_171324_("cube_r44");
/* 198 */     this.cube_r45 = this.bone2.m_171324_("cube_r45");
/* 199 */     this.cube_r46 = this.bone2.m_171324_("cube_r46");
/* 200 */     this.cube_r47 = this.bone2.m_171324_("cube_r47");
/* 201 */     this.cube_r48 = this.bone2.m_171324_("cube_r48");
/* 202 */     this.cube_r49 = this.bone2.m_171324_("cube_r49");
/* 203 */     this.cube_r50 = this.bone2.m_171324_("cube_r50");
/* 204 */     this.cube_r51 = this.bone2.m_171324_("cube_r51");
/* 205 */     this.cube_r52 = this.bone2.m_171324_("cube_r52");
/* 206 */     this.cube_r53 = this.bone2.m_171324_("cube_r53");
/* 207 */     this.cube_r54 = this.bone2.m_171324_("cube_r54");
/* 208 */     this.cube_r55 = this.bone2.m_171324_("cube_r55");
/* 209 */     this.cube_r56 = this.bone2.m_171324_("cube_r56");
/* 210 */     this.cube_r57 = this.bone2.m_171324_("cube_r57");
/* 211 */     this.cube_r58 = this.bone2.m_171324_("cube_r58");
/* 212 */     this.cube_r59 = this.bone2.m_171324_("cube_r59");
/* 213 */     this.bone3 = this.body.m_171324_("bone3");
/* 214 */     this.cube_r60 = this.bone3.m_171324_("cube_r60");
/* 215 */     this.cube_r61 = this.bone3.m_171324_("cube_r61");
/* 216 */     this.cube_r62 = this.bone3.m_171324_("cube_r62");
/* 217 */     this.cube_r63 = this.bone3.m_171324_("cube_r63");
/* 218 */     this.cube_r64 = this.bone3.m_171324_("cube_r64");
/* 219 */     this.cube_r65 = this.bone3.m_171324_("cube_r65");
/* 220 */     this.cube_r66 = this.bone3.m_171324_("cube_r66");
/* 221 */     this.cube_r67 = this.bone3.m_171324_("cube_r67");
/* 222 */     this.cube_r68 = this.bone3.m_171324_("cube_r68");
/* 223 */     this.cube_r69 = this.bone3.m_171324_("cube_r69");
/* 224 */     this.cube_r70 = this.bone3.m_171324_("cube_r70");
/* 225 */     this.cube_r71 = this.bone3.m_171324_("cube_r71");
/* 226 */     this.cube_r72 = this.bone3.m_171324_("cube_r72");
/* 227 */     this.cube_r73 = this.bone3.m_171324_("cube_r73");
/* 228 */     this.cube_r74 = this.bone3.m_171324_("cube_r74");
/* 229 */     this.cube_r75 = this.bone3.m_171324_("cube_r75");
/* 230 */     this.cube_r76 = this.bone3.m_171324_("cube_r76");
/* 231 */     this.cube_r77 = this.bone3.m_171324_("cube_r77");
/* 232 */     this.cube_r78 = this.bone3.m_171324_("cube_r78");
/* 233 */     this.cube_r79 = this.bone3.m_171324_("cube_r79");
/* 234 */     this.cube_r80 = this.bone3.m_171324_("cube_r80");
/* 235 */     this.cube_r81 = this.bone3.m_171324_("cube_r81");
/* 236 */     this.cube_r82 = this.bone3.m_171324_("cube_r82");
/* 237 */     this.cube_r83 = this.bone3.m_171324_("cube_r83");
/* 238 */     this.cube_r84 = this.bone3.m_171324_("cube_r84");
/* 239 */     this.cube_r85 = this.bone3.m_171324_("cube_r85");
/* 240 */     this.cube_r86 = this.bone3.m_171324_("cube_r86");
/* 241 */     this.cube_r87 = this.bone3.m_171324_("cube_r87");
/* 242 */     this.cube_r88 = this.bone3.m_171324_("cube_r88");
/* 243 */     this.cube_r89 = this.bone3.m_171324_("cube_r89");
/* 244 */     this.cube_r90 = this.bone3.m_171324_("cube_r90");
/* 245 */     this.cube_r91 = this.bone3.m_171324_("cube_r91");
/* 246 */     this.cube_r92 = this.bone3.m_171324_("cube_r92");
/* 247 */     this.cube_r93 = this.bone3.m_171324_("cube_r93");
/* 248 */     this.cube_r94 = this.bone3.m_171324_("cube_r94");
/* 249 */     this.cube_r95 = this.bone3.m_171324_("cube_r95");
/* 250 */     this.cube_r96 = this.bone3.m_171324_("cube_r96");
/* 251 */     this.cube_r97 = this.bone3.m_171324_("cube_r97");
/* 252 */     this.cube_r98 = this.bone3.m_171324_("cube_r98");
/* 253 */     this.cube_r99 = this.bone3.m_171324_("cube_r99");
/* 254 */     this.cube_r100 = this.bone3.m_171324_("cube_r100");
/* 255 */     this.cube_r101 = this.bone3.m_171324_("cube_r101");
/* 256 */     this.cube_r102 = this.bone3.m_171324_("cube_r102");
/* 257 */     this.cube_r103 = this.bone3.m_171324_("cube_r103");
/* 258 */     this.cube_r104 = this.bone3.m_171324_("cube_r104");
/* 259 */     this.cube_r105 = this.bone3.m_171324_("cube_r105");
/* 260 */     this.cube_r106 = this.bone3.m_171324_("cube_r106");
/* 261 */     this.cube_r107 = this.bone3.m_171324_("cube_r107");
/* 262 */     this.cube_r108 = this.bone3.m_171324_("cube_r108");
/* 263 */     this.cube_r109 = this.bone3.m_171324_("cube_r109");
/* 264 */     this.cube_r110 = this.bone3.m_171324_("cube_r110");
/* 265 */     this.cube_r111 = this.bone3.m_171324_("cube_r111");
/* 266 */     this.cube_r112 = this.bone3.m_171324_("cube_r112");
/* 267 */     this.cube_r113 = this.bone3.m_171324_("cube_r113");
/* 268 */     this.cube_r114 = this.bone3.m_171324_("cube_r114");
/* 269 */     this.cube_r115 = this.bone3.m_171324_("cube_r115");
/* 270 */     this.cube_r116 = this.bone3.m_171324_("cube_r116");
/* 271 */     this.cube_r117 = this.bone3.m_171324_("cube_r117");
/* 272 */     this.cube_r118 = this.bone3.m_171324_("cube_r118");
/* 273 */     this.right_arm = root.m_171324_("right_arm");
/* 274 */     this.left_arm = root.m_171324_("left_arm");
/*     */   }
/*     */   
/*     */   public static LayerDefinition createBodyLayer() {
/* 278 */     MeshDefinition meshdefinition = new MeshDefinition();
/* 279 */     PartDefinition partdefinition = meshdefinition.m_171576_();
/* 280 */     PartDefinition head = partdefinition.m_171599_("head", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 281 */     PartDefinition head_r1 = head.m_171599_("head_r1", CubeListBuilder.m_171558_().m_171514_(19, 24).m_171480_().m_171488_(-3.0F, -3.0F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.26F)).m_171555_(false), 
/* 282 */         PartPose.m_171423_(-3.2897F, -7.3712F, 4.7014F, 0.2849F, 1.0228F, 0.1078F));
/* 283 */     PartDefinition head_r2 = head.m_171599_("head_r2", CubeListBuilder.m_171558_().m_171514_(19, 24).m_171480_().m_171488_(-3.0F, -3.0F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.26F)).m_171555_(false), 
/* 284 */         PartPose.m_171423_(-3.2897F, -7.3712F, 4.7014F, -0.6155F, 0.5236F, -0.5626F));
/* 285 */     PartDefinition head_r3 = head.m_171599_("head_r3", CubeListBuilder.m_171558_().m_171514_(19, 24).m_171480_().m_171488_(-3.0F, -3.0F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.26F)).m_171555_(false), 
/* 286 */         PartPose.m_171423_(-3.2897F, -7.3712F, 4.7014F, -0.6155F, 0.5236F, 0.2228F));
/* 287 */     PartDefinition head_r4 = head.m_171599_("head_r4", CubeListBuilder.m_171558_().m_171514_(19, 24).m_171488_(-2.0F, -3.0F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.26F)), 
/* 288 */         PartPose.m_171423_(3.2897F, -7.3712F, 4.7014F, -0.6155F, -0.5236F, -0.2228F));
/* 289 */     PartDefinition head_r5 = head.m_171599_("head_r5", CubeListBuilder.m_171558_().m_171514_(19, 24).m_171488_(-2.0F, -3.0F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.26F)), 
/* 290 */         PartPose.m_171423_(3.2897F, -7.3712F, 4.7014F, 0.2849F, -1.0228F, -0.1078F));
/* 291 */     PartDefinition head_r6 = head.m_171599_("head_r6", CubeListBuilder.m_171558_().m_171514_(19, 24).m_171488_(-2.0F, -3.0F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.26F)), 
/* 292 */         PartPose.m_171423_(3.2897F, -7.3712F, 4.7014F, -0.6155F, -0.5236F, 0.5626F));
/* 293 */     PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_().m_171514_(8, 16).m_171488_(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.m_171419_(0.0F, 0.0F, 0.0F));
/* 294 */     PartDefinition bone2 = body.m_171599_("bone2", 
/* 295 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.1951F, 6.0153F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F)).m_171514_(0, 0).m_171488_(-0.5F, -1.6864F, 8.1451F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 296 */         PartPose.m_171423_(-3.25F, 2.25F, 2.0F, 0.4363F, -1.1781F, 0.0F));
/* 297 */     PartDefinition cube_r1 = bone2.m_171599_("cube_r1", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.75F, 0.25F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.2F)), 
/* 298 */         PartPose.m_171423_(0.0F, 8.702F, -3.2097F, -1.9199F, 0.0F, 0.0F));
/* 299 */     PartDefinition cube_r2 = bone2.m_171599_("cube_r2", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 300 */         PartPose.m_171423_(0.0F, 8.702F, -3.2097F, -1.7453F, 0.0F, 0.0F));
/* 301 */     PartDefinition cube_r3 = bone2.m_171599_("cube_r3", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.2F)), 
/* 302 */         PartPose.m_171423_(0.0F, 5.5479F, -3.1828F, -1.3526F, 0.0F, 0.0F));
/* 303 */     PartDefinition cube_r4 = bone2.m_171599_("cube_r4", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, 0.5F, 7.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 304 */         PartPose.m_171423_(0.0F, 0.5982F, 10.785F, 1.0036F, 0.0F, 0.0F));
/* 305 */     PartDefinition cube_r5 = bone2.m_171599_("cube_r5", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F)), 
/* 306 */         PartPose.m_171423_(0.0F, -6.3646F, 11.6898F, 0.0436F, 0.0F, 0.0F));
/* 307 */     PartDefinition cube_r6 = bone2.m_171599_("cube_r6", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 11.5F, 1.0F, 1.0F, 10.0F, new CubeDeformation(-0.2F)), 
/* 308 */         PartPose.m_171423_(0.0F, -5.8369F, 11.3106F, 0.0873F, 0.0F, 0.0F));
/* 309 */     PartDefinition cube_r7 = bone2.m_171599_("cube_r7", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.75F, -0.75F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.2F)), 
/* 310 */         PartPose.m_171423_(0.0F, -5.157F, 23.8243F, 0.3054F, 0.0F, 0.0F));
/* 311 */     PartDefinition cube_r8 = bone2.m_171599_("cube_r8", CubeListBuilder.m_171558_().m_171514_(2, 0).m_171488_(-0.5F, -0.5F, 4.5F, 1.0F, 1.0F, 14.0F, new CubeDeformation(-0.2F)), 
/* 312 */         PartPose.m_171423_(0.0F, -5.7022F, 11.3362F, -0.0436F, 0.0F, 0.0F));
/* 313 */     PartDefinition cube_r9 = bone2.m_171599_("cube_r9", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F)), 
/* 314 */         PartPose.m_171423_(0.0F, -5.0043F, 4.7163F, 0.0436F, 0.0F, 0.0F));
/* 315 */     PartDefinition cube_r10 = bone2.m_171599_("cube_r10", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 316 */         PartPose.m_171423_(0.0F, -2.9972F, 4.7221F, 0.4363F, 0.0F, 0.0F));
/* 317 */     PartDefinition cube_r11 = bone2.m_171599_("cube_r11", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 318 */         PartPose.m_171423_(0.0F, -13.1592F, 10.3899F, 0.5236F, 0.0F, 0.0F));
/* 319 */     PartDefinition cube_r12 = bone2.m_171599_("cube_r12", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 320 */         PartPose.m_171423_(0.0F, -11.4586F, 10.6412F, 1.3526F, 0.0F, 0.0F));
/* 321 */     PartDefinition cube_r13 = bone2.m_171599_("cube_r13", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 322 */         PartPose.m_171423_(0.0F, -10.6628F, 9.2471F, 0.7854F, 0.0F, 0.0F));
/* 323 */     PartDefinition cube_r14 = bone2.m_171599_("cube_r14", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 0.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 324 */         PartPose.m_171423_(0.0F, -10.1845F, 9.9782F, 2.0071F, 0.0F, 0.0F));
/* 325 */     PartDefinition cube_r15 = bone2.m_171599_("cube_r15", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 326 */         PartPose.m_171423_(0.0F, -10.0969F, 8.9248F, 0.9163F, 0.0F, 0.0F));
/* 327 */     PartDefinition cube_r16 = bone2.m_171599_("cube_r16", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 328 */         PartPose.m_171423_(0.0F, -7.9482F, 8.1954F, 1.5708F, 0.0F, 0.0F));
/* 329 */     PartDefinition cube_r17 = bone2.m_171599_("cube_r17", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 330 */         PartPose.m_171423_(0.0F, -2.7101F, 6.7428F, 1.2217F, 0.0F, 0.0F));
/* 331 */     PartDefinition cube_r18 = bone2.m_171599_("cube_r18", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 3.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 332 */         PartPose.m_171423_(0.0F, -0.3154F, 5.8759F, 0.6545F, 0.0F, 0.0F));
/* 333 */     PartDefinition cube_r19 = bone2.m_171599_("cube_r19", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 334 */         PartPose.m_171423_(0.0F, -0.8022F, 18.6464F, -0.5236F, 0.0F, 0.0F));
/* 335 */     PartDefinition cube_r20 = bone2.m_171599_("cube_r20", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 336 */         PartPose.m_171423_(0.0F, -5.1962F, 18.5848F, 0.6981F, 0.0F, 0.0F));
/* 337 */     PartDefinition cube_r21 = bone2.m_171599_("cube_r21", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 338 */         PartPose.m_171423_(0.0F, -3.4995F, 15.6816F, 0.2182F, 0.0F, 0.0F));
/* 339 */     PartDefinition cube_r22 = bone2.m_171599_("cube_r22", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 340 */         PartPose.m_171423_(0.0F, -1.2293F, 14.9658F, -0.829F, 0.0F, 0.0F));
/* 341 */     PartDefinition cube_r23 = bone2.m_171599_("cube_r23", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 342 */         PartPose.m_171423_(0.0F, -2.3168F, 15.4745F, -0.3054F, 0.0F, 0.0F));
/* 343 */     PartDefinition cube_r24 = bone2.m_171599_("cube_r24", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 4.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 344 */         PartPose.m_171423_(0.0F, -2.1852F, 4.1327F, 0.0873F, 0.0F, 0.0F));
/* 345 */     PartDefinition cube_r25 = bone2.m_171599_("cube_r25", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 346 */         PartPose.m_171423_(0.0F, -1.4831F, 5.7903F, 0.3491F, 0.0F, 0.0F));
/* 347 */     PartDefinition cube_r26 = bone2.m_171599_("cube_r26", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 348 */         PartPose.m_171423_(0.0F, -1.6894F, 5.151F, 0.8727F, 0.0F, 0.0F));
/* 349 */     PartDefinition cube_r27 = bone2.m_171599_("cube_r27", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 0.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 350 */         PartPose.m_171423_(0.0F, -6.7277F, 4.2895F, 1.2654F, 0.0F, 0.0F));
/* 351 */     PartDefinition cube_r28 = bone2.m_171599_("cube_r28", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 352 */         PartPose.m_171423_(0.0F, -6.3665F, 4.9404F, 1.9199F, 0.0F, 0.0F));
/* 353 */     PartDefinition cube_r29 = bone2.m_171599_("cube_r29", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 354 */         PartPose.m_171423_(0.0F, -2.0907F, 4.6598F, 1.3526F, 0.0F, 0.0F));
/* 355 */     PartDefinition cube_r30 = bone2.m_171599_("cube_r30", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 356 */         PartPose.m_171423_(0.0F, -0.3865F, 5.3225F, -0.6109F, 0.0F, 0.0F));
/* 357 */     PartDefinition cube_r31 = bone2.m_171599_("cube_r31", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F)), 
/* 358 */         PartPose.m_171423_(0.0F, -3.2195F, 20.5368F, 0.3491F, 0.0F, 0.0F));
/* 359 */     PartDefinition cube_r32 = bone2.m_171599_("cube_r32", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 360 */         PartPose.m_171423_(0.0F, -3.2676F, 18.3316F, -0.3927F, 0.0F, 0.0F));
/* 361 */     PartDefinition cube_r33 = bone2.m_171599_("cube_r33", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 8.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 362 */         PartPose.m_171423_(0.0F, 2.5802F, 11.5892F, 0.4363F, 0.0F, 0.0F));
/* 363 */     PartDefinition cube_r34 = bone2.m_171599_("cube_r34", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 364 */         PartPose.m_171423_(0.0F, -0.5757F, 20.4181F, -0.6545F, 0.0F, 0.0F));
/* 365 */     PartDefinition cube_r35 = bone2.m_171599_("cube_r35", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 6.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 366 */         PartPose.m_171423_(0.0F, -0.4002F, 11.3063F, 0.0873F, 0.0F, 0.0F));
/* 367 */     PartDefinition cube_r36 = bone2.m_171599_("cube_r36", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 4.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 368 */         PartPose.m_171423_(0.0F, -1.2598F, 11.726F, -0.0436F, 0.0F, 0.0F));
/* 369 */     PartDefinition cube_r37 = bone2.m_171599_("cube_r37", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 0.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 370 */         PartPose.m_171423_(0.0F, -0.768F, 13.1733F, 0.0873F, 0.0F, 0.0F));
/* 371 */     PartDefinition cube_r38 = bone2.m_171599_("cube_r38", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 372 */         PartPose.m_171423_(0.0F, -0.2615F, 12.8299F, 0.48F, 0.0F, 0.0F));
/* 373 */     PartDefinition cube_r39 = bone2.m_171599_("cube_r39", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 374 */         PartPose.m_171423_(0.0F, -0.495F, 7.4523F, 0.6109F, 0.0F, 0.0F));
/* 375 */     PartDefinition cube_r40 = bone2.m_171599_("cube_r40", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, 2.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 376 */         PartPose.m_171423_(0.0F, -0.543F, 8.5261F, -0.4363F, 0.0F, 0.0F));
/* 377 */     PartDefinition cube_r41 = bone2.m_171599_("cube_r41", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -1.5F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 378 */         PartPose.m_171423_(0.0F, -0.4092F, 17.5911F, 0.7418F, 0.0F, 0.0F));
/* 379 */     PartDefinition cube_r42 = bone2.m_171599_("cube_r42", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 380 */         PartPose.m_171423_(0.0F, 1.0082F, 16.7946F, -0.5236F, 0.0F, 0.0F));
/* 381 */     PartDefinition cube_r43 = bone2.m_171599_("cube_r43", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 4.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 382 */         PartPose.m_171423_(0.0F, 0.5102F, 7.1067F, 0.0436F, 0.0F, 0.0F));
/* 383 */     PartDefinition cube_r44 = bone2.m_171599_("cube_r44", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 384 */         PartPose.m_171423_(0.0F, -2.6657F, 24.3507F, -0.1309F, 0.0F, 0.0F));
/* 385 */     PartDefinition cube_r45 = bone2.m_171599_("cube_r45", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 386 */         PartPose.m_171423_(0.0F, 1.5083F, 30.952F, -0.2618F, 0.0F, 0.0F));
/* 387 */     PartDefinition cube_r46 = bone2.m_171599_("cube_r46", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 388 */         PartPose.m_171423_(0.0F, -3.5141F, 30.7951F, -0.0436F, 0.0F, 0.0F));
/* 389 */     PartDefinition cube_r47 = bone2.m_171599_("cube_r47", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 390 */         PartPose.m_171423_(0.0F, -1.2702F, 29.0732F, 0.3491F, 0.0F, 0.0F));
/* 391 */     PartDefinition cube_r48 = bone2.m_171599_("cube_r48", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 392 */         PartPose.m_171423_(0.0F, 1.1695F, 25.8642F, 0.3491F, 0.0F, 0.0F));
/* 393 */     PartDefinition cube_r49 = bone2.m_171599_("cube_r49", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 394 */         PartPose.m_171423_(0.0F, 1.7569F, 21.4027F, 0.6109F, 0.0F, 0.0F));
/* 395 */     PartDefinition cube_r50 = bone2.m_171599_("cube_r50", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 396 */         PartPose.m_171423_(0.0F, 1.746F, 19.9193F, 0.0873F, 0.0F, 0.0F));
/* 397 */     PartDefinition cube_r51 = bone2.m_171599_("cube_r51", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 3.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F)), 
/* 398 */         PartPose.m_171423_(0.0F, -0.7938F, 8.3768F, -0.3054F, 0.0F, 0.0F));
/* 399 */     PartDefinition cube_r52 = bone2.m_171599_("cube_r52", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 15.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 400 */         PartPose.m_171423_(0.0F, 8.3265F, 7.1483F, 0.3054F, 0.0F, 0.0F));
/* 401 */     PartDefinition cube_r53 = bone2.m_171599_("cube_r53", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 11.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F)), 
/* 402 */         PartPose.m_171423_(0.0F, 4.3465F, 4.9152F, 0.0436F, 0.0F, 0.0F));
/* 403 */     PartDefinition cube_r54 = bone2.m_171599_("cube_r54", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 5.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F)), 
/* 404 */         PartPose.m_171423_(0.0F, 2.3635F, 5.453F, -0.1309F, 0.0F, 0.0F));
/* 405 */     PartDefinition cube_r55 = bone2.m_171599_("cube_r55", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F)), 
/* 406 */         PartPose.m_171423_(0.0F, 0.9951F, 7.4912F, -0.5236F, 0.0F, 0.0F));
/* 407 */     PartDefinition cube_r56 = bone2.m_171599_("cube_r56", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 408 */         PartPose.m_171423_(0.0F, 2.6094F, 18.328F, -0.9599F, 0.0F, 0.0F));
/* 409 */     PartDefinition cube_r57 = bone2.m_171599_("cube_r57", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 410 */         PartPose.m_171423_(0.0F, 0.8977F, 12.8067F, -0.9599F, 0.0F, 0.0F));
/* 411 */     PartDefinition cube_r58 = bone2.m_171599_("cube_r58", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.25F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.2F)), 
/* 412 */         PartPose.m_171423_(0.0F, -0.2456F, 1.3927F, 0.0873F, 0.0F, 0.0F));
/* 413 */     PartDefinition cube_r59 = bone2.m_171599_("cube_r59", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 414 */         PartPose.m_171423_(0.0F, -0.3959F, 3.2151F, 0.3054F, 0.0F, 0.0F));
/* 415 */     PartDefinition bone3 = body.m_171599_("bone3", 
/* 416 */         CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.1951F, 6.0153F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F)).m_171514_(0, 0).m_171488_(-0.5F, -1.6864F, 8.1451F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 417 */         PartPose.m_171423_(3.25F, 2.25F, 2.0F, 0.4363F, 1.1781F, 0.0F));
/* 418 */     PartDefinition cube_r60 = bone3.m_171599_("cube_r60", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.75F, 0.25F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.2F)), 
/* 419 */         PartPose.m_171423_(0.0F, 8.702F, -3.2097F, -1.9199F, 0.0F, 0.0F));
/* 420 */     PartDefinition cube_r61 = bone3.m_171599_("cube_r61", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 421 */         PartPose.m_171423_(0.0F, 8.702F, -3.2097F, -1.7453F, 0.0F, 0.0F));
/* 422 */     PartDefinition cube_r62 = bone3.m_171599_("cube_r62", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.2F)), 
/* 423 */         PartPose.m_171423_(0.0F, 5.5479F, -3.1828F, -1.3526F, 0.0F, 0.0F));
/* 424 */     PartDefinition cube_r63 = bone3.m_171599_("cube_r63", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, 0.5F, 7.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 425 */         PartPose.m_171423_(0.0F, 0.5982F, 10.785F, 1.0036F, 0.0F, 0.0F));
/* 426 */     PartDefinition cube_r64 = bone3.m_171599_("cube_r64", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F)), 
/* 427 */         PartPose.m_171423_(0.0F, -6.3646F, 11.6898F, 0.0436F, 0.0F, 0.0F));
/* 428 */     PartDefinition cube_r65 = bone3.m_171599_("cube_r65", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 11.5F, 1.0F, 1.0F, 10.0F, new CubeDeformation(-0.2F)), 
/* 429 */         PartPose.m_171423_(0.0F, -5.8369F, 11.3106F, 0.0873F, 0.0F, 0.0F));
/* 430 */     PartDefinition cube_r66 = bone3.m_171599_("cube_r66", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.75F, -0.75F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.2F)), 
/* 431 */         PartPose.m_171423_(0.0F, -5.157F, 23.8243F, 0.3054F, 0.0F, 0.0F));
/* 432 */     PartDefinition cube_r67 = bone3.m_171599_("cube_r67", CubeListBuilder.m_171558_().m_171514_(2, 0).m_171488_(-0.5F, -0.5F, 4.5F, 1.0F, 1.0F, 14.0F, new CubeDeformation(-0.2F)), 
/* 433 */         PartPose.m_171423_(0.0F, -5.7022F, 11.3362F, -0.0436F, 0.0F, 0.0F));
/* 434 */     PartDefinition cube_r68 = bone3.m_171599_("cube_r68", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F)), 
/* 435 */         PartPose.m_171423_(0.0F, -5.0043F, 4.7163F, 0.0436F, 0.0F, 0.0F));
/* 436 */     PartDefinition cube_r69 = bone3.m_171599_("cube_r69", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 437 */         PartPose.m_171423_(0.0F, -2.9972F, 4.7221F, 0.4363F, 0.0F, 0.0F));
/* 438 */     PartDefinition cube_r70 = bone3.m_171599_("cube_r70", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 439 */         PartPose.m_171423_(0.0F, -13.1592F, 10.3899F, 0.5236F, 0.0F, 0.0F));
/* 440 */     PartDefinition cube_r71 = bone3.m_171599_("cube_r71", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 441 */         PartPose.m_171423_(0.0F, -11.4586F, 10.6412F, 1.3526F, 0.0F, 0.0F));
/* 442 */     PartDefinition cube_r72 = bone3.m_171599_("cube_r72", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 443 */         PartPose.m_171423_(0.0F, -10.6628F, 9.2471F, 0.7854F, 0.0F, 0.0F));
/* 444 */     PartDefinition cube_r73 = bone3.m_171599_("cube_r73", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 0.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 445 */         PartPose.m_171423_(0.0F, -10.1845F, 9.9782F, 2.0071F, 0.0F, 0.0F));
/* 446 */     PartDefinition cube_r74 = bone3.m_171599_("cube_r74", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 447 */         PartPose.m_171423_(0.0F, -10.0969F, 8.9248F, 0.9163F, 0.0F, 0.0F));
/* 448 */     PartDefinition cube_r75 = bone3.m_171599_("cube_r75", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 449 */         PartPose.m_171423_(0.0F, -7.9482F, 8.1954F, 1.5708F, 0.0F, 0.0F));
/* 450 */     PartDefinition cube_r76 = bone3.m_171599_("cube_r76", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 451 */         PartPose.m_171423_(0.0F, -2.7101F, 6.7428F, 1.2217F, 0.0F, 0.0F));
/* 452 */     PartDefinition cube_r77 = bone3.m_171599_("cube_r77", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 3.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 453 */         PartPose.m_171423_(0.0F, -0.3154F, 5.8759F, 0.6545F, 0.0F, 0.0F));
/* 454 */     PartDefinition cube_r78 = bone3.m_171599_("cube_r78", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 455 */         PartPose.m_171423_(0.0F, -0.8022F, 18.6464F, -0.5236F, 0.0F, 0.0F));
/* 456 */     PartDefinition cube_r79 = bone3.m_171599_("cube_r79", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 457 */         PartPose.m_171423_(0.0F, -5.1962F, 18.5848F, 0.6981F, 0.0F, 0.0F));
/* 458 */     PartDefinition cube_r80 = bone3.m_171599_("cube_r80", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 459 */         PartPose.m_171423_(0.0F, -3.4995F, 15.6816F, 0.2182F, 0.0F, 0.0F));
/* 460 */     PartDefinition cube_r81 = bone3.m_171599_("cube_r81", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 461 */         PartPose.m_171423_(0.0F, -1.2293F, 14.9658F, -0.829F, 0.0F, 0.0F));
/* 462 */     PartDefinition cube_r82 = bone3.m_171599_("cube_r82", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 463 */         PartPose.m_171423_(0.0F, -2.3168F, 15.4745F, -0.3054F, 0.0F, 0.0F));
/* 464 */     PartDefinition cube_r83 = bone3.m_171599_("cube_r83", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 4.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 465 */         PartPose.m_171423_(0.0F, -2.1852F, 4.1327F, 0.0873F, 0.0F, 0.0F));
/* 466 */     PartDefinition cube_r84 = bone3.m_171599_("cube_r84", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 467 */         PartPose.m_171423_(0.0F, -1.4831F, 5.7903F, 0.3491F, 0.0F, 0.0F));
/* 468 */     PartDefinition cube_r85 = bone3.m_171599_("cube_r85", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 469 */         PartPose.m_171423_(0.0F, -1.6894F, 5.151F, 0.8727F, 0.0F, 0.0F));
/* 470 */     PartDefinition cube_r86 = bone3.m_171599_("cube_r86", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 0.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 471 */         PartPose.m_171423_(0.0F, -6.7277F, 4.2895F, 1.2654F, 0.0F, 0.0F));
/* 472 */     PartDefinition cube_r87 = bone3.m_171599_("cube_r87", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 473 */         PartPose.m_171423_(0.0F, -6.3665F, 4.9404F, 1.9199F, 0.0F, 0.0F));
/* 474 */     PartDefinition cube_r88 = bone3.m_171599_("cube_r88", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 475 */         PartPose.m_171423_(0.0F, -2.0907F, 4.6598F, 1.3526F, 0.0F, 0.0F));
/* 476 */     PartDefinition cube_r89 = bone3.m_171599_("cube_r89", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 477 */         PartPose.m_171423_(0.0F, -0.3865F, 5.3225F, -0.6109F, 0.0F, 0.0F));
/* 478 */     PartDefinition cube_r90 = bone3.m_171599_("cube_r90", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F)), 
/* 479 */         PartPose.m_171423_(0.0F, -3.2195F, 20.5368F, 0.3491F, 0.0F, 0.0F));
/* 480 */     PartDefinition cube_r91 = bone3.m_171599_("cube_r91", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 481 */         PartPose.m_171423_(0.0F, -3.2676F, 18.3316F, -0.3927F, 0.0F, 0.0F));
/* 482 */     PartDefinition cube_r92 = bone3.m_171599_("cube_r92", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 8.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 483 */         PartPose.m_171423_(0.0F, 2.5802F, 11.5892F, 0.4363F, 0.0F, 0.0F));
/* 484 */     PartDefinition cube_r93 = bone3.m_171599_("cube_r93", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 485 */         PartPose.m_171423_(0.0F, -0.5757F, 20.4181F, -0.6545F, 0.0F, 0.0F));
/* 486 */     PartDefinition cube_r94 = bone3.m_171599_("cube_r94", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 6.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 487 */         PartPose.m_171423_(0.0F, -0.4002F, 11.3063F, 0.0873F, 0.0F, 0.0F));
/* 488 */     PartDefinition cube_r95 = bone3.m_171599_("cube_r95", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 4.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 489 */         PartPose.m_171423_(0.0F, -1.2598F, 11.726F, -0.0436F, 0.0F, 0.0F));
/* 490 */     PartDefinition cube_r96 = bone3.m_171599_("cube_r96", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 0.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 491 */         PartPose.m_171423_(0.0F, -0.768F, 13.1733F, 0.0873F, 0.0F, 0.0F));
/* 492 */     PartDefinition cube_r97 = bone3.m_171599_("cube_r97", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 493 */         PartPose.m_171423_(0.0F, -0.2615F, 12.8299F, 0.48F, 0.0F, 0.0F));
/* 494 */     PartDefinition cube_r98 = bone3.m_171599_("cube_r98", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 495 */         PartPose.m_171423_(0.0F, -0.495F, 7.4523F, 0.6109F, 0.0F, 0.0F));
/* 496 */     PartDefinition cube_r99 = bone3.m_171599_("cube_r99", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -2.5F, 2.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 497 */         PartPose.m_171423_(0.0F, -0.543F, 8.5261F, -0.4363F, 0.0F, 0.0F));
/* 498 */     PartDefinition cube_r100 = bone3.m_171599_("cube_r100", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -1.5F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), 
/* 499 */         PartPose.m_171423_(0.0F, -0.4092F, 17.5911F, 0.7418F, 0.0F, 0.0F));
/* 500 */     PartDefinition cube_r101 = bone3.m_171599_("cube_r101", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 501 */         PartPose.m_171423_(0.0F, 1.0082F, 16.7946F, -0.5236F, 0.0F, 0.0F));
/* 502 */     PartDefinition cube_r102 = bone3.m_171599_("cube_r102", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 4.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 503 */         PartPose.m_171423_(0.0F, 0.5102F, 7.1067F, 0.0436F, 0.0F, 0.0F));
/* 504 */     PartDefinition cube_r103 = bone3.m_171599_("cube_r103", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 505 */         PartPose.m_171423_(0.0F, -2.6657F, 24.3507F, -0.1309F, 0.0F, 0.0F));
/* 506 */     PartDefinition cube_r104 = bone3.m_171599_("cube_r104", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 507 */         PartPose.m_171423_(0.0F, 1.5083F, 30.952F, -0.2618F, 0.0F, 0.0F));
/* 508 */     PartDefinition cube_r105 = bone3.m_171599_("cube_r105", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 509 */         PartPose.m_171423_(0.0F, -3.5141F, 30.7951F, -0.0436F, 0.0F, 0.0F));
/* 510 */     PartDefinition cube_r106 = bone3.m_171599_("cube_r106", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 511 */         PartPose.m_171423_(0.0F, -1.2702F, 29.0732F, 0.3491F, 0.0F, 0.0F));
/* 512 */     PartDefinition cube_r107 = bone3.m_171599_("cube_r107", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 513 */         PartPose.m_171423_(0.0F, 1.1695F, 25.8642F, 0.3491F, 0.0F, 0.0F));
/* 514 */     PartDefinition cube_r108 = bone3.m_171599_("cube_r108", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 515 */         PartPose.m_171423_(0.0F, 1.7569F, 21.4027F, 0.6109F, 0.0F, 0.0F));
/* 516 */     PartDefinition cube_r109 = bone3.m_171599_("cube_r109", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 517 */         PartPose.m_171423_(0.0F, 1.746F, 19.9193F, 0.0873F, 0.0F, 0.0F));
/* 518 */     PartDefinition cube_r110 = bone3.m_171599_("cube_r110", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 3.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F)), 
/* 519 */         PartPose.m_171423_(0.0F, -0.7938F, 8.3768F, -0.3054F, 0.0F, 0.0F));
/* 520 */     PartDefinition cube_r111 = bone3.m_171599_("cube_r111", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 15.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), 
/* 521 */         PartPose.m_171423_(0.0F, 8.3265F, 7.1483F, 0.3054F, 0.0F, 0.0F));
/* 522 */     PartDefinition cube_r112 = bone3.m_171599_("cube_r112", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 11.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F)), 
/* 523 */         PartPose.m_171423_(0.0F, 4.3465F, 4.9152F, 0.0436F, 0.0F, 0.0F));
/* 524 */     PartDefinition cube_r113 = bone3.m_171599_("cube_r113", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, 5.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F)), 
/* 525 */         PartPose.m_171423_(0.0F, 2.3635F, 5.453F, -0.1309F, 0.0F, 0.0F));
/* 526 */     PartDefinition cube_r114 = bone3.m_171599_("cube_r114", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F)), 
/* 527 */         PartPose.m_171423_(0.0F, 0.9951F, 7.4912F, -0.5236F, 0.0F, 0.0F));
/* 528 */     PartDefinition cube_r115 = bone3.m_171599_("cube_r115", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), 
/* 529 */         PartPose.m_171423_(0.0F, 2.6094F, 18.328F, -0.9599F, 0.0F, 0.0F));
/* 530 */     PartDefinition cube_r116 = bone3.m_171599_("cube_r116", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), 
/* 531 */         PartPose.m_171423_(0.0F, 0.8977F, 12.8067F, -0.9599F, 0.0F, 0.0F));
/* 532 */     PartDefinition cube_r117 = bone3.m_171599_("cube_r117", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.25F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.2F)), 
/* 533 */         PartPose.m_171423_(0.0F, -0.2456F, 1.3927F, 0.0873F, 0.0F, 0.0F));
/* 534 */     PartDefinition cube_r118 = bone3.m_171599_("cube_r118", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), 
/* 535 */         PartPose.m_171423_(0.0F, -0.3959F, 3.2151F, 0.3054F, 0.0F, 0.0F));
/* 536 */     PartDefinition right_arm = partdefinition.m_171599_("right_arm", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 537 */     PartDefinition left_arm = partdefinition.m_171599_("left_arm", CubeListBuilder.m_171558_(), PartPose.m_171419_(0.0F, 24.0F, 0.0F));
/* 538 */     return LayerDefinition.m_171565_(meshdefinition, 32, 32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 543 */     this.head.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 544 */     this.body.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 545 */     this.right_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/* 546 */     this.left_arm.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\model\Modelwing_king.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */