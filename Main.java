import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {

        /** Safe-lock Opening Algorithm Below **/
        System.out.println("##Initiate Operation Safe-lock##");

        // TODO: Your code goes here
        String SafesDiscoverPath = args[0];
        ArrayList<ArrayList<Integer>> safes= new ArrayList<>();
        File SafesDiscoverFile= new File(SafesDiscoverPath);
        Scanner scanner= new Scanner(SafesDiscoverFile);

        if(scanner.hasNextLine()){
            scanner.nextLine();
        }

        while(scanner.hasNextLine()){
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()){
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    int complexity = Integer.parseInt(parts[0].trim());
                    int scrolls = Integer.parseInt(parts[1].trim());
                    ArrayList<Integer> safe= new ArrayList<>();
                    safe.add(complexity);
                    safe.add(scrolls);
                    safes.add(safe);
                }
            }
        }

        scanner.close();
        MaxScrollsDP maxScrolls = new MaxScrollsDP(safes);
        OptimalScrollSolution scrollSolution = maxScrolls.optimalSafeOpeningAlgorithm();
        scrollSolution.printSolution(scrollSolution);

        System.out.println("##Operation Safe-lock Completed##");

        // You are expected to read the file given as the first command-line argument to read
        // safes arriving each minute. Then, use this data to instantiate a
        // OptimalScrollSolution object. You need to call optimalSafeOpeningAlgorithm() method
        // of your MaxScrollsDP object to get the solution, and finally print it using
        // printSolution() method of OptimalScrollSolution object.


        /** Operation Artifact Algorithm Below **/

        System.out.println("##Initiate Operation Artifact##");

        // TODO: Your code goes here
        String ArtifactsFoundPath = args[1];
        ArrayList<Integer> artifacts= new ArrayList<>();
        File ArtifactsFoundFile= new File(ArtifactsFoundPath);
        Scanner scanner2 = new Scanner(ArtifactsFoundFile);

        while(scanner2.hasNextLine()){
            String line = scanner2.nextLine().trim();
            if (!line.isEmpty()){
                String[] weights= line.split("[ ,]+");
                for(String weight: weights){
                    artifacts.add(Integer.parseInt(weight));
                }

            }
        }
        scanner2.close();
        MinShipsGP minShips = new MinShipsGP(artifacts);
        OptimalShipSolution shipSolution = minShips.optimalArtifactCarryingAlgorithm();
        shipSolution.printSolution(shipSolution);

        System.out.println("##Operation Artifact Completed##");

        // You are expected to read the file given as the second command-line argument to read
        // each artifact. Then, use this data to instantiate an OptimalShipSolution object.
        // You need to call optimalArtifactCarryingAlgorithm() method
        // of your MinShipsGP object to get the solution, and finally print it using
        // printSolution() method of OptimalShipSolution object.


    }
}