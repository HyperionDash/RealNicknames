package com.nitron.nickname;

import com.nitron.nickname.config.RealNicknameConfig;
import com.nitron.nickname.content.command.NickCommand;
import com.nitron.nickname.content.command.NickOtherCommand;
import eu.midnightdust.lib.config.MidnightConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;

import java.util.regex.Pattern;

public class RealNickname implements ModInitializer {
	public static final String MOD_ID = "nickname";
	private static final Pattern HEX_PATTERN = Pattern.compile("^#?[a-fA-F0-9]{6}$");

	@Override
	public void onInitialize() {
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, registrationEnvironment) -> {
			NickCommand.register(dispatcher);
			NickOtherCommand.register(dispatcher);
		});
		MidnightConfig.register(MOD_ID, RealNicknameConfig.class);
	}

	public static boolean isValidHex(String string) {
		return string != null && HEX_PATTERN.matcher(string).matches();
	}
	public static int convertToHex(String hexString) {
		hexString = hexString.replace("#", "");
		return Integer.parseInt(hexString, 16);
	}
}
