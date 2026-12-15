import MODELS.Deals;
import MODELS.Orders;
import MODELS.Product;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {


    }

    static Map<String, Product> AllProduct = new HashMap<>();
    static Map<String, Map<LocalDate, Deals>> allProductAndTheirDeals = new HashMap<>();
    static Map<String, Map<String, Integer>> customerStatus = new HashMap<>();
    static Map<String, Orders> AllOrders = new HashMap<>();

    public static void ingestProduct(Product product){
        if(AllProduct.containsKey(product.getProduct_id())){
            throw new IllegalArgumentException("already exist");
        }
        AllProduct.put(product.getProduct_id(), product);
    }
    public static void ingestOrders(Orders order){
        if(AllOrders.containsKey(order.getOrder_id())){
            throw new IllegalArgumentException("already exist");
        }
        AllOrders.put(order.getOrder_id(), order);

    }
    public static void ingestDeals(Deals deal){
        if(AllProduct.containsKey(deal.getProduct().getProduct_id())){
            Map<LocalDate, Deals> existing = allProductAndTheirDeals.getOrDefault(deal.getProduct().getProduct_id(), new HashMap<>());
            for(LocalDate date=deal.getStart_date(); !date.isAfter(deal.getEnd_date()); date = date.plusDays(1)){
                if(existing.containsKey(date)) {
                    throw new IllegalArgumentException("deal already contains");
                }
            }
            for(LocalDate date=deal.getStart_date(); !date.isAfter(deal.getEnd_date()); date = date.plusDays(1)){
                existing.put(date, deal);
            }
            allProductAndTheirDeals.put(deal.getProduct().getProduct_id(), existing);
        }else{
            throw new IllegalArgumentException("product doesnt exist");
        }
    }

    public static void placeOrders(Orders order){
        if(order.getProduct().getQuantity() < order.getQuantity()){
            throw new IllegalArgumentException("requested quantity exceeded");
        }
        Map<String, Integer> cusOrders =
                customerStatus.getOrDefault(
                        order.getCustomer_id(), new HashMap<>()
                );

        if(allProductAndTheirDeals.get(order.getProduct().getProduct_id()).containsKey(order.getOrder_date()) &&
                cusOrders.containsKey(order.getProduct().getProduct_id())){
            if(cusOrders.get(order.getProduct().getProduct_id()) + order.getQuantity() >
                    allProductAndTheirDeals.get(order.getProduct().getProduct_id()).get(order.getOrder_date()).getMax_units_per_cus()){
                throw new IllegalArgumentException("product purchase for the deal exceeded");
            }
        }

        cusOrders.put(order.getOrder_id(), cusOrders.getOrDefault(order.getOrder_id(), 0) + order.getQuantity());
        Product pro = AllProduct.get(order.getProduct().getProduct_id());
        pro.setQuantity(pro.getQuantity() - order.getQuantity());
        AllProduct.put(order.getProduct().getProduct_id(), pro);
        customerStatus.put(order.getCustomer_id(), cusOrders);
        AllOrders.put(order.getOrder_id(), order);
    }


}