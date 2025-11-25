import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;


public class Main {
    public static double convertcurrency(String fromCurrency, String toCurrency, double amount) {
        try {
            String urlstring = "https://open.er-api.com/v6/latest/" + fromCurrency;
            URL url = new URL(urlstring);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            br.close();
            JSONObject json = new JSONObject(response.toString());

            JSONObject rates = json.getJSONObject("rates");
            double rate = rates.getDouble(toCurrency);

            return amount * rate;
        } catch (Exception e){
            System.out.println("Error : " + e.getMessage());
            return -1;
        }
    }
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter source currency (e.g. USD, EUR, GBP)");
        String fromCurrency = sc.nextLine().toUpperCase();

        System.out.println("Enter target currency (e.g. USD,EUR,GBP)");
        String toCurrency = sc.nextLine().toUpperCase();

        System.out.println("Enter the amount you want to convert");
        double amount = sc.nextDouble();
        double result = convertcurrency(fromCurrency, toCurrency, amount);
        if(result != -1){
            System.out.printf(amount +" "+ fromCurrency +" ~ " + result +" "+ toCurrency);
        }else {
            System.out.println("conversion failed.");
        }
    }
}
