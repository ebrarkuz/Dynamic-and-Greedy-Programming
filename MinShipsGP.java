import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class MinShipsGP {
    private final ArrayList<Integer> artifactsFound = new ArrayList<>();
    // Weight of artifacts as list will be provided in the input file, and the list
    // should be populated using this format.
    // [3,2,3,4,5,4]

    public ArrayList<Integer> getArtifactsFound() {
        return artifactsFound;
    }

    MinShipsGP(ArrayList<Integer> artifactsFound) {
        this.artifactsFound.addAll(artifactsFound);
    }

    public OptimalShipSolution optimalArtifactCarryingAlgorithm() throws FileNotFoundException {
        ArrayList<Integer> originalList= new ArrayList<>(this.artifactsFound);  //I am going use this list when printing "For the artifact set of:[..]" at the end

        Collections.sort(artifactsFound,Collections.reverseOrder());

        ArrayList<Integer> ships = new ArrayList<>();
        for (int weight : artifactsFound) {
            boolean isplaced = false;
            for (int i = 0; i < ships.size(); i++) {
                if (ships.get(i) >= weight) {
                    ships.set(i, ships.get(i) - weight);
                    isplaced = true;
                    break;
                }
            }
            if (!isplaced) {
                ships.add(100 - weight);
            }
        }


        int minShips = ships.size();


        OptimalShipSolution solution = new OptimalShipSolution(originalList, minShips);
        return solution;
        // Implement your greedy programming algorithm using the equation 2
        // provided in the assignment file.
    }
}
