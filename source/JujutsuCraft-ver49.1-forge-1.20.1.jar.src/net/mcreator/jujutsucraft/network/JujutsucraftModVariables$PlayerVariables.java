/*     */ package net.mcreator.jujutsucraft.network;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.nbt.Tag;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraftforge.network.PacketDistributor;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PlayerVariables
/*     */ {
/*     */   public boolean flag_shift = false;
/*     */   public boolean flag_sukuna = false;
/*     */   public boolean FlagSixEyes = false;
/*     */   public boolean noChangeTechnique = false;
/*     */   public boolean PassiveTechnique = false;
/*     */   public boolean PhysicalAttack = false;
/*     */   public boolean PlayerFlag_A = false;
/*     */   public boolean PlayerFlag_B = false;
/*     */   public boolean SecondTechnique = false;
/* 326 */   public double cnt_curse1 = 0.0D;
/* 327 */   public double friend_num_keep = 0.0D;
/* 328 */   public double PlayerCharge = 0.0D;
/* 329 */   public double PlayerCursePower = 10.0D;
/* 330 */   public double PlayerCursePowerChange = 0.0D;
/* 331 */   public double PlayerCursePowerFormer = 10.0D;
/* 332 */   public double PlayerCursePowerMAX = 10.0D;
/* 333 */   public double PlayerCurseTechnique = 0.0D;
/* 334 */   public double PlayerCurseTechnique2 = 0.0D;
/* 335 */   public double PlayerExperience = 0.0D;
/* 336 */   public double PlayerFame = 0.0D;
/* 337 */   public double PlayerLevel = 1.0D;
/* 338 */   public double PlayerProfession = 0.0D;
/* 339 */   public double PlayerSelectCurseTechnique = 0.0D;
/* 340 */   public double PlayerSelectCurseTechniqueCost = 0.0D;
/* 341 */   public double PlayerSelectCurseTechniqueCostOrgin = 0.0D;
/* 342 */   public double PlayerTechniqueUsedNumber = 0.0D;
/* 343 */   public String OVERLAY1 = "";
/* 344 */   public String OVERLAY2 = "";
/* 345 */   public String OverlayCost = "Cost";
/* 346 */   public String OverlayCursePower = "Cursed Energy";
/* 347 */   public String PlayerSelectCurseTechniqueName = "";
/* 348 */   public ItemStack BodyItem = ItemStack.f_41583_;
/*     */   public boolean use_mainSkill = false;
/*     */   
/*     */   public void syncPlayerVariables(Entity entity) {
/* 352 */     if (entity instanceof ServerPlayer) { ServerPlayer serverPlayer = (ServerPlayer)entity;
/* 353 */       Objects.requireNonNull(entity.m_9236_()); JujutsucraftMod.PACKET_HANDLER.send(PacketDistributor.DIMENSION.with(entity.m_9236_()::m_46472_), new JujutsucraftModVariables.PlayerVariablesSyncMessage(this, entity.m_19879_())); }
/*     */   
/*     */   }
/*     */   public Tag writeNBT() {
/* 357 */     CompoundTag nbt = new CompoundTag();
/* 358 */     nbt.m_128379_("flag_shift", this.flag_shift);
/* 359 */     nbt.m_128379_("flag_sukuna", this.flag_sukuna);
/* 360 */     nbt.m_128379_("FlagSixEyes", this.FlagSixEyes);
/* 361 */     nbt.m_128379_("noChangeTechnique", this.noChangeTechnique);
/* 362 */     nbt.m_128379_("PassiveTechnique", this.PassiveTechnique);
/* 363 */     nbt.m_128379_("PhysicalAttack", this.PhysicalAttack);
/* 364 */     nbt.m_128379_("PlayerFlag_A", this.PlayerFlag_A);
/* 365 */     nbt.m_128379_("PlayerFlag_B", this.PlayerFlag_B);
/* 366 */     nbt.m_128379_("SecondTechnique", this.SecondTechnique);
/* 367 */     nbt.m_128347_("cnt_curse1", this.cnt_curse1);
/* 368 */     nbt.m_128347_("friend_num_keep", this.friend_num_keep);
/* 369 */     nbt.m_128347_("PlayerCharge", this.PlayerCharge);
/* 370 */     nbt.m_128347_("PlayerCursePower", this.PlayerCursePower);
/* 371 */     nbt.m_128347_("PlayerCursePowerChange", this.PlayerCursePowerChange);
/* 372 */     nbt.m_128347_("PlayerCursePowerFormer", this.PlayerCursePowerFormer);
/* 373 */     nbt.m_128347_("PlayerCursePowerMAX", this.PlayerCursePowerMAX);
/* 374 */     nbt.m_128347_("PlayerCurseTechnique", this.PlayerCurseTechnique);
/* 375 */     nbt.m_128347_("PlayerCurseTechnique2", this.PlayerCurseTechnique2);
/* 376 */     nbt.m_128347_("PlayerExperience", this.PlayerExperience);
/* 377 */     nbt.m_128347_("PlayerFame", this.PlayerFame);
/* 378 */     nbt.m_128347_("PlayerLevel", this.PlayerLevel);
/* 379 */     nbt.m_128347_("PlayerProfession", this.PlayerProfession);
/* 380 */     nbt.m_128347_("PlayerSelectCurseTechnique", this.PlayerSelectCurseTechnique);
/* 381 */     nbt.m_128347_("PlayerSelectCurseTechniqueCost", this.PlayerSelectCurseTechniqueCost);
/* 382 */     nbt.m_128347_("PlayerSelectCurseTechniqueCostOrgin", this.PlayerSelectCurseTechniqueCostOrgin);
/* 383 */     nbt.m_128347_("PlayerTechniqueUsedNumber", this.PlayerTechniqueUsedNumber);
/* 384 */     nbt.m_128359_("OVERLAY1", this.OVERLAY1);
/* 385 */     nbt.m_128359_("OVERLAY2", this.OVERLAY2);
/* 386 */     nbt.m_128359_("OverlayCost", this.OverlayCost);
/* 387 */     nbt.m_128359_("OverlayCursePower", this.OverlayCursePower);
/* 388 */     nbt.m_128359_("PlayerSelectCurseTechniqueName", this.PlayerSelectCurseTechniqueName);
/* 389 */     nbt.m_128365_("BodyItem", (Tag)this.BodyItem.m_41739_(new CompoundTag()));
/* 390 */     nbt.m_128379_("use_mainSkill", this.use_mainSkill);
/* 391 */     return (Tag)nbt;
/*     */   }
/*     */   
/*     */   public void readNBT(Tag tag) {
/* 395 */     if (tag == null) {
/* 396 */       tag = writeNBT();
/*     */     }
/* 398 */     CompoundTag nbt = (CompoundTag)tag;
/* 399 */     if (nbt == null) {
/* 400 */       nbt = (CompoundTag)writeNBT();
/*     */     }
/* 402 */     this.flag_shift = nbt.m_128471_("flag_shift");
/* 403 */     this.flag_sukuna = nbt.m_128471_("flag_sukuna");
/* 404 */     this.FlagSixEyes = nbt.m_128471_("FlagSixEyes");
/* 405 */     this.noChangeTechnique = nbt.m_128471_("noChangeTechnique");
/* 406 */     this.PassiveTechnique = nbt.m_128471_("PassiveTechnique");
/* 407 */     this.PhysicalAttack = nbt.m_128471_("PhysicalAttack");
/* 408 */     this.PlayerFlag_A = nbt.m_128471_("PlayerFlag_A");
/* 409 */     this.PlayerFlag_B = nbt.m_128471_("PlayerFlag_B");
/* 410 */     this.SecondTechnique = nbt.m_128471_("SecondTechnique");
/* 411 */     this.cnt_curse1 = nbt.m_128459_("cnt_curse1");
/* 412 */     this.friend_num_keep = nbt.m_128459_("friend_num_keep");
/* 413 */     this.PlayerCharge = nbt.m_128459_("PlayerCharge");
/* 414 */     this.PlayerCursePower = nbt.m_128459_("PlayerCursePower");
/* 415 */     this.PlayerCursePowerChange = nbt.m_128459_("PlayerCursePowerChange");
/* 416 */     this.PlayerCursePowerFormer = nbt.m_128459_("PlayerCursePowerFormer");
/* 417 */     this.PlayerCursePowerMAX = nbt.m_128459_("PlayerCursePowerMAX");
/* 418 */     this.PlayerCurseTechnique = nbt.m_128459_("PlayerCurseTechnique");
/* 419 */     this.PlayerCurseTechnique2 = nbt.m_128459_("PlayerCurseTechnique2");
/* 420 */     this.PlayerExperience = nbt.m_128459_("PlayerExperience");
/* 421 */     this.PlayerFame = nbt.m_128459_("PlayerFame");
/* 422 */     this.PlayerLevel = nbt.m_128459_("PlayerLevel");
/* 423 */     this.PlayerProfession = nbt.m_128459_("PlayerProfession");
/* 424 */     this.PlayerSelectCurseTechnique = nbt.m_128459_("PlayerSelectCurseTechnique");
/* 425 */     this.PlayerSelectCurseTechniqueCost = nbt.m_128459_("PlayerSelectCurseTechniqueCost");
/* 426 */     this.PlayerSelectCurseTechniqueCostOrgin = nbt.m_128459_("PlayerSelectCurseTechniqueCostOrgin");
/* 427 */     this.PlayerTechniqueUsedNumber = nbt.m_128459_("PlayerTechniqueUsedNumber");
/* 428 */     this.OVERLAY1 = nbt.m_128461_("OVERLAY1");
/* 429 */     this.OVERLAY2 = nbt.m_128461_("OVERLAY2");
/* 430 */     this.OverlayCost = nbt.m_128461_("OverlayCost");
/* 431 */     this.OverlayCursePower = nbt.m_128461_("OverlayCursePower");
/* 432 */     this.PlayerSelectCurseTechniqueName = nbt.m_128461_("PlayerSelectCurseTechniqueName");
/* 433 */     this.BodyItem = ItemStack.m_41712_(nbt.m_128469_("BodyItem"));
/* 434 */     this.use_mainSkill = nbt.m_128471_("use_mainSkill");
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\network\JujutsucraftModVariables$PlayerVariables.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */