package net.mine_diver.aethermp.render;

import net.mine_diver.aethermp.Core;
import net.minecraft.src.AetherItems;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.GuiMainMenu;
import net.minecraft.src.ItemMoreArmor;
import net.minecraft.src.ItemStack;
import net.minecraft.src.MathHelper;
import net.minecraft.src.ModLoader;
import net.minecraft.src.ModelBiped;
import net.minecraft.src.RenderPlayerAether;
import net.PeytonPlayz585.opengl.*;


public class RenderOtherPlayerMPAether extends RenderPlayerAether {
	public RenderOtherPlayerMPAether() {
	}

	protected boolean setEnergyShieldBrightness(EntityPlayer player, int i, float f) {
		if(i != 0) {
			return false;
		} else {
			ItemStack[] inv = Core.getPlayer(player).inv;
			boolean flag = inv != null && inv[3] != null && inv[3].itemID == AetherItems.RepShield.shiftedIndex;
			if(flag) {
				if(inv[3].getItemDamage() == 1) {
					this.loadTexture("/aether/mobs/energyGlow.png");
					GL11.glEnable(GL11.GL_NORMALIZE);
					GL11.glEnable(GL11.GL_BLEND);
					GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
					GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
				} else {
					GL11.glEnable(GL11.GL_NORMALIZE);
					GL11.glEnable(GL11.GL_BLEND);
					GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
					this.loadTexture("/aether/mobs/energyNotGlow.png");
				}

				return true;
			} else {
				return false;
			}
		}
	}

	public void doRenderMisc(EntityPlayer player, double d, double d1, double d2, float f, float f1) {
		GL11.glPushMatrix();
		GL11.glEnable(GL11.GL_CULL_FACE);
		this.modelMisc.onGround = this.func_167_c(player, f1);
		this.modelMisc.isRiding = player.isRiding();

		try {
			float f2 = player.prevRenderYawOffset + (player.renderYawOffset - player.prevRenderYawOffset) * f1;
			float f3 = player.prevRotationYaw + (player.rotationYaw - player.prevRotationYaw) * f1;
			float f4 = player.prevRotationPitch + (player.rotationPitch - player.prevRotationPitch) * f1;
			this.func_22012_b(player, d, d1, d2);
			float f5 = this.func_170_d(player, f1);
			this.rotateCorpse(player, f5, f2, f1);
			float f6 = 1.0F / 16.0F;
			GL11.glEnable(GL12.GL_RESCALE_NORMAL);
			GL11.glScalef(-1.0F, -1.0F, 1.0F);
			this.preRenderCallback(player, f1);
			GL11.glTranslatef(0.0F, -24.0F * f6 - 0.0078125F, 0.0F);
			float f7 = player.field_705_Q + (player.field_704_R - player.field_705_Q) * f1;
			float f8 = player.field_703_S - player.field_704_R * (1.0F - f1);
			if(f7 > 1.0F) {
				f7 = 1.0F;
			}

			GL11.glEnable(GL11.GL_ALPHA_TEST);
			this.modelMisc.setRotationAngles(f8, f7, f5, f3 - f2, f4, f6);
			float brightness = player.getEntityBrightness(f);
			ItemStack[] inv = Core.getPlayer(player).inv;
			ItemMoreArmor glove;
			int colour;
			float red;
			float green;
			float blue;
			if(inv[0] != null && inv[0].itemID != -1) {
				glove = (ItemMoreArmor)inv[0].getItem();
				this.loadTexture(glove.texture);
				colour = glove.getColorFromDamage(0);
				red = (float)(colour >> 16 & 255) / 255.0F;
				green = (float)(colour >> 8 & 255) / 255.0F;
				blue = (float)(colour & 255) / 255.0F;
				if(glove.colouriseRender) {
					GL11.glColor3f(red * brightness, green * brightness, blue * brightness);
				} else {
					GL11.glColor3f(brightness, brightness, brightness);
				}

				this.modelMisc.bipedBody.render(f6);
			}

			if(inv[1] != null && inv[1].itemID != -1) {
				glove = (ItemMoreArmor)inv[1].getItem();
				this.loadTexture(glove.texture);
				colour = glove.getColorFromDamage(0);
				red = (float)(colour >> 16 & 255) / 255.0F;
				green = (float)(colour >> 8 & 255) / 255.0F;
				blue = (float)(colour & 255) / 255.0F;
				if(glove.colouriseRender) {
					GL11.glColor3f(red * brightness, green * brightness, blue * brightness);
				} else {
					GL11.glColor3f(brightness, brightness, brightness);
				}

				this.modelMisc.bipedLeftArm.render(f6);
				this.modelMisc.bipedRightArm.render(f6);
			}

			GL11.glDisable(GL11.GL_BLEND);
			GL11.glDisable(GL12.GL_RESCALE_NORMAL);
		} catch (Exception var24) {
		}

		GL11.glPopMatrix();
	}

	public void renderCape(EntityPlayer entityplayer, float f) {
		ItemStack[] inv = Core.getPlayer(entityplayer).inv;
		if(inv[2] != null) {
			ItemStack cape = inv[2];
			if(cape.itemID == AetherItems.RepShield.shiftedIndex || cape.itemID == -1) {
				return;
			}

			this.loadTexture(((ItemMoreArmor)cape.getItem()).texture);
			GL11.glPushMatrix();
			GL11.glTranslatef(0.0F, 0.0F, 2.0F / 16.0F);
			double d = entityplayer.field_20066_r + (entityplayer.field_20063_u - entityplayer.field_20066_r) * (double)f - (entityplayer.prevPosX + (entityplayer.posX - entityplayer.prevPosX) * (double)f);
			double d1 = entityplayer.field_20065_s + (entityplayer.field_20062_v - entityplayer.field_20065_s) * (double)f - (entityplayer.prevPosY + (entityplayer.posY - entityplayer.prevPosY) * (double)f);
			double d2 = entityplayer.field_20064_t + (entityplayer.field_20061_w - entityplayer.field_20064_t) * (double)f - (entityplayer.prevPosZ + (entityplayer.posZ - entityplayer.prevPosZ) * (double)f);
			float f8 = entityplayer.prevRenderYawOffset + (entityplayer.renderYawOffset - entityplayer.prevRenderYawOffset) * f;
			double d3 = (double)MathHelper.sin(f8 * 3.141593F / 180.0F);
			double d4 = (double)(-MathHelper.cos(f8 * 3.141593F / 180.0F));
			float f9 = (float)d1 * 10.0F;
			if(f9 < -6.0F) {
				f9 = -6.0F;
			}

			if(f9 > 32.0F) {
				f9 = 32.0F;
			}

			float f10 = (float)(d * d3 + d2 * d4) * 100.0F;
			float f11 = (float)(d * d4 - d2 * d3) * 100.0F;
			if(f10 < 0.0F) {
				f10 = 0.0F;
			}

			float f12 = entityplayer.field_775_e + (entityplayer.field_774_f - entityplayer.field_775_e) * f;
			f9 += MathHelper.sin((entityplayer.prevDistanceWalkedModified + (entityplayer.distanceWalkedModified - entityplayer.prevDistanceWalkedModified) * f) * 6.0F) * 32.0F * f12;
			if(entityplayer.isSneaking()) {
				f9 += 25.0F;
			}

			GL11.glRotatef(6.0F + f10 / 2.0F + f9, 1.0F, 0.0F, 0.0F);
			GL11.glRotatef(f11 / 2.0F, 0.0F, 0.0F, 1.0F);
			GL11.glRotatef(-f11 / 2.0F, 0.0F, 1.0F, 0.0F);
			GL11.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
			this.modelCape.renderCloak(1.0F / 16.0F);
			GL11.glPopMatrix();
		}

	}

	public void doRenderShadowAndFire(Entity entity, double d, double d1, double d2, float f, float f1) {
		if(!this.invisible((EntityPlayer)entity)) {
			super.doRenderShadowAndFire(entity, d, d1, d2, f, f1);
		}

	}

	public boolean invisible(EntityPlayer player) {
		ItemStack[] inv = Core.getPlayer(player).inv;
		return !player.isSwinging && inv[2] != null && inv[2].itemID == AetherItems.InvisibilityCloak.shiftedIndex ? true : GuiMainMenu.mmactive;
	}
}
