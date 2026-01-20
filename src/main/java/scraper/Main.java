package scraper;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
    String url = "https://pl.wikipedia.org/wiki/Wikipedia:Strona_g%C5%82%C3%B3wna";

    try {
        Document doc = Jsoup.connect(url).get();
        System.out.println("Połączono z: " + doc.title());

        Elements news = doc.select("b a"); 

        System.out.println("--- Znalezione pogrubione linki ---");
        
        int count = 0;
        for (Element link : news) {
            if (!link.text().isBlank() && count < 10) { 
                System.out.println("-> " + link.text());
                count++;
            }
        }

        if (count == 0) {
            System.out.println("Nadal nic. Spróbujmy wypisać dowolny tekst z klasy 'main-page-content':");
            System.out.println(doc.select(".main-page-content").text().substring(0, 200) + "...");
        }

    } catch (IOException e) {
        System.err.println("Błąd: " + e.getMessage());
    }
}
}