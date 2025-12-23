import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws Exception{
        // request the entire page from the URL
        // define a String variable and scrape the website with jsoup for product title and price
        String url = "https://www.scrapingcourse.com/ecommerce";


        try {
            Document doc = Jsoup.connect(url).get();

            String bannerTitle = doc.select("div.site-title").text();
            System.out.println("Banner: " + bannerTitle);

            //Elements products = doc.select("div.li.product");
            Elements products = doc.select(".product");

            for (Element pr : products) {
                String title = pr.select(".woocommerce-loop-product__title").text();
                String price = pr.select(".price").text();
                System.out.println(title + " - " + price);
            }
        }catch (IOException e) {
            e.printStackTrace();
        }
    }
}
