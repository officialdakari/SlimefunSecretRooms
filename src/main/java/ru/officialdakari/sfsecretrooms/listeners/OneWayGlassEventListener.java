/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.officialdakari.sfsecretrooms.listeners;

import java.util.List;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.Directional;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import me.mrCookieSlime.Slimefun.api.BlockStorage;
import ru.officialdakari.sfsecretrooms.SecretRooms;

/**
 *
 * @author officialdakari
 */
public class OneWayGlassEventListener implements Listener {

    public void handleGlass(Player p, Location loc) {
        int di = 16;
        List<Block> blocks = SecretRooms.getBlocks(loc.clone().add(-di, -16, -di), loc.clone().add(di, 16, di), Material.MAGENTA_GLAZED_TERRACOTTA);
        // p.sendMessage(String.valueOf(blocks.size()));
        for (Block block : blocks) {
            String fakeBlock = BlockStorage.getLocationInfo(block.getLocation(), "secretrooms_onewayglass_fakeblock");
            if (fakeBlock != null) {
                Directional d = (Directional) block.getBlockData();
                BlockFace bf = d.getFacing();
                Boolean visible = false;
                if (bf == BlockFace.NORTH && loc.getZ() < block.getZ()) {
                    visible = true;
                } else if (bf == BlockFace.SOUTH && loc.getZ() > block.getZ()) {
                    visible = true;
                } else if (bf == BlockFace.WEST && loc.getX() < block.getX()) {
                    visible = true;
                } else if (bf == BlockFace.EAST && loc.getX() > block.getX()) {
                    visible = true;
                }

                if (visible) {
                    p.sendBlockChange(block.getLocation(), Material.TINTED_GLASS.createBlockData());
                } else {
                    p.sendBlockChange(block.getLocation(), Material.valueOf(fakeBlock).createBlockData());
                }
            }
        }
    }

    @EventHandler
    public void onMove(PlayerMoveEvent e) {
        
    }

}
