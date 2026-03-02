import java.util.Scanner;

class TravelComputationInput {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String name, fromCity, viaCity, toCity;
        double fromToVia, viaToFinalCity;
        int timeFromToVia, timeViaToFinalCity;

        System.out.print("Enter Name: ");
        name = input.nextLine();

        System.out.print("Enter From City: ");
        fromCity = input.nextLine();

        System.out.print("Enter Via City: ");
        viaCity = input.nextLine();

        System.out.print("Enter To City: ");
        toCity = input.nextLine();

        System.out.print("Enter Distance From-To-Via (km): ");
        fromToVia = input.nextDouble();

        System.out.print("Enter Distance Via-To-Final (km): ");
        viaToFinalCity = input.nextDouble();

        System.out.print("Enter Time From-To-Via (minutes): ");
        timeFromToVia = input.nextInt();

        System.out.print("Enter Time Via-To-Final (minutes): ");
        timeViaToFinalCity = input.nextInt();

        double totalDistance = fromToVia + viaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name +
                " from " + fromCity + " to " + toCity +
                " via " + viaCity +
                " is " + totalDistance +
                " km and the Total Time taken is " +
                totalTime + " minutes");

        input.close();
    }
}