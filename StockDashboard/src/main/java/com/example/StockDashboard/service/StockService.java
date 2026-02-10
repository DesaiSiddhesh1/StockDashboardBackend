package com.example.StockDashboard.service;


import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;
//
//@Service
//public class StockService {
//
//    public Map<String, Object> getStockData(String symbol) {
//
//        RestTemplate restTemplate = new RestTemplate();
//
//        String url =
//                "https://www.nseindia.com/api/quote-equity?symbol=" + symbol;
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.set("User-Agent", "Mozilla/5.0");
//        headers.set("Accept", "application/json");
//        headers.set("Referer", "https://www.nseindia.com/");
//
//        HttpEntity<String> entity = new HttpEntity<>(headers);
//
//        ResponseEntity<Map> response = restTemplate.exchange(
//                url,
//                HttpMethod.GET,
//                entity,
//                Map.class
//        );
//
//        Map data = response.getBody();
//
//        Map priceInfo = (Map) data.get("priceInfo");
//        Map metadata = (Map) data.get("metadata");
//
//        double lastPrice = Double.parseDouble(priceInfo.get("lastPrice").toString());
//        double open = Double.parseDouble(priceInfo.get("open").toString());
//        double high = Double.parseDouble(priceInfo.get("intraDayHighLow").toString().contains("max")
//                ? ((Map)priceInfo.get("intraDayHighLow")).get("max").toString() : "0");
//        double low = Double.parseDouble(priceInfo.get("intraDayHighLow").toString().contains("min")
//                ? ((Map)priceInfo.get("intraDayHighLow")).get("min").toString() : "0");
//        double prevClose = Double.parseDouble(priceInfo.get("previousClose").toString());
//
//        double change = lastPrice - prevClose;
//        double changePercent = (change / prevClose) * 100;
//
//        Map<String, Object> result = new HashMap<>();
//
//        result.put("symbol", symbol);
//        result.put("company", metadata.get("companyName"));
//        result.put("price", lastPrice);
//        result.put("open", open);
//        result.put("high", high);
//        result.put("low", low);
//        result.put("prevClose", prevClose);
//        result.put("change", String.format("%.2f", change));
//        result.put("changePercent", String.format("%.2f", changePercent));
//        result.put("volume", priceInfo.get("totalTradedVolume"));
//        result.put("avgVolume", priceInfo.get("totalTradedVolume"));
//        result.put("marketCap", metadata.get("marketCap"));
//        result.put("peRatio", metadata.get("pdSectorPe"));
//        result.put("dividendYield", "N/A");
//        result.put("week52High", priceInfo.get("weekHighLow"));
//        result.put("week52Low", priceInfo.get("weekHighLow"));
//        result.put("eps", "N/A");
//        result.put("beta", "N/A");
//
//        // Dummy history so frontend works unchanged
//        List<Map<String, Object>> history = new ArrayList<>();
//        for (int i = 1; i <= 12; i++) {
//            Map<String, Object> h = new HashMap<>();
//            h.put("day", "D" + i);
//            h.put("price", lastPrice - Math.random() * 10);
//            history.add(h);
//        }
//
//        result.put("history", history);
//
//        return result;
//    }
//}
//
@Service
public class StockService {

    public Map<String, Object> getStockData(String symbol) {

        RestTemplate restTemplate = new RestTemplate();

        String url =
                "https://www.nseindia.com/api/quote-equity?symbol=" + symbol;

        HttpHeaders headers = new HttpHeaders();
        headers.set("User-Agent", "Mozilla/5.0");
        headers.set("Accept", "application/json");
        headers.set("Referer", "https://www.nseindia.com/");

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<Map> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                Map.class
        );

        Map<String, Object> data = response.getBody();

        Map<String, Object> info =
                (Map<String, Object>) data.get("info");

        Map<String, Object> metadata =
                (Map<String, Object>) data.get("metadata");

        Map<String, Object> priceInfo =
                (Map<String, Object>) data.get("priceInfo");

        Map<String, Object> intra =
                (Map<String, Object>) priceInfo.get("intraDayHighLow");

        Map<String, Object> week =
                (Map<String, Object>) priceInfo.get("weekHighLow");

        Map<String, Object> preOpen =
                (Map<String, Object>) data.get("preOpenMarket");

        double lastPrice =
                Double.parseDouble(priceInfo.get("lastPrice").toString());

        double open =
                Double.parseDouble(priceInfo.get("open").toString());

        double high =
                Double.parseDouble(intra.get("max").toString());

        double low =
                Double.parseDouble(intra.get("min").toString());

        double prevClose =
                Double.parseDouble(priceInfo.get("previousClose").toString());

        double change = lastPrice - prevClose;
        double changePercent = (change / prevClose) * 100;

        Object volume =
                preOpen != null && preOpen.containsKey("totalTradedVolume")
                        ? preOpen.get("totalTradedVolume")
                        : 0;

        Map<String, Object> result = new HashMap<>();

        result.put("symbol", symbol);
        result.put("company", info.get("companyName"));
        result.put("price", lastPrice);
        result.put("open", open);
        result.put("high", high);
        result.put("low", low);
        result.put("prevClose", prevClose);
        result.put("change", String.format("%.2f", change));
        result.put("changePercent", String.format("%.2f", changePercent));

        result.put("volume", volume);
        result.put("avgVolume", volume);

        // NSE doesn't give this directly
        result.put("marketCap", "N/A");

        result.put("peRatio",
                metadata.containsKey("pdSymbolPe")
                        ? metadata.get("pdSymbolPe")
                        : "N/A");

        result.put("dividendYield", "N/A");

        result.put("week52High", week.get("max"));
        result.put("week52Low", week.get("min"));

        result.put("eps", "N/A");
        result.put("beta", "N/A");
        
        

        // Dummy history for chart
        List<Map<String, Object>> history = new ArrayList<>();

        for (int i = 1; i <= 12; i++) {
            Map<String, Object> h = new HashMap<>();
            h.put("day", "D" + i);
            h.put("price", lastPrice - Math.random() * 10);
            history.add(h);
        }
        
        

        result.put("history", history);

        return result;
    }

}



