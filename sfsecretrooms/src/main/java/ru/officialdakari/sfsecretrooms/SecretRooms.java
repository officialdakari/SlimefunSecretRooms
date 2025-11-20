package ru.officialdakari.sfsecretrooms;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon;
import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType;
import io.github.thebusybiscuit.slimefun4.libraries.dough.items.CustomItemStack;
import ru.officialdakari.sfsecretrooms.items.OneWayGlass;
import ru.officialdakari.sfsecretrooms.listeners.OneWayGlassEventListener;

/**
 * Hello world!
 *
 */
public class SecretRooms extends JavaPlugin implements SlimefunAddon {

    public static final String PREFIX = "\u00a76\u00a7oSecretRooms \u00a7r\u00a7l>> \u00a7r\u00a77";

    NamespacedKey categoryId;
    CustomItemStack categoryItem;
    ItemGroup itemGroup;

    @Override
    public void onEnable() {
        categoryId = new NamespacedKey(this, "cool_category");
        categoryItem = new CustomItemStack(Material.IRON_DOOR, "Secret Rooms");

        itemGroup = new ItemGroup(categoryId, categoryItem);
        
        registerOneWayGlass();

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
}
