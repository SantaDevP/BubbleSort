/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

import java.util.ArrayList;
import java.util.List;

public class bubbleSortLogicDynamic {
    private List<Integer> data;
    private int i = 0, j = 0, swapCount = 0;

    public bubbleSortLogicDynamic() {
        this.data = new ArrayList<>();
    }
    public void addElement(int value) {
        data.add(value);
        resetProgress();
    }
    public void removeLast() {
        if (!data.isEmpty()) {
            data.remove(data.size() - 1);
            resetProgress();
        }
    }

    public void resetProgress(){
        i = 0; j = 0;
    }

    public boolean nextStep() {
        if (data.size() < 2) return false;
        if (i < data.size() - 1) {
            if (data.get(j) > data.get(j + 1)) {
                int temp = data.get(j);
                data.set(j, data.get(j + 1));
                data.set(j + 1, temp);
                swapCount++;
            }
            j++;
            if (j >= data.size() - 1 - i) {
                j = 0; i++;
            }
            return true;
        }
        return false;
    }

    public List<Integer> getData() { return data; }
    public int getI() { return i; }
    public int getJ() { return j; }
    public int getSwapCount() { return swapCount; }
}
