/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.officialdakari.sfsecretrooms.listeners;

import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.data.type.TrapDoor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.inventory.EquipmentSlot;

import me.mrCookieSlime.Slimefun.api.BlockStorage;
import ru.officialdakari.sfsecretrooms.SecretRooms;

/**
 *
 * @author officialdakari
 */
public class SecretTrapdoorEventListener implements Listener {

    private void handleTrapdoor(Block block, Boolean toggle) {
        if (block.getType() == Material.OAK_TRAPDOOR) {
            String fakeBlock = BlockStorage.getLocationInfo(block.getLocation(), "secretrooms_trapdoor_fakeblock");
            if (fakeBlock == null) {
                return;
            }
            TrapDoor trapdoor = (TrapDoor) block.getBlockData();
            Boolean open = ! !trapdoor.isOpen();
            if (toggle) {
                // Bukkit.broadcastMessage("Was " + String.valueOf(open));
                trapdoor.setOpen(!open);
                open = !open;
                block.setBlockData(trapdoor);
                // Bukkit.broadcastMessage("Now " + String.valueOf(open));
            }
            if (open) {
                for (Player p : Bukkit.getOnlinePlayers()) {
                    if (!p.getWorld().getName().contentEquals(block.getLocation().getWorld().getName())) {
                        continue;
                    }
                    if (p.getLocation().distance(block.getLocation()) <= p.getViewDistance() * 16) {
                        p.sendBlockChange(block.getLocation(), trapdoor);
                        // p.sendMessage("sending open td");
                    }
                }
            } else {
                Bukkit.getScheduler().scheduleSyncDelayedTask(SecretRooms.instance, () -> {
                    for (Player p : Bukkit.getOnlinePlayers()) {
                        if (!p.getWorld().getName().contentEquals(block.getLocation().getWorld().getName())) {
                            continue;
                        }
                        if (p.getLocation().distance(block.getLocation()) <= p.getViewDistance() * 16) {
                            p.sendBlockChange(block.getLocation(), Material.valueOf(fakeBlock).createBlockData());
                            // p.sendMessage("sending hidden td " + fakeBlock);
                        }
                    }
                }, 5L);
            }
        }
    }

    private void handleTrapdoor2(Block block, Player p) {
        if (block.getType() == Material.OAK_TRAPDOOR) {
            String fakeBlock = BlockStorage.getLocationInfo(block.getLocation(), "secretrooms_trapdoor_fakeblock");
            if (fakeBlock == null) {
                return;
            }
            TrapDoor trapdoor = (TrapDoor) block.getBlockData();
            Boolean open = ! !trapdoor.isOpen();
            if (open) {
                if (!p.getWorld().getName().contentEquals(block.getLocation().getWorld().getName())) {
                    return;
                }
                if (p.getLocation().distance(block.getLocation()) <= p.getViewDistance() * 16) {
                    p.sendBlockChange(block.getLocation(), trapdoor);
                    // p.sendMessage("sending open td");
                }
            } else {
                if (!p.getWorld().getName().contentEquals(block.getLocation().getWorld().getName())) {
                    return;
                }
                if (p.getLocation().distance(block.getLocation()) <= p.getViewDistance() * 16) {
                    p.sendBlockChange(block.getLocation(), Material.valueOf(fakeBlock).createBlockData());
                    // p.sendMessage("sending hidden td " + fakeBlock);
                }
            }
        }
    }

     @EventHandler
    public void onMove(PlayerMoveEvent e) {
        Player p = e.getPlayer();
        World world = p.getWorld();
        Location loc = e.getTo();

        int di = 16;
        List<Block> blocks = SecretRooms.getBlocks(loc.clone().add(-di, -16, -di), loc.clone().add(di, 16, di), Material.OAK_TRAPDOOR);
        // p.sendMessage(String.valueOf(blocks.size()));
        for (Block block : blocks) {
            handleTrapdoor2(block, p);
        }
    }

    @EventHandler
    public void onBlockUpdate(PlayerInteractEvent event) {
        Block block = event.getClickedBlock();
        if ((event.getAction() == Action.LEFT_CLICK_BLOCK || event.getAction() == Action.RIGHT_CLICK_BLOCK) && block != null) {
            handleTrapdoor(block, event.getAction() == Action.RIGHT_CLICK_BLOCK && event.getHand() == EquipmentSlot.HAND && !event.getPlayer().isSneaking());

            if (event.getAction() == Action.RIGHT_CLICK_BLOCK && BlockStorage.getLocationInfo(block.getLocation(), "secretrooms_trapdoor_fakeblock") != null) {
                event.setCancelled(true);
            }
        }
    }

}
