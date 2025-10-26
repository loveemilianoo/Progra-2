public class VecPaci {
    public int pacientes []=new int[5];

    public void ordena(VecDoc vecDoc){
        for(int i=0; i<pacientes.length-1; i++){
            int min=i;
            for (int j = i + 1; j < pacientes.length; j++) {
                if (pacientes[j] < pacientes[min]) {
                    min = j;
                }
            }
            int aux = pacientes[i];
            pacientes[i] = pacientes[min];
            pacientes[min] = aux;

            String aux2 = vecDoc.nombres[i];
            vecDoc.nombres[i] = vecDoc.nombres[min];
            vecDoc.nombres[min]= aux2;
        }
    }

    public void mostrar() {
        System.out.println("Pacientes ordenados:");
        for (int paciente : pacientes) {
            System.out.print(paciente + " ");
        }
        System.out.println();
    }
}
