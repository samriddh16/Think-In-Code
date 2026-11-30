import java.util.HashMap;
import java.util.Map;

// Remember one thing, that the products ID may not be in normal index order that is, idx 3 may contain a
// product with ID 45. So we can either use a HashMap or we can create a new arr of length products+1 and store
// the prices in respective indexes of products[i];

public class Hash5_ApplyDiscountEveryNOrders {
    public static void main(String[] args) {
        int n = 3;
        int discount = 50;

        int[] products = {1, 2, 3, 4, 5, 6, 7};
        int[] prices = {100, 200, 300, 400, 500, 600, 700};

        // First operation: construct the Cashier object
        Cashier cashier = new Cashier(n, discount, products, prices);

        // Second operation: first getBill call
        int[] product1 = {1, 2};
        int[] amount1 = {1, 2};
        System.out.println(cashier.getBill(product1, amount1));

        // Third operation: second getBill call
        int[] product2 = {3, 4};
        int[] amount2 = {2, 1};
        System.out.println(cashier.getBill(product2, amount2));

        // Fourth operation: third getBill call
        int[] product3 = {5, 6};
        int[] amount3 = {1, 1};
        System.out.println(cashier.getBill(product3, amount3));
    }

    static class Cashier {

        int count=0;
        int nn=0;
        double ndiscount=0;
        int[] nproducts = null;
        int[] nprices = null;
        Map<Integer,Integer> map = null;
        public Cashier(int n, int discount, int[] products, int[] prices) {
            nn=n;
            ndiscount=discount;
            nproducts=products;
            nprices=prices;
            map = new HashMap<>();
            for(int i=0 ; i<products.length ; i++)
                map.put(products[i],i);
        }

        public double getBill(int[] product, int[] amount) {
            count++;
            double subtotal=0;
            int idx=-1;
            for(int i=0 ; i<product.length ; i++){
                idx = map.get(product[i]);
                subtotal+= nprices[idx]*amount[i];
            }
            if(count%nn==0){
                subtotal*=((100-ndiscount)/100);
            }
            return subtotal;
        }
    }
}
