/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.officialdakari.sfsecretrooms.listeners;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.Directional;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import me.mrCookieSlime.Slimefun.api.BlockStorage;

/**
 *
 * @author officialdakari
 */
public class OneWayGlassEventListener implements Listener {

    @EventHandler
    public void onMove(PlayerMoveEvent e) {
        Player p = e.getPlayer();
        World world = p.getWorld();
        Location loc = e.getTo();

        List<Block> blocks = getBlocks(loc.clone().add(-16, -16, -16), loc.clone().add(16, 16, 16));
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

    public List<Block> getBlocks(Location pos1, Location pos2) {
        World world = pos1.getWorld();
        List<Block> blocks = new ArrayList<>();
        int x1 = pos1.getBlockX();
        int y1 = Math.max(-64, Math.min(pos1.getBlockY(), 319));
        int z1 = pos1.getBlockZ();

        int x2 = pos2.getBlockX();
        int y2 = Math.max(-64, Math.min(pos2.getBlockY(), 319));
        int z2 = pos2.getBlockZ();

        int lowestX = Math.min(x1, x2);
        int lowestY = Math.min(y1, y2);
        int lowestZ = Math.min(z1, z2);

        int highestX = lowestX == x1 ? x2 : x1;
        int highestY = lowestY == y1 ? y2 : y1;
        int highestZ = lowestZ == z1 ? z2 : z1;
        // Bukkit.broadcastMessage("From " + String.valueOf(lowestX) + " " + String.valueOf(lowestY) + " " + String.valueOf(lowestZ));
        // Bukkit.broadcastMessage("to " + String.valueOf(highestX) + " " + String.valueOf(highestY) + " " + String.valueOf(highestZ));

        for (int x = lowestX; x <= highestX; x++) {
            for (int y = lowestY; y <= highestY; y++) {
                for (int z = lowestZ; z <= highestZ; z++) {
                    Block block = world.getBlockAt(x, y, z);
                    if (block.getType() == Material.MAGENTA_GLAZED_TERRACOTTA) {
                        blocks.add(block);
                    }
                }
            }
        }
        return blocks;
    }

}
