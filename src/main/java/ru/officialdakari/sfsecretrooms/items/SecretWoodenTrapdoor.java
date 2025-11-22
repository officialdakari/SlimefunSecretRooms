/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.officialdakari.sfsecretrooms.items;

import java.util.Optional;

import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;

import io.github.thebusybiscuit.slimefun4.api.events.PlayerRightClickEvent;
import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType;
import io.github.thebusybiscuit.slimefun4.core.handlers.BlockUseHandler;
import me.mrCookieSlime.Slimefun.api.BlockStorage;
import ru.officialdakari.sfsecretrooms.SecretRooms;
import ru.officialdakari.sfsecretrooms.handlers.PlayerBlockPlaceHandler;

/**
 *
 * @author officialdakari
 */
public class SecretWoodenTrapdoor extends SlimefunItem {

    public SecretWoodenTrapdoor(ItemGroup itemGroup, SlimefunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    public void preRegister() {
        BlockUseHandler blockUseHandler = this::onRightClick;
        PlayerBlockPlaceHandler blockPlaceHandler = new PlayerBlockPlaceHandler(this::onPlayerPlace);

        addItemHandler(blockUseHandler);
        addItemHandler(blockPlaceHandler);
    }

    public void onPlayerPlace(BlockPlaceEvent event) {
        Player player = event.getPlayer();
        player.sendMessage(SecretRooms.PREFIX + "Right click this thing with a block to change cover block type. You can do that only once!");

        BlockStorage.addBlockInfo(event.getBlockPlaced(), "secretrooms_trapdoor_fakeblock", "GLASS");
    }

    public void onRightClick(PlayerRightClickEvent event) {
        Player player = event.getPlayer();
        Optional<Block> optionalBlock = event.getClickedBlock();
        if (optionalBlock.isEmpty()) {
            return;
        }
        Block block = optionalBlock.get();
        if (player.isSneaking()) {
            String fakeBlock = BlockStorage.getLocationInfo(block.getLocation(), "secretrooms_trapdoor_fakeblock");
            if (!fakeBlock.contentEquals("GLASS")) {
                return;
            }
            ItemStack itemStack = player.getInventory().getItemInMainHand();
            if (!itemStack.getType().isBlock() || !itemStack.getType().isSolid()) {
                player.sendMessage(SecretRooms.PREFIX + "This can't be a cover block!");
                return;
            }

            event.cancel();
            BlockStorage.addBlockInfo(block, "secretrooms_trapdoor_fakeblock", itemStack.getType().toString());
            player.sendMessage(SecretRooms.PREFIX + "Changed cover block.");
        }
    }
}
