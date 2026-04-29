public class  DijeljenjeBroja{
    public static void main(String[] args) {
        int suma = 0;

        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0) {
                suma = suma + i;
            }
        }

        System.out.println("Suma brojeva djeljivih s 3: " + suma);
    }

}
