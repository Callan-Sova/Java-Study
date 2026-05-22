/*
  Try This 2-1
  Compute the distance to a lightning
  strike whose sound take 14.2 seconds
  to reach you.
*/
public class Sound2 {
    public static void main(String[] args){
        double dist;
        double echoTime;

        echoTime = 7.2;
        dist = (echoTime / 2) * 1100;

        System.out.println("The object is " + dist +
                " feet away");
    }
}
