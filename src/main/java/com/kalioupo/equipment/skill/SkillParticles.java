package com.kalioupo.equipment.skill;

import com.kalioupo.equipment.config.ModConfig;

/**
 * One place that answers "how loud should skill visuals be?".
 *
 * <p>Four levels, because a single on/off switch could not describe the actual problem: the
 * starlight sonic boom draws a dense line of END_ROD/particles and is the only effect that really
 * gets in the way, while a lightning spark burst is a blink and can stay. Low levels thin the
 * effects out and space them further apart rather than making them faster.</p>
 *
 * <ul>
 *   <li>{@link #OFF} - nothing at all, not even the charged-blade sparkle</li>
 *   <li>{@link #LOW} - the beam keeps only a sparse starlight trail, other skills keep a token burst</li>
 *   <li>{@link #MEDIUM} - roughly half density</li>
 *   <li>{@link #HIGH} - the full effect</li>
 * </ul>
 */
public final class SkillParticles {
	public static final int OFF = 0;
	public static final int LOW = 1;
	public static final int MEDIUM = 2;
	public static final int HIGH = 3;

	private SkillParticles() {
	}

	public static int level() {
		return ModConfig.get().particleLevel();
	}

	public static boolean on() {
		return level() > OFF;
	}
}
