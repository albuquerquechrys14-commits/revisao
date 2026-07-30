public class conversao {
    static void main() {
        double dolar = 5.08;
        double euro = 5.87;
        double real = Double.parseDouble(IO.readln("qual o valor deseja converter?"));

        IO.println(String.format("Em dólar: " + real/5.08 + " dolares"));
        IO.println("Em Euro: " + "%.2f" + real/5.87 + " Euro");
    }
}
