import java.util.*;
public class Binario {
    public static void main(String[] args) {
        Scanner sc = new Scanner( System.in );
        char arr[ ] = new char[ 32 ];
        System.out.println( "Dame un número" );
        int n = sc.nextInt();
        int numero = n;
        for ( int i = 0; i < arr.length; i++)
        {
            if ( n%2 == 0)
                arr[ i ] = '0';
            else
                arr[ i ] = '1';
            n = n/2;
        }
        int inicio = 0;
        int fin = arr.length -1;
        while ( inicio < fin )
        {
            char temp = arr[inicio];
            arr[ inicio ] = arr[ fin ];
            arr[fin] = temp;
            inicio++;
            fin--;
        }
        System.out.println( "El número " + numero + " en binario es:");
        System.out.print( arr );
    }
}
