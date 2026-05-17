package proyecto;

public class Departamento {

    public String CodDep;
    public String NomDep;
    public int Año;
    public String CabDep;
    public int ExtDep;
    public int Poblacion, ExtTer;
    public int DenPob;

    //constructor 
    public Departamento() {
        CodDep = "00";
        NomDep = "nn";
        Año = 0;
        CabDep = "cd";
        ExtDep = 0;
        Poblacion = 0;
        ExtTer = 0;
    }// fin constructor

    public void GuardaReg(String c, String n, int a, String ca, int ext, int pob, int ter) {
        CodDep = c;
        NomDep = n;
        Año = a;
        CabDep = ca;
        ExtDep = ext;
        Poblacion = pob;
        ExtTer = ter;

    }// fin guarda registro

    public void Calculos() {
        DenPob = Poblacion / ExtTer;
    }//fin metodo Calculos

    public void ImprimeReg() {
        String f1, f2, f3, f4, f5, f6, f7, f8, f;
        f1 = "%-6s";
        f2 = "%-22s";
        f3 = "%-6d";
        f4 = "%-22s";
        f5 = "%-6d";
        f6 = "%-12d";
        f7 = "%-12d";
        f8 = "%-12.2f";
        f = f1 + "\t" + f2 + "\t" + f3 + "\t" + f4 + "\t" + f5 + "\t" + f6 + "\t" + f7 + "\t" + f8 + "\n";
        System.out.format(f, CodDep, NomDep, Año, CabDep, ExtDep, Poblacion, ExtTer, DenPob);
    }//fin imprime reg
} // fin clase departamento
