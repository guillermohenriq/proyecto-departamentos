package proyecto;

public class Proyecto {

    public static int MaxDep = 20;
    public static Departamento D[] = new Departamento[MaxDep];
    public static int NR = 18;
    public static double Dp = 0;

    public static void inicializa() {
        for (int k = 0; k <= MaxDep - 1; k++) {
            D[k] = new Departamento();
        }//fin del ciclo k
    }//FIN METODO inicializa

    public static void datos() {
        D[1].GuardaReg("01", "ATLANTIDA", 1902, "LA CEIBA", 4227, 490000, 4372);
        D[2].GuardaReg("02", "COLON", 1891, "TRUJILLO", 8276, 370000, 8875);
        D[3].GuardaReg("03", "COMAYAGUA", 1825, "COMAYAGUA", 5120, 520000, 5196);
        D[4].GuardaReg("04", "COPAN", 1869, "SANTA ROSA DE COPAN", 3239, 460000, 3203);
        D[5].GuardaReg("05", "CORTES", 1893, "SAN PEDRO SULA", 3911, 1800000, 3954);
        D[6].GuardaReg("06", "CHOLUTECA", 1535, "CHOLUTECA", 4397, 520000, 4211);
        D[7].GuardaReg("07", "EL PARAISO", 1869, "YUSCARAN", 7383, 490000, 7489);
        D[8].GuardaReg("08", "FRANCISCO MORAZAN", 1825, "DISTRITO CENTRAL", 8580, 1700000, 8619);
        D[9].GuardaReg("09", "GRACIAS A DIOS", 1957, "PUERTO LEMPIRA", 15876, 120000, 16997);
        D[10].GuardaReg("10", "INTIBUCA", 1883, "LA ESPERANZA", 3126, 280000, 3123);
        D[11].GuardaReg("11", "ISLAS DE LA BAHIA", 1872, "ISLA DE ROATAN", 229, 75000, 260);
        D[12].GuardaReg("12", "LA PAZ", 1869, "LA PAZ", 2534, 250000, 2331);
        D[13].GuardaReg("13", "LEMPIRA", 1825, "GRACIAS", 4285, 370000, 4290);
        D[14].GuardaReg("14", "OCOTEPEQUE", 1906, "OCOTEPEQUE", 1636, 180000, 1680);
        D[15].GuardaReg("15", "OLANCHO", 1825, "JUTICALPA", 24038, 600000, 23905);
        D[16].GuardaReg("16", "SANTA BARBARA", 1825, "SANTA BARBARA", 5013, 470000, 5115);
        D[17].GuardaReg("17", "VALLE", 1872, "NACAOME", 1618, 200000, 1565);
        D[18].GuardaReg("18", "YORO", 1825, "YORO", 7787, 600000, 7939);

    }//fin del metodo datos

    public static void ImprimeTabla() {
        System.out.println("CodDep  NomDep                  Ano     CabDep                  ExtDep  Poblacion       ExtTer          DenPob");
        System.out.println("==================================================================================================================");
        for (int k = 1; k <= NR; k++) {
            D[k].ImprimeReg();
        }//fin del ciclo k
        System.out.println("==================================================================================================================");
    }//fin del metodo imprime tabla

    public static void Calcular() {
        for (int k = 1; k <= NR; k++) {
            D[k].Calculos();
            Dp = Dp + D[k].DenPob;
        }//fin ciclo k  
    }//fin metodo Calcular

    public static void main2() {
        inicializa();
        datos();
        Calcular();
        ImprimeTabla();
    }//fin main2

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> new FormDepartamento().setVisible(true));

    }//fin metodo main

}//fin clase principal
