package Prepare;

public class bangChanTri {

    public static void main(String[] args) {

        boolean[] giaTri = {false, true};

        System.out.println("P\tQ\tP&&Q\tP||Q\t!P\tP->Q");

        for (int i = 0; i < giaTri.length; i++){
            for (int j = 0; j < giaTri.length; j++){

                boolean P = giaTri[i];
                boolean Q = giaTri[j];

                boolean and = P && Q;
                boolean or = P || Q;
                boolean notP = !P;
                boolean keoTheo = !P || Q;

                System.out.println(
                    (P ? 1 : 0) + "\t" +
                    (Q ? 1 : 0) + "\t" +
                    (and ? 1 : 0) + "\t" +
                    (or ? 1 : 0) + "\t" +
                    (notP ? 1 : 0) + "\t" +
                    (keoTheo ? 1 : 0)
                );
            }
        }
    }
}