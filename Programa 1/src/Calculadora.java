public class Calculadora {
    public static void main(String[] args) {
        Vista pant= new Vista();
        pant.escribirM("Programa 1 \n Programa que pide 2 números y calcula la suma, resta, multiplicación y división");
        pant.escribirM("Hecho por el equipo 6 \n Emiliano Hidalgo  \n Richard Hernandez  \n Santiago Cuevas ");

        Operaciones op= new Operaciones(10,4);
        pant.escribirM("Uso del constructor");
        op.calSuma();
        op.calResta();
        op.calMul();
        op.calDiv();
        pant.escribirE("El resultado de la suma es: ",op.getSuma());
        pant.escribirE("El resultado de la resta es: ",op.getResta());
        pant.escribirE("El resultado de la multiplicación es: ",op.getMul());
        pant.escribirR("El resultado de la división es: ", op.getDiv());


        pant.escribirM("Pedir datos");
        int n1;
        int n2 = 0;
        pant.escribirM("Dame n1");
        n1= pant.leerEntero();
        pant.escribirM("Dame el n2");
        n2= pant.leerEntero();
        op.setNum1(n1);
        op.setNum2(n2);

        op.calSuma();
        op.calResta();
        op.calMul();
        op.calDiv();
        pant.escribirE("El resultado de la suma es: ",op.getSuma());
        pant.escribirE("El resultado de la resta es: ",op.getResta());
        pant.escribirE("El resultado de la multiplicación es: ",op.getMul());
        pant.escribirR("El resultado de la división es: ", op.getDiv());
    }
}
