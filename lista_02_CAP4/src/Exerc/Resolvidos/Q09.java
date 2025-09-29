package Exerc.Resolvidos;
import java.util.Calendar;
import java.util.Date;

public class Q09 {
    public static void main(String[] args) {
        Calendar cal = Calendar.getInstance();
        Date d = new Date();
        cal.setTime(d);

        int dia = cal.get(Calendar.DAY_OF_MONTH);
        int mes = cal.get(Calendar.MONTH) + 1;
        int ano = cal.get(Calendar.YEAR);
        int hora = cal.get(Calendar.HOUR_OF_DAY);
        int min = cal.get(Calendar.MINUTE);

        String[] meses = {"janeiro","fevereiro","março","abril","maio","junho","julho",
                          "agosto","setembro","outubro","novembro","dezembro"};

        System.out.println("Data Atual: " + dia + "/" + mes + "/" + ano + " - " + meses[mes-1]);
        System.out.println("Hora Atual: " + hora + ":" + min);
    }
}
