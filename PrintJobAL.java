// PrintJobAL.java
// Ashley Logan
/* Description:
    This program takes in user input about a 3D print project and
    uses a random number generator to output information about the
    materials, time, and cost of the project. It also produces a custom
    etching for the base of the project.
*/

import java.util.Scanner;
import java.util.Random;
import java.text.DecimalFormat;
import java.text.NumberFormat;

public class PrintJobAL {
    public static void main(String[] args) {
        String projectName; // FROM USER INPUT, full project name
        int gramsFilament; // FROM USER INPUT, required filament for print in grams
        double projectHours; // FROM USER INPUT, decimal hours the print will take
        Scanner scan = new Scanner(System.in);
        Random rand = new Random(); // random number generator

        // BEGIN INTERACTIVE SESSION

        System.out.println("What is the name of your 3D print project?");
        projectName = scan.nextLine();

        System.out.println("How many grams of filament will the print use?");
        gramsFilament = scan.nextInt();
        scan.nextLine();

        System.out.println("How many hours is the print estimated to take?");
        projectHours = scan.nextDouble();
        scan.nextLine();

        System.out.println();

        // END INTERACTIVE SESSION
        // BEGIN OUTPUT SESSION

        // set intial format to a currency format with 5 decimal places,
        // excluding any trailing 0s
        DecimalFormat fmtDec = new DecimalFormat("$0.#####");
        // will format a decimal to the default currency format, (i.e $x.xx)
        NumberFormat fmtCost = NumberFormat.getCurrencyInstance();

        // take slice of projectName until the first space and convert to uppercase
        String projectLabel = projectName.substring(
                0,
                projectName.indexOf(' ')
            ).toUpperCase();

        System.out.println("Project label: " + projectLabel);
        
        // nextDouble() returns random double within [0, 1.0)
        // MIN case: 0.0 * 0.62 + 0.03 = 0.03
        // MAX case: 0.999... * 0.62 + 0.03 = 0.6499...
        final double COST_PER_GRAM = ( rand.nextDouble() * 0.62 ) + 0.03;
        double costEstimate = COST_PER_GRAM * (double)gramsFilament;

        System.out.println("Estimated filament cost: " + 
                fmtCost.format(costEstimate) +
                " total at " +
                fmtDec.format(COST_PER_GRAM) +
                " per gram"
            );

        // MIN case: 0 + 2 = 2%
        // MAX case: 6 + 2 = 8%
        final int WASTE_PCT = rand.nextInt(7) + 2;

        System.out.println("Estimated material waste: " + WASTE_PCT + "%");

        double totalGramsFilament = gramsFilament + (
                gramsFilament * WASTE_PCT / 100.0
            );
        // format grams to 2 decimal places, including any trailing 0s
        fmtDec.applyPattern("0.00");

        System.out.println("Total grams required to print: " +
                fmtDec.format(totalGramsFilament)
            );

        // calculate grams/hour and format to 2 decimal places
        System.out.println(
                "Estimated print rate: " +
                fmtDec.format(totalGramsFilament / projectHours) +
                " grams per hour, including waste"
            );

        // recommends AT LEAST 1 checkins
        int checkIns = Integer.max(1, (int)projectHours);
        // recommends AT MOST 3 checkins
        checkIns = Integer.min(checkIns, 3);

        System.out.println("Recommended check-ins during the print: " + checkIns);

        // get slice of project name from first char after last space until end
        String lastWord = projectName.substring(
                projectName.lastIndexOf(' ') + 1
            );

        /* 
            get the char at the midpoint (rounded up) of the last word
            if word length even then half of the length == middle index
            if word length odd then half the length truncated == middle index
        */
        char mid = lastWord.toUpperCase().charAt(lastWord.length() / 2);

        // convert char to ascii code then take its square root
        double asciiRoot = Math.sqrt((int)mid);

        /* 
           Steps to calculate code:
           1) format root to 4 decimal places (rounded)
           2) get the index of the decimal point
           3) get a slice of the root value that is the first two
              characters after the decimal
           4) parse the two character slice as an integer
        */
        
        fmtDec.applyPattern("0.0000");
        String sqrtStr = fmtDec.format(asciiRoot);

        // get index of '.' in the root value
        int decIdx = sqrtStr.indexOf('.');
        // parse slice of tenths and hundreths as an integer
        int code = Integer.parseInt(sqrtStr.substring(decIdx+1, decIdx+3));

        System.out.println("Authenticity code using character " +
                mid +
                " with root value " +
                sqrtStr +
                ": " +
                code
            );

        // END OUTPUT SESSION

    }
}
