public class InchToMeterTable {
    public static void main(String args[]){

        double meters, inches;
        int counter;

        counter = 0;
        for (inches = 0; inches < 144; inches++){

            meters = inches / 39.37;
            System.out.println("inches:" +  inches +
                    "=" + "meter:" + meters);
            counter++;
            // every 12inches line,print a blank line
            if (counter == 12) {
                System.out.println();
                counter = 0; // reset counter
            }
        }
    }
}
