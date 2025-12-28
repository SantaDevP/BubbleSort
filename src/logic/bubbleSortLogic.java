/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

/**
 *
 * @author Santa
 */
public class bubbleSortLogic {
    private int[] data;
    private int i = 0;
    private int j = 0;
    private boolean isSorted = false;

    private int swapCount = 0;
    public bubbleSortLogic(int[] data) {
        this.data = data;
    }
    public boolean nextStep() {
        if (i < data.length - 1) {
            if (data[j] > data[j + 1]) {
                int temp = data[j];
                data[j] = data[j + 1];
                data[j + 1] = temp;
                swapCount++;
            }
            j++;
            
            if (j >= data.length - 1 - i) {
                j = 0;
                i++;
            }
            return true;
        }
        isSorted = true;
        return false;
    }
    public int getSwapCount() {
        return swapCount;
    }

    public int[] getData() { return data; }
    public int getI() { return i; }
    public int getJ() { return j; }
    public boolean isSorted() { return isSorted; }
}
