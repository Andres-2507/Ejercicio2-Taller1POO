package pkg4ej;

public class prueba {
    public static int suma1 (int suma, int X){
        return suma= suma + X;
    }
    public static int suma2 (int X, int Y){
        return X= X+(Y*Y);
    }
    public static int sumaFinal (int suma, int X, int Y){
        return suma= suma+X/Y;
    }
    
    public static void main(String[] args){
        int suma=0;
        int X=20;
        int Y=40;
        
        System.out.println("Suma = "+suma);
        System.out.println("X = "+X);
        suma=suma1(suma, X);
        System.out.println("Suma+X = "+suma);
        System.out.println("Y = "+Y);
        X=suma2(X,Y);
        System.out.println("X+Y**2 = "+X);
        suma=sumaFinal(suma,X,Y);
        System.out.println("Suma+X/Y = "+suma);
        
    }
}
