package matematicas;

public class Operaciones {

    // FUNCIONES MUY COMPLEJAS, DEPENDEN DE LAS COMPLEJAS

    /**
     * esPrimo
     * Indica si un número es primo
     * <p>
     * 
     * @param a número a comprobar si es primo
     * @return true si a es primo y false en caso contrario
     */
    public static boolean esPrimo(int a) {
        boolean primo = true;
        int divisor = 2;
        if (esMenor(a, 2))
            primo = false;
        while (primo && !esIgual(divisor, a)) {
            int resto = resto(a, divisor);
            if (esIgual(resto, 0))
                primo = false;
            divisor = inc(divisor);
        }
        return primo;
    }

    /**
     * esCuadradoPerfecto
     * Indica si un número es cuadrado perfecto
     * <p>
     * Un número es cuadrado perfecto si es el resultado del cuadrado de otro número
     * 
     * @param a número a comprobar si cuadrado perfecto
     * @return true si a es cuadrado perfecto y false en caso contrario
     */
    public static boolean esCuadradoPerfecto(int a) {
        boolean esCuadrado = false;
        for (int i = 0; esMenor(i, a); i = inc(i)) {
            if (esIgual(cuadrado(i), a)) {
                esCuadrado = true;
            }
        }
        if (esIgual(a, 0) || esIgual(a, 1))
            esCuadrado = true;
        return esCuadrado;
    }

    /**
     * esDivisor
     * Indica si un número es divisor de otro dado
     * <p>
     * 
     * @param a valor a comprobar si es divisor
     * @param b valor con el que comprobar si a es divisor de él
     * @return true si a es divisor y false en caso contrario
     */
    public static boolean esDivisor(int a, int b) {
        if (esIgual(a, 0)) {
            return false;
        }
        return esIgual(resto(b, a), 0);
    }

    /**
     * esMultiplo
     * Indica si un número es múltiplo de otro dado
     * <p>
     * 
     * @param a valor a comprobar si es múltiplo
     * @param b valor con el que comprobar si a es múltiplo de él
     * @return true si a es múltiplo y false en caso contrario
     */
    public static boolean esMultiplo(int a, int b) {
        return esIgual(resto(a, b), 0);
    }

    /**
     * cuadrado
     * Devuelve la potencia de un número elevado a 2
     * <p>
     * 
     * @param a número a calcular su cuadrado
     * @return Devuelve la potencia de un número elevado a 2
     */
    
    public static int cuadrado(int a) {
        int resultado = potencia(a, 2);
        return resultado;
    }

    // FUNCIONES COMPLEJAS, DEPENDEN DE LAS SEMICOMPLEJAS

    /**
     * potencia
     * Devuelve la potencia de un número elevado a otro
     * <p>
     * 
     * @param base      base
     * @param exponente exponente
     * @return Devuelve la potencia de un número elevado a otro usando
     *         multiplicaciones
     */
    public static int potencia(int base, int exponente) {
        int resultado = 1;
        if (esMenor(exponente, 0)) {
            exponente = divide(1, exponente);
        }
        for (int i = 0; esMenor(i, exponente); i = inc(i)) {
            resultado = multiplica(resultado, base);
        }
        return resultado;
    }

    /**
     * resto
     * Devuelve el resto de la división entera
     * <p>
     * 
     * @param a Dividendo
     * @param b Divisor
     * @return Devuelve el resto de la división entera de a entre b
     */
    public static int resto(int a, int b) {
        int resto = resta(a, multiplica(divide(a, b), b));
        return resto;
    }

    // FUNCIONES SEMICOMPLEJAS

    /**
     * cubo
     * Devuelve la potencia de un número elevado a 3
     * <p>
     * 
     * @param a número a calcular su cubo
     * @return Devuelve la potencia de un número elevado a 3
     */
    public static int cubo(int a) {
        return potencia(a, 3);
    }

    /**
     * divide
     * Devuelve el cociente de la división entera de dos números usando restas
     * <p>
     * 
     * @param a Dividendo
     * @param b Divisor
     * @return Devuelve el cociente de la división entera de a entre b
     *         realizando restas
     */
    public static int divide(int a, int b) {
        int cociente = 0;
        boolean negativo = false;
        if (esMenor(a, 0) && b > 0 || a > 0 && esMenor(b, 0))
            negativo = true;
        if (esMenor(a, 0))
            a = -a;
        if (esMenor(b, 0))
            b = -b;
        if (esIgual(b, 0))
            throw new ArithmeticException("División por cero no soportada");
        else {
            while (esMayor(a, b) || esIgual(a, b)) {
                a = resta(a, b);
                cociente = inc(cociente);
            }
        }
        return (negativo) ? -cociente : cociente;
    }

    /**
     * multiplica
     * Devuelve la multiplicación de dos números usando sumas
     * <p>
     * 
     * @param a Multiplicando
     * @param b Multiplicador
     * @return El resultado de sumar b veces a
     */
    public static int multiplica(int a, int b) {
        int resultado = 0;
        boolean negativo = false;
        if (esMenor(a, 0) && b > 0 || a > 0 && esMenor(b, 0))
            negativo = true;
        if (esMenor(a, 0))
            a = -a;
        if (esMenor(b, 0))
            b = -b;
        for (int i = 0; esMenor(i, b); i = inc(i)) {
            resultado = suma(resultado, a);
        }

        return (negativo) ? -resultado : resultado;
    }

    // FUNCIONES QUE DEPENDEN DE LAS FUNCIONES MEDIAS
    /**
     * esIgual
     * Comprueba si un número es igual que otro
     * <p>
     * 
     * @param a Primer valor a comparar
     * @param b Segundo valor a comparar
     * @return true si son iguales y false si son distintos
     */
    public static boolean esIgual(int a, int b) {
        return (!esMayor(a, b) && !esMenor(a, b));
    }

    // FUNCIONES MEDIAS, DEPENDE DE UNA FUNCION QUE DEPENDEN DE LA FUNCIÓN SUMA
    /**
     * esMayor
     * Comprueba si un número es mayor que otro
     * <p>
     * 
     * @param a Valor a comparar si es mayor
     * @param b Valor a comparar si es menor
     * @return true si a es mayor que b y
     *         false si es igual o menor
     */
    public static boolean esMayor(int a, int b) {
        return (resta(a, b) > 0);
    }

    /**
     * esMenor
     * Comprueba si un número es menor que otro
     * <p>
     * 
     * @param a Valor a comparar si es menor
     * @param b Valor a comparar si es mayor
     * @return true si a es menor que b y
     *         false si es igual o mayor
     */

    public static boolean esMenor(int a, int b) {
        return (resta(b, a) > 0);
    }

    // FUNCIONES SENCILLAS, SOLO DEPENDE DE LA FUNCION SUMA

    /**
     * dec
     * Decrementa en uno el valor recibido y lo devuelve
     * <p>
     * 
     * @param a Valor a decrementar
     * @return El valor recibido decrementado en uno
     */
    public static int dec(int a) {
        int resultado = suma(a, -1);
        return resultado;
    }

    /**
     * resta
     * Devuelve la resta de dos números
     * <p>
     * 
     * @param a Minuendo
     * @param b Sustraendo
     * @return La resta de los dos números
     */
    public static int resta(int a, int b) {
        int resultado = suma(a, -b);
        return resultado;
    }

    /**
     * inc
     * Incrementa en uno el valor recibido y lo devuelve
     * <p>
     * 
     * @param a Valor a incrementar
     * @return El valor recibido incrementado en uno
     */
    public static int inc(int a) {
        int resultado = suma(a, 1);
        return resultado;
    }

    // LA FUNCION MÁS BÁSICA DE TODAS, DE ESTA PARTEN TODAS
    /**
     * suma
     * Devuelve la suma de dos números.
     * <p>
     * 
     * @param a Sumando primero
     * @param b Sumando segundo
     * @return La suma de a y b
     */
    public static int suma(int a, int b) {
        int resultado = a + b;
        return resultado;
    }

}
