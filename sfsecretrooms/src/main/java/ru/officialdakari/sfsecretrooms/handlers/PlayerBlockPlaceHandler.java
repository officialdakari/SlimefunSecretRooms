/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ru.officialdakari.sfsecretrooms.handlers;

import java.util.function.Consumer;

import org.bukkit.event.block.BlockPlaceEvent;

import io.github.thebusybiscuit.slimefun4.core.handlers.BlockPlaceHandler;

/**
 *
 * @author officialdakari
 */
public class PlayerBlockPlaceHandler extends BlockPlaceHandler {

    Consumer<BlockPlaceEvent> handler;

    public PlayerBlockPlaceHandler(Consumer<BlockPlaceEvent> handler) {
        super(false);
        this.handler = handler;
    }

    @Override
    public void onPlayerPlace(BlockPlaceEvent bpe) {
        this.handler.accept(bpe);
    }
}
