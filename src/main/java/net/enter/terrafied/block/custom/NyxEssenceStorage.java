package net.enter.terrafied.block.custom;

import net.enter.terrafied.energy.INyxStorage;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class NyxEssenceStorage implements INyxStorage {
    public static final Capability<INyxStorage> NYX =
            CapabilityManager.get(new CapabilityToken<INyxStorage>() {});




    protected float nyxValue;
    protected float nyxCapacity;
    protected float maxReceive;
    protected float maxExtract;

    public NyxEssenceStorage(float nyxCapacity, float maxReceive, float maxExtract){
        this.nyxCapacity = nyxCapacity;
        this.maxReceive = maxReceive;
        this.maxExtract = maxExtract;
    }

    @Override
    public float getNyxValue() {
        return 0;
    }

    @Override
    public float getMaxNyxCapacity() {
        return 1000.0F;
    }

    @Override
    public float receiveNyx(float amount, boolean simulate) {
        return 0;
    }

    @Override
    public float ExtractNyx(float amount, boolean simulate) {
        return 0;
    }

    @Override
    public boolean canReceive() {
        return false;
    }

    @Override
    public boolean canExtract() {
        return false;
    }
}
