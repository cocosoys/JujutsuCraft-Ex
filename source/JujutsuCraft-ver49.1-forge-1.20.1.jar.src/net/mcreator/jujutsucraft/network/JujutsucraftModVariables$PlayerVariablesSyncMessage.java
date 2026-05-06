/*     */ package net.mcreator.jujutsucraft.network;
/*     */ 
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.nbt.Tag;
/*     */ import net.minecraft.network.FriendlyByteBuf;
/*     */ import net.minecraftforge.network.NetworkEvent;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PlayerVariablesSyncMessage
/*     */ {
/*     */   private final int target;
/*     */   private final JujutsucraftModVariables.PlayerVariables data;
/*     */   
/*     */   public PlayerVariablesSyncMessage(FriendlyByteBuf buffer) {
/* 448 */     this.data = new JujutsucraftModVariables.PlayerVariables();
/* 449 */     this.data.readNBT((Tag)buffer.m_130260_());
/* 450 */     this.target = buffer.readInt();
/*     */   }
/*     */   
/*     */   public PlayerVariablesSyncMessage(JujutsucraftModVariables.PlayerVariables data, int entityid) {
/* 454 */     this.data = data;
/* 455 */     this.target = entityid;
/*     */   }
/*     */   
/*     */   public static void buffer(PlayerVariablesSyncMessage message, FriendlyByteBuf buffer) {
/* 459 */     buffer.m_130079_((CompoundTag)message.data.writeNBT());
/* 460 */     buffer.writeInt(message.target);
/*     */   }
/*     */   
/*     */   public static void handler(PlayerVariablesSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
/* 464 */     NetworkEvent.Context context = contextSupplier.get();
/* 465 */     context.enqueueWork(() -> {
/*     */           if (!context.getDirection().getReceptionSide().isServer()) {
/*     */             JujutsucraftModVariables.PlayerVariables variables = (JujutsucraftModVariables.PlayerVariables)(Minecraft.m_91087_()).f_91074_.m_9236_().m_6815_(message.target).getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables());
/*     */             variables.flag_shift = message.data.flag_shift;
/*     */             variables.flag_sukuna = message.data.flag_sukuna;
/*     */             variables.FlagSixEyes = message.data.FlagSixEyes;
/*     */             variables.noChangeTechnique = message.data.noChangeTechnique;
/*     */             variables.PassiveTechnique = message.data.PassiveTechnique;
/*     */             variables.PhysicalAttack = message.data.PhysicalAttack;
/*     */             variables.PlayerFlag_A = message.data.PlayerFlag_A;
/*     */             variables.PlayerFlag_B = message.data.PlayerFlag_B;
/*     */             variables.SecondTechnique = message.data.SecondTechnique;
/*     */             variables.cnt_curse1 = message.data.cnt_curse1;
/*     */             variables.friend_num_keep = message.data.friend_num_keep;
/*     */             variables.PlayerCharge = message.data.PlayerCharge;
/*     */             variables.PlayerCursePower = message.data.PlayerCursePower;
/*     */             variables.PlayerCursePowerChange = message.data.PlayerCursePowerChange;
/*     */             variables.PlayerCursePowerFormer = message.data.PlayerCursePowerFormer;
/*     */             variables.PlayerCursePowerMAX = message.data.PlayerCursePowerMAX;
/*     */             variables.PlayerCurseTechnique = message.data.PlayerCurseTechnique;
/*     */             variables.PlayerCurseTechnique2 = message.data.PlayerCurseTechnique2;
/*     */             variables.PlayerExperience = message.data.PlayerExperience;
/*     */             variables.PlayerFame = message.data.PlayerFame;
/*     */             variables.PlayerLevel = message.data.PlayerLevel;
/*     */             variables.PlayerProfession = message.data.PlayerProfession;
/*     */             variables.PlayerSelectCurseTechnique = message.data.PlayerSelectCurseTechnique;
/*     */             variables.PlayerSelectCurseTechniqueCost = message.data.PlayerSelectCurseTechniqueCost;
/*     */             variables.PlayerSelectCurseTechniqueCostOrgin = message.data.PlayerSelectCurseTechniqueCostOrgin;
/*     */             variables.PlayerTechniqueUsedNumber = message.data.PlayerTechniqueUsedNumber;
/*     */             variables.OVERLAY1 = message.data.OVERLAY1;
/*     */             variables.OVERLAY2 = message.data.OVERLAY2;
/*     */             variables.OverlayCost = message.data.OverlayCost;
/*     */             variables.OverlayCursePower = message.data.OverlayCursePower;
/*     */             variables.PlayerSelectCurseTechniqueName = message.data.PlayerSelectCurseTechniqueName;
/*     */             variables.BodyItem = message.data.BodyItem;
/*     */             variables.use_mainSkill = message.data.use_mainSkill;
/*     */           } 
/*     */         });
/* 503 */     context.setPacketHandled(true);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\network\JujutsucraftModVariables$PlayerVariablesSyncMessage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */