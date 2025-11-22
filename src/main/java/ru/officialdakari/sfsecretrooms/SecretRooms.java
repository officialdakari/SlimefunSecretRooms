package ru.officialdakari.sfsecretrooms;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Nullable;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon;
import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType;
import io.github.thebusybiscuit.slimefun4.implementation.SlimefunItems;
import io.github.thebusybiscuit.slimefun4.libraries.dough.items.CustomItemStack;
import ru.officialdakari.sfsecretrooms.items.OneWayGlass;
import ru.officialdakari.sfsecretrooms.items.SecretWoodenDoor;
import ru.officialdakari.sfsecretrooms.items.SecretWoodenTrapdoor;
import ru.officialdakari.sfsecretrooms.listeners.OneWayGlassEventListener;
import ru.officialdakari.sfsecretrooms.listeners.SecretDoorEventListener;
import ru.officialdakari.sfsecretrooms.listeners.SecretTrapdoorEventListener;

/**
 * Hello world!
 *
 */
public class SecretRooms extends JavaPlugin implements SlimefunAddon {

    public static final String PREFIX = "\u00a76\u00a7oSecretRooms \u00a7r\u00a7l>> \u00a7r\u00a77";
    public static SecretRooms instance;

    NamespacedKey categoryId;
    ItemStack categoryItem;
    ItemGroup itemGroup;

    @Override
    public void onEnable() {
        instance = this;

        categoryId = new NamespacedKey(this, "secret_rooms");
        categoryItem = CustomItemStack.create(Material.IRON_DOOR, "Secret Rooms");

        itemGroup = new ItemGroup(categoryId, categoryItem);
        
        registerOneWayGlass();
        registerSecretTrapdoor();
        registerSecretDoor();

    }

    private void registerOneWayGlass() {
        SlimefunItemStack itemStack = new SlimefunItemStack("ONE_WAY_GLASS", Material.MAGENTA_GLAZED_TERRACOTTA, "&aOne Way Glass", "", "&7Pretty cool");

        ItemStack[] recipe = {
            new ItemStack(Material.BLACK_DYE), null, new ItemStack(Material.BLACK_STAINED_GLASS),
            null, new ItemStack(Material.TINTED_GLASS), null,
            new ItemStack(Material.DIAMOND), null, new ItemStack(Material.GLASS)
        };

        SlimefunItem oneWayGlassItem = new OneWayGlass(itemGroup, itemStack, RecipeType.ENHANCED_CRAFTING_TABLE, recipe);

        oneWayGlassItem.register(this);

        Bukkit.getPluginManager().registerEvents(new OneWayGlassEventListener(), this);
    }

    private void registerSecretTrapdoor() {
        SlimefunItemStack itemStack = new SlimefunItemStack("SECRET_TRAPDOOR", Material.OAK_TRAPDOOR, "&aSecret Wooden Trapdoor", "", "");

        ItemStack[] recipe = {
            SlimefunItems.MAGIC_LUMP_2.asOne(), null, SlimefunItems.MAGIC_LUMP_2.asOne(),
            null, new ItemStack(Material.OAK_TRAPDOOR), null,
            SlimefunItems.MAGIC_LUMP_2.asOne(), null, SlimefunItems.MAGIC_LUMP_2.asOne()
        };

        SlimefunItem trapdoorItem = new SecretWoodenTrapdoor(itemGroup, itemStack, RecipeType.MAGIC_WORKBENCH, recipe);

        trapdoorItem.register(this);

        Bukkit.getPluginManager().registerEvents(new SecretTrapdoorEventListener(), this);
    }

    private void registerSecretDoor() {
        SlimefunItemStack itemStack = new SlimefunItemStack("SECRET_DOOR", Material.OAK_DOOR, "&aSecret Wooden Door", "", "");

        ItemStack[] recipe = {
            SlimefunItems.MAGIC_LUMP_2.asOne(), null, SlimefunItems.MAGIC_LUMP_2.asOne(),
            null, new ItemStack(Material.OAK_DOOR), null,
            SlimefunItems.MAGIC_LUMP_2.asOne(), null, SlimefunItems.MAGIC_LUMP_2.asOne()
        };

        SlimefunItem doorItem = new SecretWoodenDoor(itemGroup, itemStack, RecipeType.MAGIC_WORKBENCH, recipe);

        doorItem.register(this);

        Bukkit.getPluginManager().registerEvents(new SecretDoorEventListener(), this);
    }

    @Override
    public void onDisable() {

    }

    @Override
    public JavaPlugin getJavaPlugin() {
        return this;
    }

    @Override
    public String getBugTrackerURL() {
        return "";
    }

    public static List<Block> getBlocks(Location pos1, Location pos2, @Nullable Material material) {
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
                    if (material == null || block.getType() == material) {
                        blocks.add(block);
                    }
                }
            }
        }
        return blocks;
    }
}
