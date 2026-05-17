package proyecto;

import javax.swing.table.DefaultTableModel;
import javax.swing.table.*;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import javax.swing.JOptionPane;

public class FormDepartamento extends javax.swing.JFrame {

    public Departamento Dx[] = new Departamento[Proyecto.MaxDep];
    public int i = 1;
    public int NRx;

    public DefaultTableModel dtm = new DefaultTableModel();
    public String Titulos[] = {"CodDep", "NomDep", "Año", "CabDep", "ExtDep", "Poblacion", "ExtTer", "DenPob"};

    public void Agregar() {
        Dx[NRx + 1].CodDep = Txt_CodDep.getText();
        Dx[NRx + 1].NomDep = Txt_NomDep.getText();
        Dx[NRx + 1].Año = Integer.valueOf(Txt_Año.getText());
        Dx[NRx + 1].CabDep = Txt_CabDep.getText();
        Dx[NRx + 1].ExtDep = Integer.valueOf(Txt_ExtDep.getText());
        Dx[NRx + 1].Poblacion = Integer.valueOf(Txt_Pob.getText());
        Dx[NRx + 1].ExtTer = Integer.valueOf(Txt_ExtTer.getText());
        NRx = NRx + 1;
        Proyecto.NR = NRx;
    }//Fin del m`petodo Agregar

    public void Eliminar() {
        for (int k = 1; k <= NRx - 1; k++) {
            Dx[k] = Dx[k + 1];
        }//Fin del ciclo k
        NRx = NRx - 1;
        Proyecto.NR = NRx;
    }//Fin del m`petodo Eliminar

    public void ListarCodDepMenorA(String cod) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].CodDep.compareTo(cod) < 0) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }
        }//fin ciclo for
    }//fin ListarCodDepMenorA

    public void ListarCodDepEntre(String cod1, String cod2) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].CodDep.compareTo(cod1) > 0 && Dx[k].CodDep.compareTo(cod2) < 0) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }
        }//fin ciclo k
    }// fin ListarCodDepEntre

    public void ListarCodDepMayorA(String cod) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].CodDep.compareTo(cod) > 0) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }
        }//fin for 
    }//fin ListarCodDepMayorA

    public void ListarAñoMenorA(double año) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].Año < año) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }
        }//fin ciclo for
    }//fin ListarAñoMenorA

    public void ListarAñoMayorA(double año) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].Año > año) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }//fin else 
        }//fin ciclo for
    }//fin ListarAñoMayorA

    public void ListarAñoEntre(double año1, double año2) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].Año > año1 && Dx[k].Año < año2) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }
        }
    }

    public void ListarPoblacionMenorA(double pob) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].Poblacion < pob) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }
        }
    }

    public void ListarPoblacionMayorA(double pob) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].Poblacion > pob) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }
        }
    }

    public void ListarPoblacionEntre(double pob1, double pob2) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].Poblacion > pob1 && Dx[k].Poblacion < pob2) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }
        }
    }

    public void ListarExtTerMenorA(double ext) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].ExtTer < ext) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }
        }
    }

    public void ListarExtTerMayorA(double ext) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].ExtTer > ext) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }
        }
    }

    public void ListarExtTerEntre(double ext1, double ext2) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].ExtTer > ext1 && Dx[k].ExtTer < ext2) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }
        }
    }

    public void ListarDenPobMenorA(double den) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].DenPob < den) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }
        }
    }

    public void ListarDenPobMayorA(double den) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].DenPob > den) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }
        }
    }

    public void ListarDenPobEntre(double den1, double den2) {
        EliminarReng();
        AgregarReng();
        int c = -1;
        for (int k = 1; k <= NRx; k++) {
            if (Dx[k].DenPob > den1 && Dx[k].DenPob < den2) {
                c = c + 1;
                dtm.setValueAt(Dx[k].CodDep, c, 0);
                dtm.setValueAt(Dx[k].NomDep, c, 1);
                dtm.setValueAt(Dx[k].Año, c, 2);
                dtm.setValueAt(Dx[k].CabDep, c, 3);
                dtm.setValueAt(Dx[k].ExtDep, c, 4);
                dtm.setValueAt(Dx[k].Poblacion, c, 5);
                dtm.setValueAt(Dx[k].ExtTer, c, 6);
                dtm.setValueAt(Dx[k].DenPob, c, 7);
            } else {
                dtm.removeRow(c + 1);
            }
        }
    }

    public void MenuAtributos2(int Op1) {
        String sOp;
        int Op = 0;
        int Opx = 0;
        while (Op != 9) {
            String s = "Menu Atributos\n";
            s = s + "1. CodDep.\n";
            s = s + "2. Año.\n";
            s = s + "3. Poblacion.\n";
            s = s + "4. Extension Territorial.\n";
            s = s + "5. Densidad.\n";
            s = s + "9. Salir.\n";
            s = s + "Teclee una opción.\n";
            sOp = JOptionPane.showInputDialog(s);
            Op = Integer.valueOf(sOp);
            Opx = Op1 * 10 + Op;

            if (Opx == 11) {
                ListarCodDepMenorA(CapturaTexto());
            }
            if (Opx == 21) {
                ListarCodDepEntre(CapturaTexto(), CapturaTexto());
            }
            if (Opx == 31) {
                ListarCodDepMayorA(CapturaTexto());
            }

            if (Opx == 12) {
                ListarAñoMenorA(CapturaValor());
            }
            if (Opx == 22) {
                ListarAñoEntre(CapturaValor(), CapturaValor());
            }
            if (Opx == 32) {
                ListarAñoMayorA(CapturaValor());
            }

            if (Opx == 13) {
                ListarPoblacionMenorA(CapturaValor());
            }
            if (Opx == 23) {
                ListarPoblacionEntre(CapturaValor(), CapturaValor());
            }
            if (Opx == 33) {
                ListarPoblacionMayorA(CapturaValor());
            }

            if (Opx == 14) {
                ListarExtTerMenorA(CapturaValor());
            }
            if (Opx == 24) {
                ListarExtTerEntre(CapturaValor(), CapturaValor());
            }
            if (Opx == 34) {
                ListarExtTerMayorA(CapturaValor());
            }

            if (Opx == 15) {
                ListarDenPobMenorA(CapturaValor());
            }
            if (Opx == 25) {
                ListarDenPobEntre(CapturaValor(), CapturaValor());
            }
            if (Opx == 35) {
                ListarDenPobMayorA(CapturaValor());
            }

            i = 1;
            VerRegistro();
        }
    }

    public void MenuFiltrar() {
        String sOp;
        int Op = 0;
        while (Op != 4) {
            String s = "Menu Filtrar\n";
            s = s + "1. Menor A.\n";
            s = s + "2. Entre.\n";
            s = s + "3. Mayor A.\n";
            s = s + "4. Salir.\n";
            s = s + "Teclee una opción.\n";
            sOp = JOptionPane.showInputDialog(s);
            Op = Integer.valueOf(sOp);
            if (Op == 1 || Op == 2 || Op == 3) {
                MenuAtributos2(Op);
            }
        }
    }

    public void Filtrar() {
        MenuFiltrar();
    }

    public double CapturaValor() {
        double Valor = 0;
        String sValor = "";
        sValor = JOptionPane.showInputDialog("Teclee un Valor: ");
        Valor = Double.valueOf(sValor);

        return Valor;
    }//fin del metodo capturavalor

    public String CapturaTexto() {
        String Texto = "";
        Texto = JOptionPane.showInputDialog("Teclee un Valor: ");
        return Texto;
    }//fin del metodo capturavalor

    public void OrdAscXCodDep() {
        Departamento d = new Departamento();
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].CodDep.compareTo(Dx[k].CodDep) < 0) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }//fin del metodo OrdAscXCodProd

    public void OrdDescXCodDep() {
        Departamento d = new Departamento();
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].CodDep.compareTo(Dx[k].CodDep) > 0) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }//fin del metodo OrdDescXCodProd

    public void OrdAscXNomDep() {
        Departamento d = new Departamento();
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].NomDep.compareTo(Dx[k].NomDep) < 0) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }//fin del metodo OrdAscXNomProd

    public void OrdDescXNomDep() {
        Departamento d = new Departamento();
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].NomDep.compareTo(Dx[k].NomDep) > 0) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }//fin del metodo OrdDescXNomProd

    public void OrdAscXAño() {
        Departamento d = new Departamento();;
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].Año < Dx[k].Año) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }//fin del metodo OrdAscXPrecio

    public void OrdDescXAño() {
        Departamento d = new Departamento();
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].Año > Dx[k].Año) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }//fin del metodo OrdAscXPrecio

    public void OrdAscXCabDep() {
        Departamento d = new Departamento();
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].CabDep.compareTo(Dx[k].CabDep) < 0) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }//fin OrdAscXCabDep

    public void OrdDescXCabDep() {
        Departamento d = new Departamento();
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].CabDep.compareTo(Dx[k].CabDep) > 0) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }//fin OrdDescXCabDep

    public void OrdAscXExtDep() {
        Departamento d = new Departamento();;
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].ExtDep < Dx[k].ExtDep) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }//fin OrdAscXExtDep

    public void OrdDescXExtDep() {
        Departamento d = new Departamento();
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].ExtDep > Dx[k].ExtDep) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }//fin ciclo OrdDescXExtDep

    public void OrdAscXPoblacion() {
        Departamento d = new Departamento();;
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].Poblacion < Dx[k].Poblacion) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }

    public void OrdDescXPoblacion() {
        Departamento d = new Departamento();;
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].Poblacion > Dx[k].Poblacion) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }

    public void OrdAscXExtTer() {
        Departamento d = new Departamento();;
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].ExtTer < Dx[k].ExtTer) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }

    public void OrdDescXExtTer() {
        Departamento d = new Departamento();;
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].ExtTer > Dx[k].ExtTer) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }

    public void OrdAscXDenPob() {
        Departamento d = new Departamento();;
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].DenPob < Dx[k].DenPob) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }

    public void OrdDescXDenPob() {
        Departamento d = new Departamento();;
        for (int v = 1; v <= NRx - 1; v++) {
            for (int k = 1; k <= NRx - 1; k++) {
                if (Dx[k + 1].DenPob > Dx[k].DenPob) {
                    d = Dx[k + 1];
                    Dx[k + 1] = Dx[k];
                    Dx[k] = d;
                }//fin del if
            }//fin del ciclo k
        }//fin ciclo v
    }

    public void MenuAtributos(int Op1) {

        String sOp;//variable de opciones en formato string
        int Op = 0;//variable de opciones en formato entero
        int Opx = 0; //union de las opciones de ambos menu
        while (Op != 9) {
            String s = "Menu Atributos\n";
            s = s + "1. CodDep.\n";
            s = s + "2. NomDep.\n";
            s = s + "3. Año.\n";
            s = s + "4. CabDep.\n";
            s = s + "5. ExtDep.\n";
            s = s + "6. Poblacion.\n";
            s = s + "7. Extension Territorial.\n";
            s = s + "8. Densidad Poblacional.\n";
            s = s + "9. Salir.\n";
            s = s + "Teclee una opción.\n";
            sOp = JOptionPane.showInputDialog(s);
            Op = Integer.valueOf(sOp);
            Opx = Op1 * 10 + Op;
            if (Opx == 11) {
                OrdAscXCodDep();
            }
            if (Opx == 12) {
                OrdAscXNomDep();
            }
            if (Opx == 13) {
                OrdAscXAño();
            }
            if (Opx == 14) {
                OrdAscXCabDep();
            }
            if (Opx == 15) {
                OrdAscXExtDep();
            }
            if (Opx == 16) {
                OrdAscXPoblacion();
            }
            if (Opx == 17) {
                OrdAscXExtTer();
            }
            if (Opx == 18) {
                OrdAscXDenPob();
            }
            if (Opx == 21) {
                OrdDescXCodDep();
            }
            if (Opx == 22) {
                OrdDescXNomDep();
            }
            if (Opx == 23) {
                OrdDescXAño();
            }
            if (Opx == 24) {
                OrdDescXCabDep();
            }
            if (Opx == 25) {
                OrdDescXExtDep();
            }
            if (Opx == 26) {
                OrdDescXPoblacion();
            }
            if (Opx == 27) {
                OrdDescXExtTer();
            }
            if (Opx == 28) {
                OrdDescXDenPob();
            }

            i = 1;
            VerRegistro();
            Listar();
        }//fin del while

    }//fin del metodo menu atributos

    public void MenuOrdenar() {
        String sOp;//variable de opciones en formato string
        int Op = 0;//variable de opciones en formato entero
        while (Op != 3) {
            String s = "Menu Ordenar\n";
            s = s + "1. Ascendentemente.\n";
            s = s + "2. Descendentemente.\n";
            s = s + "3. Salir.\n";
            s = s + "Teclee una opción.\n";
            sOp = JOptionPane.showInputDialog(s);
            Op = Integer.valueOf(sOp);
            if (Op == 1 || Op == 2) {
                MenuAtributos(Op);
            }//fin del if
        }//fin del while
    }//fin del metodo menuordenar

    public void Ordenar() {
        MenuOrdenar();
    }//fin del metodo ordenar

    public void Guardar() {
        File a = new File("C:/DEPARTAMENTO/Departamentos.txt");
        try {
            FileWriter fw = new FileWriter(a); //abre el archivo para escritura 
            PrintWriter pw = new PrintWriter(fw);
            for (int k = 1; k <= NRx; k++) {
                pw.println(Dx[k].CodDep);
                pw.println(Dx[k].NomDep);
                pw.println(Dx[k].Año);
                pw.println(Dx[k].CabDep);
                pw.println(Dx[k].ExtDep);
                pw.println(Dx[k].Poblacion);
                pw.println(Dx[k].ExtTer);
            }//fin ciclo k
            fw.close();
        }//fin del try
        catch (IOException e) {
            System.out.println("Error de Escritura");
        }//fin del catch
    }//fin metodo guardar

    public void Leer() {
        try {
            File a = new File("C:/DEPARTAMENTO/Departamentos.txt");
            FileReader fr = new FileReader(a); //abre el archivo para lectura
            BufferedReader br = new BufferedReader(fr);//lee la linea del buffer 
            String Linea;
            Linea = br.readLine();//leemos el primer dato 01
            int k = 0;
            while (Linea != null) {
                k = k + 1;
                Dx[k].CodDep = Linea;
                Linea = br.readLine(); // lee 01
                Dx[k].NomDep = Linea;
                Linea = br.readLine(); // lee atlantida
                Dx[k].Año = Integer.parseInt(Linea);
                Linea = br.readLine(); // lee 1902
                Dx[k].CabDep = Linea;
                Linea = br.readLine(); //lee la ceiba
                Dx[k].ExtDep = Integer.parseInt(Linea);
                Linea = br.readLine(); //lee 4227
                Dx[k].Poblacion = Integer.parseInt(Linea);
                Linea = br.readLine();
                Dx[k].ExtTer = Integer.parseInt(Linea);
                Linea = br.readLine();
            }//fin ciclo while
            fr.close();
            NRx = k;
        }//fin del try
        catch (IOException e) {
            System.out.println("Error de lectura");
        }//fin del catch
    }//fin metodo Leer

    public void Actualizar() {
        Dx[i].NomDep = Txt_NomDep.getText();
        Dx[i].Año = Integer.valueOf(Txt_Año.getText());
        Dx[i].CabDep = Txt_CabDep.getText();
        Dx[i].ExtDep = Integer.valueOf(Txt_ExtDep.getText());
        Dx[i].Poblacion = Integer.valueOf(Txt_Pob.getText());
        Dx[i].ExtTer = Integer.valueOf(Txt_ExtTer.getText());
    }

    public void Limpiar() {
        EliminarReng();
        AgregarReng();
    }//fin del metodo limpiar

    public void Nuevo() {
        Txt_CodDep.setText("");
        Txt_NomDep.setText("");
        Txt_Año.setText("");
        Txt_CabDep.setText("");
        Txt_ExtDep.setText("");
        Txt_Pob.setText("");
        Txt_ExtTer.setText("");
        Txt_DenPob.setText("");

    }//fin metodo nuevo

    public void VerRegistro() {

        Txt_CodDep.setText(Dx[i].CodDep);
        Txt_NomDep.setText(Dx[i].NomDep);
        Txt_Año.setText(String.valueOf(Dx[i].Año));
        Txt_CabDep.setText(Dx[i].CabDep);
        Txt_ExtDep.setText(String.valueOf(Dx[i].ExtDep));
        Txt_Pob.setText(String.valueOf(Dx[i].Poblacion));
        Txt_ExtTer.setText(String.valueOf(Dx[i].ExtTer));
        Txt_DenPob.setText(String.valueOf(Dx[i].DenPob));

    }

    public void AgregarReng() {
        for (int k = 1; k <= NRx; k++) {
            dtm.addRow(new Object[]{"", "", "", "", "", "", "", ""});
        }//fin del ciclo k
    }// fin agregar reng

    public void EliminarReng() {
        int n = dtm.getRowCount();
        if (n > 0) {
            for (int k = 1; k <= n; k++) {
                dtm.removeRow(0);
            }//fin ciclo k
        }//fin del if
    }//fin eliminar renglon

    public void Listar() {

        EliminarReng();
        AgregarReng();
        for (int k = 1; k <= NRx; k++) {
            dtm.setValueAt(Dx[k].CodDep, k - 1, 0);
            dtm.setValueAt(Dx[k].NomDep, k - 1, 1);
            dtm.setValueAt(Dx[k].Año, k - 1, 2);
            dtm.setValueAt(Dx[k].CabDep, k - 1, 3);
            dtm.setValueAt(Dx[k].ExtDep, k - 1, 4);
            dtm.setValueAt(Dx[k].Poblacion, k - 1, 5);
            dtm.setValueAt(Dx[k].ExtTer, k - 1, 6);
            dtm.setValueAt(Dx[k].DenPob, k - 1, 7);

        }//fin  del ciclo k
    }// fin del metodo listar

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormDepartamento.class.getName());

    /**
     * Creates new form FormDepartamento
     */
    public FormDepartamento() {
        initComponents();
        Proyecto.inicializa();
        Proyecto.datos();
        Dx = Proyecto.D;
        NRx = Proyecto.NR;
        dtm.setColumnIdentifiers(Titulos);
        jTable1.setModel(dtm);
        JTableHeader encabezado = jTable1.getTableHeader();
        encabezado.setFont(new Font("Arial", Font.BOLD, 18));

        jTable1.setFont(new Font("Arial", Font.BOLD, 24));
        jTable1.setRowHeight(24);
    }//fin del constructor

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jPanel3 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        Txt_CodDep = new javax.swing.JTextField();
        Txt_NomDep = new javax.swing.JTextField();
        Txt_Año = new javax.swing.JTextField();
        Txt_CabDep = new javax.swing.JTextField();
        Txt_ExtDep = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        Btn_VerRegistro = new javax.swing.JButton();
        Btn_Primero = new javax.swing.JButton();
        Btn_Anterior = new javax.swing.JButton();
        Btn_Siguiente = new javax.swing.JButton();
        Btn_Ultimo = new javax.swing.JButton();
        Btn_Listar = new javax.swing.JButton();
        Btn_Limpiar = new javax.swing.JButton();
        Btn_Nuevo = new javax.swing.JButton();
        Btn_Actualizar = new javax.swing.JButton();
        Btn_Inicializa = new javax.swing.JButton();
        Btn_Datos = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        Btn_Guardar = new javax.swing.JButton();
        Btn_Leer = new javax.swing.JButton();
        Btn_Ordenar = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        Txt_Pob = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        Txt_ExtTer = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        Txt_DenPob = new javax.swing.JTextField();
        Btn_Filtrar = new javax.swing.JButton();
        Btn_Calcular = new javax.swing.JButton();
        Btn_Agregar = new javax.swing.JButton();
        Btn_Eliminar = new javax.swing.JButton();

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(jList1);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Txt_CodDep.setBackground(new java.awt.Color(102, 255, 255));
        Txt_CodDep.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        Txt_CodDep.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Txt_CodDep.addActionListener(this::Txt_CodDepActionPerformed);

        Txt_NomDep.setBackground(new java.awt.Color(102, 255, 255));
        Txt_NomDep.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        Txt_NomDep.addActionListener(this::Txt_NomDepActionPerformed);

        Txt_Año.setBackground(new java.awt.Color(102, 255, 255));
        Txt_Año.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        Txt_Año.addActionListener(this::Txt_AñoActionPerformed);

        Txt_CabDep.setBackground(new java.awt.Color(102, 255, 255));
        Txt_CabDep.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        Txt_CabDep.addActionListener(this::Txt_CabDepActionPerformed);

        Txt_ExtDep.setBackground(new java.awt.Color(102, 255, 255));
        Txt_ExtDep.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        Txt_ExtDep.addActionListener(this::Txt_ExtDepActionPerformed);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        jLabel1.setText("CodDep");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        jLabel2.setText("CabDep");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        jLabel3.setText("ExtDep");

        jLabel4.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        jLabel4.setText("Año");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        jLabel5.setText("NomDep");

        Btn_VerRegistro.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_VerRegistro.setText("Ver Registro");
        Btn_VerRegistro.addActionListener(this::Btn_VerRegistroActionPerformed);

        Btn_Primero.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Primero.setText("Primero");
        Btn_Primero.addActionListener(this::Btn_PrimeroActionPerformed);

        Btn_Anterior.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Anterior.setText("Anterior");
        Btn_Anterior.addActionListener(this::Btn_AnteriorActionPerformed);

        Btn_Siguiente.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Siguiente.setText("Siguiente");
        Btn_Siguiente.addActionListener(this::Btn_SiguienteActionPerformed);

        Btn_Ultimo.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Ultimo.setText("Ultimo");
        Btn_Ultimo.addActionListener(this::Btn_UltimoActionPerformed);

        Btn_Listar.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Listar.setText("Listar");
        Btn_Listar.addActionListener(this::Btn_ListarActionPerformed);

        Btn_Limpiar.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Limpiar.setText("Limpiar");
        Btn_Limpiar.addActionListener(this::Btn_LimpiarActionPerformed);

        Btn_Nuevo.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Nuevo.setText("Nuevo");
        Btn_Nuevo.addActionListener(this::Btn_NuevoActionPerformed);

        Btn_Actualizar.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Actualizar.setText("Actualizar");
        Btn_Actualizar.addActionListener(this::Btn_ActualizarActionPerformed);

        Btn_Inicializa.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Inicializa.setText("Inicializa");
        Btn_Inicializa.addActionListener(this::Btn_InicializaActionPerformed);

        Btn_Datos.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Datos.setText("Datos");
        Btn_Datos.addActionListener(this::Btn_DatosActionPerformed);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        Btn_Guardar.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Guardar.setText("Guardar");
        Btn_Guardar.addActionListener(this::Btn_GuardarActionPerformed);

        Btn_Leer.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Leer.setText("Leer");
        Btn_Leer.addActionListener(this::Btn_LeerActionPerformed);

        Btn_Ordenar.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Ordenar.setText("Ordenar");
        Btn_Ordenar.addActionListener(this::Btn_OrdenarActionPerformed);

        jLabel6.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        jLabel6.setText("Poblacion");

        Txt_Pob.setBackground(new java.awt.Color(102, 255, 255));
        Txt_Pob.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        Txt_Pob.addActionListener(this::Txt_PobActionPerformed);

        jLabel7.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        jLabel7.setText("ExtTer");

        Txt_ExtTer.setBackground(new java.awt.Color(102, 255, 255));
        Txt_ExtTer.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        Txt_ExtTer.addActionListener(this::Txt_ExtTerActionPerformed);

        jLabel8.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        jLabel8.setText("DenPob");

        Txt_DenPob.setBackground(new java.awt.Color(102, 255, 255));
        Txt_DenPob.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        Txt_DenPob.addActionListener(this::Txt_DenPobActionPerformed);

        Btn_Filtrar.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Filtrar.setText("Filtrar");
        Btn_Filtrar.addActionListener(this::Btn_FiltrarActionPerformed);

        Btn_Calcular.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Calcular.setText("Calcular");
        Btn_Calcular.addActionListener(this::Btn_CalcularActionPerformed);

        Btn_Agregar.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Agregar.setText("Agregar");
        Btn_Agregar.addActionListener(this::Btn_AgregarActionPerformed);

        Btn_Eliminar.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        Btn_Eliminar.setText("Eliminar");
        Btn_Eliminar.addActionListener(this::Btn_EliminarActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(Btn_VerRegistro, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(Btn_Nuevo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(Btn_Primero, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(Btn_Actualizar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(Btn_Anterior, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(Btn_Inicializa, javax.swing.GroupLayout.Alignment.LEADING))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(Btn_Datos, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(Btn_Guardar, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(Btn_Siguiente, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(Btn_Ultimo, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(Btn_Listar, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                    .addComponent(Btn_Leer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(Btn_Limpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(Btn_Calcular, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(Btn_Agregar, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(Btn_Eliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(Btn_Ordenar, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(Btn_Filtrar, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(Txt_CodDep, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(147, 147, 147)
                                        .addComponent(jLabel5)
                                        .addGap(159, 159, 159)
                                        .addComponent(jLabel4)
                                        .addGap(141, 141, 141)
                                        .addComponent(jLabel2))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(38, 38, 38)
                                        .addComponent(Txt_NomDep, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(Txt_Año, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(28, 28, 28)
                                        .addComponent(Txt_CabDep, javax.swing.GroupLayout.PREFERRED_SIZE, 303, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(46, 46, 46)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(Txt_ExtDep, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                        .addGap(27, 27, 27)
                                        .addComponent(Txt_Pob, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(31, 31, 31)
                                        .addComponent(Txt_ExtTer, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(Txt_DenPob, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                        .addGap(38, 38, 38)
                                        .addComponent(jLabel6)
                                        .addGap(73, 73, 73)
                                        .addComponent(jLabel7)
                                        .addGap(84, 84, 84)
                                        .addComponent(jLabel8))))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1686, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(138, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(Txt_NomDep, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Txt_CabDep, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Txt_ExtDep, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Txt_Año, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Txt_Pob, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Txt_ExtTer, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Txt_DenPob, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Txt_CodDep, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Btn_VerRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn_Primero, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn_Anterior, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(Btn_Listar, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Btn_Ultimo, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Btn_Limpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Btn_Siguiente, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Btn_Calcular, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Btn_Agregar, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Btn_Eliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Btn_Nuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn_Actualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn_Inicializa, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn_Datos, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn_Guardar, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn_Leer, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn_Ordenar, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn_Filtrar, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 479, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(68, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(109, 109, 109)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(456, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(408, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(396, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(434, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Btn_VerRegistroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_VerRegistroActionPerformed
        // TODO add your handling code here:
        VerRegistro();
    }//GEN-LAST:event_Btn_VerRegistroActionPerformed

    private void Btn_PrimeroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_PrimeroActionPerformed
        // TODO add your handling code here:
        i = 1;
        VerRegistro();
    }//GEN-LAST:event_Btn_PrimeroActionPerformed

    private void Btn_AnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_AnteriorActionPerformed
        // TODO add your handling code here:
        i = i - 1;
        if (i < 1) {
            i = 1;
        }
        VerRegistro();
    }//GEN-LAST:event_Btn_AnteriorActionPerformed

    private void Btn_SiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_SiguienteActionPerformed
        // TODO add your handling code here:
        i++;
        if (i > NRx) {
            i = NRx;
        }
        VerRegistro();
    }//GEN-LAST:event_Btn_SiguienteActionPerformed

    private void Btn_UltimoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_UltimoActionPerformed
        // TODO add your handling code here:
        i = NRx;
        VerRegistro();
    }//GEN-LAST:event_Btn_UltimoActionPerformed

    private void Btn_ListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_ListarActionPerformed
        // TODO add your handling code here:
        Listar();
    }//GEN-LAST:event_Btn_ListarActionPerformed

    private void Btn_LimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_LimpiarActionPerformed
        // TODO add your handling code here:
        Limpiar();
    }//GEN-LAST:event_Btn_LimpiarActionPerformed

    private void Btn_NuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_NuevoActionPerformed
        // TODO add your handling code here:
        Nuevo();
    }//GEN-LAST:event_Btn_NuevoActionPerformed

    private void Btn_ActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_ActualizarActionPerformed
        // TODO add your handling code here:
        Actualizar();
    }//GEN-LAST:event_Btn_ActualizarActionPerformed

    private void Btn_InicializaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_InicializaActionPerformed
        // TODO add your handling code here:
        Proyecto.inicializa();
        i = 1;
        VerRegistro();
        Listar();
        NRx = 0;
    }//GEN-LAST:event_Btn_InicializaActionPerformed

    private void Btn_DatosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_DatosActionPerformed
        // TODO add your handling code here:
        Proyecto.datos();
        NRx = Proyecto.NR;
        i = 1;
        VerRegistro();
        Listar();
    }//GEN-LAST:event_Btn_DatosActionPerformed

    private void Txt_NomDepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Txt_NomDepActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Txt_NomDepActionPerformed

    private void Txt_CodDepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Txt_CodDepActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Txt_CodDepActionPerformed

    private void Txt_AñoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Txt_AñoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Txt_AñoActionPerformed

    private void Txt_CabDepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Txt_CabDepActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Txt_CabDepActionPerformed

    private void Txt_ExtDepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Txt_ExtDepActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Txt_ExtDepActionPerformed

    private void Btn_GuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_GuardarActionPerformed
        // TODO add your handling code here:
        Guardar();
    }//GEN-LAST:event_Btn_GuardarActionPerformed

    private void Btn_LeerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_LeerActionPerformed
        // TODO add your handling code here:
        Leer();
        i = 1;
        VerRegistro();
        Listar();
    }//GEN-LAST:event_Btn_LeerActionPerformed

    private void Btn_OrdenarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_OrdenarActionPerformed
        // TODO add your handling code here:
        Ordenar();
    }//GEN-LAST:event_Btn_OrdenarActionPerformed

    private void Txt_PobActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Txt_PobActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Txt_PobActionPerformed

    private void Txt_ExtTerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Txt_ExtTerActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Txt_ExtTerActionPerformed

    private void Txt_DenPobActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Txt_DenPobActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Txt_DenPobActionPerformed

    private void Btn_FiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_FiltrarActionPerformed
        // TODO add your handling code here:
        Filtrar();
    }//GEN-LAST:event_Btn_FiltrarActionPerformed

    private void Btn_CalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_CalcularActionPerformed
        // TODO add your handling code here:
        Proyecto.Calcular();
        VerRegistro();
        Listar();
    }//GEN-LAST:event_Btn_CalcularActionPerformed

    private void Btn_AgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_AgregarActionPerformed
        // TODO add your handling code here:
        Agregar();
    }//GEN-LAST:event_Btn_AgregarActionPerformed

    private void Btn_EliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_EliminarActionPerformed
        // TODO add your handling code here:
        Eliminar();
    }//GEN-LAST:event_Btn_EliminarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FormDepartamento().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Btn_Actualizar;
    private javax.swing.JButton Btn_Agregar;
    private javax.swing.JButton Btn_Anterior;
    private javax.swing.JButton Btn_Calcular;
    private javax.swing.JButton Btn_Datos;
    private javax.swing.JButton Btn_Eliminar;
    private javax.swing.JButton Btn_Filtrar;
    private javax.swing.JButton Btn_Guardar;
    private javax.swing.JButton Btn_Inicializa;
    private javax.swing.JButton Btn_Leer;
    private javax.swing.JButton Btn_Limpiar;
    private javax.swing.JButton Btn_Listar;
    private javax.swing.JButton Btn_Nuevo;
    private javax.swing.JButton Btn_Ordenar;
    private javax.swing.JButton Btn_Primero;
    private javax.swing.JButton Btn_Siguiente;
    private javax.swing.JButton Btn_Ultimo;
    private javax.swing.JButton Btn_VerRegistro;
    private javax.swing.JTextField Txt_Año;
    private javax.swing.JTextField Txt_CabDep;
    private javax.swing.JTextField Txt_CodDep;
    private javax.swing.JTextField Txt_DenPob;
    private javax.swing.JTextField Txt_ExtDep;
    private javax.swing.JTextField Txt_ExtTer;
    private javax.swing.JTextField Txt_NomDep;
    private javax.swing.JTextField Txt_Pob;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JList<String> jList1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
