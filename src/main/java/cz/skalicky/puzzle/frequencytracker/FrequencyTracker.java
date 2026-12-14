package cz.skalicky.puzzle.frequencytracker;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class FrequencyTracker {

    private final Map<Integer, Integer> numberToFrequency = new HashMap<>();
    private final Map<Integer, Set<Integer>> frequencyToNumbers = new HashMap<>();

    public FrequencyTracker() {

    }

    public void add(int number) {
        final int oldFrequency;
        if (numberToFrequency.containsKey(number)) {
            oldFrequency = numberToFrequency.get(number);
            frequencyToNumbers.get(oldFrequency).remove(number);
        } else {
            oldFrequency = 0;
        }
        addWithFrequency(number, oldFrequency + 1);
    }

    private void addWithFrequency(final int number, final int frequency) {
        if (frequencyToNumbers.containsKey(frequency)) {
            frequencyToNumbers.get(frequency).add(number);
        } else {
            final var numbersWithFrequency = new HashSet<Integer>();
            numbersWithFrequency.add(number);
            frequencyToNumbers.put(frequency, numbersWithFrequency);
        }
        if (frequency > 0) {
            numberToFrequency.put(number, frequency);
        } else {
            numberToFrequency.remove(number);
        }
    }

    public void deleteOne(int number) {
        System.out.println("deleteOne: " + number);
        if (numberToFrequency.containsKey(number)) {
            System.out.println("deleteOne: " + number + ", containerKey==true");
            System.out.println("deleteOne: " + numberToFrequency.get(number));
            final int oldFrequency = numberToFrequency.get(number);
            frequencyToNumbers.get(oldFrequency).remove(number);
            addWithFrequency(number, oldFrequency - 1);
        }
    }

    public boolean hasFrequency(int frequency) {
        return frequencyToNumbers.containsKey(frequency) && !frequencyToNumbers.get(frequency).isEmpty();
    }
}

/**
 * Your FrequencyTracker object will be instantiated and called as such:
 * FrequencyTracker obj = new FrequencyTracker();
 * obj.add(number);
 * obj.deleteOne(number);
 * boolean param_3 = obj.hasFrequency(frequency);
 */
