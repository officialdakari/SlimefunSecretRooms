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
import org.bukkit.block.data.Bisected;
import org.bukkit.block.data.type.Door;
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
public class SecretDoorEventListener implements Listener {

    private void handleDoor(Block block, Boolean toggle) {
        String fakeBlock1 = BlockStorage.getLocationInfo(block.getLocation(), "secretrooms_door_fakeblock");
        String fakeBlock2 = BlockStorage.getLocationInfo(block.getLocation().clone().add(0, -1, 0), "secretrooms_door_fakeblock");
        String fakeBlock = fakeBlock1 != null ? fakeBlock1 : fakeBlock2 != null ? fakeBlock2 : null;
        if (fakeBlock == null) {
            return;
        }
        Door door = (Door) block.getBlockData();

        Boolean open = ! !door.isOpen();
        // Bukkit.broadcastMessage(fakeBlock);
        // Bukkit.broadcastMessage(open ? "open" : "closed");
        // Bukkit.broadcastMessage(door.getHalf().toString());
        if (toggle) {
            // Bukkit.broadcastMessage("Was " + String.valueOf(open));
            door.setOpen(!open);
            open = !open;
            block.setBlockData(door);
            // Bukkit.broadcastMessage("Now " + String.valueOf(open));
        }
        if (open) {
            for (Player p : Bukkit.getOnlinePlayers()) {
                if (!p.getWorld().getName().contentEquals(block.getLocation().getWorld().getName())) {
                    continue;
                }
                if (p.getLocation().distance(block.getLocation()) <= p.getViewDistance() * 16) {
                    p.sendBlockChange(block.getLocation(), door);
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
                        // p.sendBlockChange(block.getLocation().clone().add(0, 1, 0), Material.valueOf(fakeBlock).createBlockData());
                        // p.sendMessage("sending hidden td " + fakeBlock);
                    }
                }
            }, 5L);
        }
    }

    private void handleDoor2(Block block, Player p) {
        String fakeBlock1 = BlockStorage.getLocationInfo(block.getLocation(), "secretrooms_door_fakeblock");
        String fakeBlock2 = BlockStorage.getLocationInfo(block.getLocation().clone().add(0, -1, 0), "secretrooms_door_fakeblock");
        String fakeBlock = fakeBlock1 != null ? fakeBlock1 : fakeBlock2 != null ? fakeBlock2 : null;
        if (fakeBlock == null) {
            return;
        }
        Door door = (Door) block.getBlockData();

        Boolean open = ! !door.isOpen();
        if (open) {
            if (!p.getWorld().getName().contentEquals(block.getLocation().getWorld().getName())) {
                return;
            }
            if (p.getLocation().distance(block.getLocation()) <= p.getViewDistance() * 16) {
                p.sendBlockChange(block.getLocation(), door);
            }
        } else {
            if (!p.getWorld().getName().contentEquals(block.getLocation().getWorld().getName())) {
                return;
            }
            if (p.getLocation().distance(block.getLocation()) <= p.getViewDistance() * 16) {
                p.sendBlockChange(block.getLocation(), Material.valueOf(fakeBlock).createBlockData());
                // p.sendBlockChange(block.getLocation().clone().add(0, 1, 0), Material.valueOf(fakeBlock).createBlockData());
                // p.sendMessage("sending hidden td " + fakeBlock);
            }
        }
    }

    @EventHandler
    public void onMove(PlayerMoveEvent e) {
        Player p = e.getPlayer();
        World world = p.getWorld();
        Location loc = e.getTo();

        int di = 16;
        List<Block> blocks = SecretRooms.getBlocks(loc.clone().add(-di, -16, -di), loc.clone().add(di, 16, di), Material.OAK_DOOR);
        // p.sendMessage(String.valueOf(blocks.size()));
        for (Block block : blocks) {
            handleDoor2(block, p);
        }
    }

    @EventHandler
    public void onBlockUpdate(PlayerInteractEvent event) {
        Block block = event.getClickedBlock();
        if ((event.getAction() == Action.LEFT_CLICK_BLOCK || event.getAction() == Action.RIGHT_CLICK_BLOCK) && block != null && block.getType() == Material.OAK_DOOR) {
            if (event.getHand() != EquipmentSlot.HAND) {
                return;
            }

            Door door = (Door) block.getBlockData();
            Boolean toggle = event.getAction() == Action.RIGHT_CLICK_BLOCK && event.getHand() == EquipmentSlot.HAND && !event.getPlayer().isSneaking();

            // event.getPlayer().sendMessage(door.getHalf().toString());
            if (door.getHalf() == Bisected.Half.TOP) {
                Block secblock = block.getLocation().clone().add(0, -1, 0).getBlock();
                handleDoor(secblock, toggle);
                handleDoor(block, false);
            } else if (door.getHalf() == Bisected.Half.BOTTOM) {
                Block secblock = block.getLocation().clone().add(0, 1, 0).getBlock();
                handleDoor(block, toggle);
                handleDoor(secblock, false);
            }
        }
    }

}
