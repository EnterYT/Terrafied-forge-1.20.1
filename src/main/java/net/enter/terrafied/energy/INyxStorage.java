package net.enter.terrafied.energy;

public interface INyxStorage {

    float getNyxValue();
    float getMaxNyxCapacity();

    float receiveNyx(float amount, boolean simulate);
    float ExtractNyx(float amount, boolean simulate);

    boolean canReceive();
    boolean canExtract();
}
