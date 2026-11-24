package com.nitron.nickname;

import com.nitron.nickname.commands.NickCommand;
import com.nitron.nickname.config.RealNicknameConfig;
import eu.midnightdust.lib.config.MidnightConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.regex.Pattern;

public class RealNickname implements ModInitializer {
	public static final String MOD_ID = "nickname";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final Pattern HEX_PATTERN = Pattern.compile("^#?[a-fA-F0-9]{6}$");

	public static boolean isValidHex(String string) {
		return string != null && HEX_PATTERN.matcher(string).matches();
	}

	public static int convertToHex(String hexString) {
		hexString = hexString.replace("#", ""); // Remove # if present
		return Integer.parseInt(hexString, 16); // Convert to an int
	}

	@Override
	public void onInitialize() {
		CommandRegistrationCallback.EVENT.register((dispatcher, _, _) -> NickCommand.register(dispatcher));
		MidnightConfig.init(MOD_ID, RealNicknameConfig.class);
	}
}
