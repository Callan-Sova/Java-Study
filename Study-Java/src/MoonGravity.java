/*
   Try This 9

   This program calculates your weight on the Moon.
   Moon's gravity is 17% of Earth's gravity.

   Call this program "MoonGravity"
 */
public class MoonGravity {
    public static void main(String args[]){

        double Me,Me_on_Moon;

        Me = 50;
        Me_on_Moon = Me * 0.17;

        System.out.println("My quality: " + Me + "kg");
        System.out.println("My mass on the Moon: " + Me_on_Moon + "kg");
    }
}
