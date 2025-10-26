public class Edades {
    public int[] edades = new int[10];

    public Edades() {
    }

    public void ordena() {
        for(int i = 0; i < this.edades.length - 1; i++) {
            for(int j =this.edades.length - 1; j> i; j--) {
                if (this.edades[j] < this.edades[j - 1]) {
                    int temp = this.edades[j];
                    this.edades[j] = this.edades[j - 1];
                    this.edades[j - 1] = temp;
                }
            }
        }
        System.out.println("Edad más peuqeña es: " + this.edades[0]);
    }

    public void imprime() {
        System.out.println("Edades -------");
        for(int edades : this.edades) {
            System.out.print(edades + " ");
        }
        System.out.println();
    }
}
