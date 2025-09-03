public class CalculadoraEstadisticas {

    public double calcularMedia(double[] numeros) {
        double suma = 0;
        for (double num : numeros) {
            suma += num;
        }
        return suma / numeros.length;
    }

    public double calcularVarianza(double[] numeros) {
        double media = calcularMedia(numeros);
        double suma = 0;
        for (double num : numeros) {
            suma += Math.pow(num - media, 2);
        }
        return suma / numeros.length;
    }

    public double calcularDesviacionEstandar(double[] numeros) {
        return Math.sqrt(calcularVarianza(numeros));
    }

    public void imprimirResultados(double[] numeros) {
        double media = calcularMedia(numeros);
        double varianza = calcularVarianza(numeros);
        double desviacion = calcularDesviacionEstandar(numeros);

        System.out.println("Media: " + media);
        System.out.println("Varianza: " + varianza);
        System.out.println("Desviación estándar: " + desviacion);
    }
    public static void main(String[] args) {
        double[] datos = {10, 20, 30, 40, 50};
        CalculadoraEstadisticas calc = new CalculadoraEstadisticas();
        calc.imprimirResultados(datos);
    }
}
