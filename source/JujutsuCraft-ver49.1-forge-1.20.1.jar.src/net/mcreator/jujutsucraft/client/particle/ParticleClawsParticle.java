/*    */ package net.mcreator.jujutsucraft.client.particle;
/*    */ 
/*    */ import net.minecraft.client.multiplayer.ClientLevel;
/*    */ import net.minecraft.client.particle.Particle;
/*    */ import net.minecraft.client.particle.ParticleProvider;
/*    */ import net.minecraft.client.particle.ParticleRenderType;
/*    */ import net.minecraft.client.particle.SpriteSet;
/*    */ import net.minecraft.client.particle.TextureSheetParticle;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.SimpleParticleType;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ 
/*    */ @OnlyIn(Dist.CLIENT)
/*    */ public class ParticleClawsParticle
/*    */   extends TextureSheetParticle {
/*    */   public static ParticleClawsParticleProvider provider(SpriteSet spriteSet) {
/* 18 */     return new ParticleClawsParticleProvider(spriteSet);
/*    */   }
/*    */   private final SpriteSet spriteSet;
/*    */   
/*    */   public static class ParticleClawsParticleProvider implements ParticleProvider<SimpleParticleType> { private final SpriteSet spriteSet;
/*    */     
/*    */     public ParticleClawsParticleProvider(SpriteSet spriteSet) {
/* 25 */       this.spriteSet = spriteSet;
/*    */     }
/*    */     
/*    */     public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
/* 29 */       return (Particle)new ParticleClawsParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, this.spriteSet);
/*    */     } }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected ParticleClawsParticle(ClientLevel world, double x, double y, double z, double vx, double vy, double vz, SpriteSet spriteSet) {
/* 36 */     super(world, x, y, z);
/* 37 */     this.spriteSet = spriteSet;
/* 38 */     m_107250_(1.0F, 1.0F);
/* 39 */     this.f_107663_ *= 12.0F;
/* 40 */     this.f_107225_ = 7;
/* 41 */     this.f_107226_ = 0.0F;
/* 42 */     this.f_107219_ = false;
/* 43 */     this.f_107215_ = vx * 1.0D;
/* 44 */     this.f_107216_ = vy * 1.0D;
/* 45 */     this.f_107217_ = vz * 1.0D;
/* 46 */     m_108339_(spriteSet);
/*    */   }
/*    */ 
/*    */   
/*    */   public ParticleRenderType m_7556_() {
/* 51 */     return ParticleRenderType.f_107431_;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_5989_() {
/* 56 */     super.m_5989_();
/* 57 */     if (!this.f_107220_)
/* 58 */       m_108337_(this.spriteSet.m_5819_(this.f_107224_ / 1 % 8 + 1, 8)); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\particle\ParticleClawsParticle.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */