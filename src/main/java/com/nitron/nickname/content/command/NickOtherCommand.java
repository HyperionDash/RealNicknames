package com.nitron.nickname.content.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.nitron.nickname.RealNickname;
import com.nitron.nickname.cca.entity.PlayerNickComponent;
import com.nitron.nickname.config.RealNicknameConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Player;

public class NickOtherCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(LiteralArgumentBuilder.<CommandSourceStack>literal("nickother").requires(((commandSourceStack) -> commandSourceStack.hasPermission(2)))
                .then(Commands.argument("target", EntityArgument.player())
                        .then(Commands.literal("set")
                                .then(Commands.argument("nick", StringArgumentType.string())
                                        .executes(context -> {
                                            Player player = EntityArgument.getPlayer(context, "target");
                                            Player user = context.getSource().getPlayer();
                                            PlayerNickComponent component = PlayerNickComponent.KEY.get(player);
                                            String nick = StringArgumentType.getString(context, "nick");

                                            if (nick.isEmpty()) {
                                                component.setNickname("");
                                                component.setHasNickname(false);
                                                user.displayClientMessage(Component.translatable("commands.nickname.nickother.clear", player.getName()).withStyle(ChatFormatting.GRAY), false);
                                            } else {
                                                int length = nick.length();
                                                if (length > RealNicknameConfig.maxNick) {
                                                    user.displayClientMessage(Component.translatable("commands.nickname.nick.maxNick").withStyle(ChatFormatting.RED), false);
                                                } else if(nick.equals(" ")) {
                                                    user.displayClientMessage(Component.translatable("commands.nickname.nick.nickEmpty").withStyle(ChatFormatting.RED), false);
                                                } else {
                                                    component.setNickname(nick);
                                                    component.setHasNickname(true);
                                                    user.displayClientMessage(Component.translatable("commands.nickname.nickother.setNick", player.getName()).withStyle(ChatFormatting.GRAY).append(nick), false);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        )
                        .then(Commands.literal("clear")
                                .executes(context -> {
                                    Player player = EntityArgument.getPlayer(context, "target");
                                    Player user = context.getSource().getPlayer();
                                    PlayerNickComponent component = PlayerNickComponent.KEY.get(player);

                                    component.setNickname("");
                                    component.setHasNickname(false);
                                    user.displayClientMessage(Component.translatable("commands.nickname.nickother.clear", player.getName()).withStyle(ChatFormatting.GRAY), false);

                                    return Command.SINGLE_SUCCESS;
                                })
                        )
                        .then(Commands.literal("color").requires((CommandSourceStack -> {return RealNicknameConfig.showColor;}))
                                .then(Commands.argument("color", StringArgumentType.string())
                                        .executes(context -> {
                                            String color = StringArgumentType.getString(context, "color");
                                            Player player = EntityArgument.getPlayer(context, "target");
                                            Player user = context.getSource().getPlayer();
                                            PlayerNickComponent component = PlayerNickComponent.KEY.get(player);

                                            if(!RealNicknameConfig.showColor){
                                                user.displayClientMessage(Component.translatable("commands.nickname.nickother.noColor", player.getDisplayName()).withStyle(ChatFormatting.GRAY), false);

                                                return Command.SINGLE_SUCCESS;
                                            }

                                            if (RealNickname.isValidHex(color)) {
                                                component.setColor(color);
                                                component.setHasColor(true);
                                                user.displayClientMessage(Component.translatable("commands.nickname.nickother.setColor", player.getName()).withStyle(ChatFormatting.GRAY).append(Component.literal("0x" + color.toUpperCase()).setStyle(Style.EMPTY.withColor(RealNickname.convertToHex(color)))), false);

                                            } else {
                                                component.setColor("");
                                                component.setHasColor(false);
                                                user.displayClientMessage(Component.translatable("commands.nickname.nickother.invaidHex", player.getName()).withStyle(ChatFormatting.GRAY), false);
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        )
                )
        );
    }
}
