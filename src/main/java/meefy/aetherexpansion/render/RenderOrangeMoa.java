package meefy.aetherexpansion.render;

import meefy.aetherexpansion.entities.EntityOrangeMoa;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.MathHelper;
import net.minecraft.src.ModelBase;
import net.minecraft.src.RenderLiving;
import net.PeytonPlayz585.opengl.*;

public class RenderOrangeMoa extends RenderLiving {
	public RenderOrangeMoa(ModelBase modelbase, float f) {
		super(modelbase, f);
	}

	public void renderChicken(EntityOrangeMoa entitymoa, double d, double d1, double d2, float f, float f1) {
		super.doRenderLiving(entitymoa, d, d1, d2, f, f1);
	}

	protected float getWingRotation(EntityOrangeMoa entitymoa, float f) {
		float f1 = entitymoa.field_756_e + (entitymoa.field_752_b - entitymoa.field_756_e) * f;
		float f2 = entitymoa.field_757_d + (entitymoa.destPos - entitymoa.field_757_d) * f;
		return (MathHelper.sin(f1) + 1.0F) * f2;
	}

	protected float func_170_d(EntityLiving entityliving, float f) {
		return this.getWingRotation((EntityOrangeMoa)entityliving, f);
	}

	public void doRenderLiving(EntityLiving entityliving, double d, double d1, double d2, float f, float f1) {
		this.renderChicken((EntityOrangeMoa)entityliving, d, d1, d2, f, f1);
	}

	public void doRender(Entity entity, double d, double d1, double d2, float f, float f1) {
		this.renderChicken((EntityOrangeMoa)entity, d, d1, d2, f, f1);
	}

	protected void scalemoa() {
		GL11.glScalef(1.8F, 1.8F, 1.8F);
	}

	protected void preRenderCallback(EntityLiving entityliving, float f) {
		if(!(entityliving instanceof EntityOrangeMoa) || !((EntityOrangeMoa)entityliving).getBaby()) {
			this.scalemoa();
		}
	}
}
