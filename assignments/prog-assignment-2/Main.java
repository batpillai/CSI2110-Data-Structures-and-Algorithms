import java.io.*;
import java.util.*;

class Main {
    int L; 
    ArrayList<Integer> integers; 
    int bestK; 
    int[] currX; 
    int[] bestX; 
    HashMap<State, Boolean> visited; // HashMap with custom State object

    // Custom class to represent the state
    static class State {
        int currK; // Current car index
        int currS; // Remaining space on the port side
        int starboardSpace; // Remaining space on the starboard side

        // Constructor
        public State(int currK, int currS, int starboardSpace) {
            this.currK = currK;
            this.currS = currS;
            this.starboardSpace = starboardSpace;
        }

        // Override equals for proper state comparison
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            State state = (State) obj;
            return currK == state.currK &&
                    currS == state.currS &&
                    starboardSpace == state.starboardSpace;
        }

        // Custom hash function for hashing the state
        @Override
        public int hashCode() {
            int prime1 = 31; // A small prime number
            int prime2 = 53; // Another prime number
            int hash = currK;
            hash = prime1 * hash + currS;
            hash = prime2 * hash + starboardSpace;
            return hash;
        }
    }

    public void process() throws FileNotFoundException {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int numTests = scanner.nextInt(); 
            for (int i = 0; i < numTests; i++) {
                if (i > 0) System.out.println();

                integers = new ArrayList<>();
                int ferryLength = scanner.nextInt(); 
                L = ferryLength * 100; 

                int carLength;
                while ((carLength = scanner.nextInt()) != 0) {
                    integers.add(carLength);
                }

                bestK = -1;
                currX = new int[integers.size()];
                bestX = new int[integers.size()];

                // Apply custom size formula for HashMap capacity
                int n = integers.size(); // Number of cars
                int initialCapacity = (1 + (n / 2)) * (1 + (L / 200));
                visited = new HashMap<>(initialCapacity); // Initialize HashMap with estimated capacity

                backtrackSolve(0, L, L);

                System.out.println(bestK);
                for (int j = 0; j < bestK; j++) {
                    System.out.println(bestX[j] == 1 ? "port" : "starboard");
                }
            }
        }
    }

    private void backtrackSolve(int currK, int currS, int starboardSpace) {
        if (currK > bestK) {
            bestK = currK;
            System.arraycopy(currX, 0, bestX, 0, currK);
        }

        if (currK >= integers.size()) return;

        State state = new State(currK, currS, starboardSpace);
        if (visited.getOrDefault(state, false)) return; // Skip if state already visited
        visited.put(state, true); // Mark state as visited

        int carLength = integers.get(currK);

        if (currS >= carLength) {
            currX[currK] = 1; 
            backtrackSolve(currK + 1, currS - carLength, starboardSpace);
        }

        if (starboardSpace >= carLength) {
            currX[currK] = 0; 
            backtrackSolve(currK + 1, currS, starboardSpace - carLength);
        }
    }

    public static void main(String[] args) {
        Main solver = new Main();
        try {
            solver.process();
        } catch (FileNotFoundException e) {
            System.err.println("Error file not found!");
        } catch (Exception e) {
            System.err.println("Some error exception found!");
        }
    }
}