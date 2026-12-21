package shop;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/**
 * A small, in-memory shopping cart used as the System Under Test for the
 * CSE482 Automated Software Testing lab (Part A - Cucumber/BDD).
 *
 * Catalogue:
 *   Pen         $2
 *   Notebook    $5
 *   Backpack    $40
 *   Headphones  $60
 *   (maximum 10 units of any single item in the cart)
 *
 * Discount codes:
 *   SAVE10 - 10% off any subtotal
 *   SAVE20 - 20% off, but only when the subtotal is $100 or more
 *            (if the subtotal is below $100 the code is accepted but gives no discount)
 *   anything else - rejected with "Invalid code"
 *
 * Shipping:
 *   $5 flat fee, free once the discounted subtotal reaches $50 or more.
 */
public class Cart {

    /** Fixed catalogue: item name -> unit price. */
    private static final Map<String, Double> CATALOGUE = new LinkedHashMap<>();
    static {
        CATALOGUE.put("Pen", 2.00);
        CATALOGUE.put("Notebook", 5.00);
        CATALOGUE.put("Backpack", 40.00);
        CATALOGUE.put("Headphones", 60.00);
    }

    private static final int MAX_QUANTITY_PER_ITEM = 10;
    private static final double FREE_SHIPPING_THRESHOLD = 50.00;
    private static final double FLAT_SHIPPING_COST = 5.00;

    private final Map<String, Integer> items = new LinkedHashMap<>();
    private String appliedDiscountCode;

    /** Returns the set of item names that exist in the catalogue. */
    public static Set<String> catalogueItems() {
        return CATALOGUE.keySet();
    }

    public static double priceOf(String itemName) {
        Double price = CATALOGUE.get(itemName);
        if (price == null) {
            throw new IllegalArgumentException("Unknown item: " + itemName);
        }
        return price;
    }

    /**
     * Adds a quantity of an item to the cart. Adding an item already present
     * increases its quantity rather than creating a duplicate line.
     *
     * @throws IllegalArgumentException("Quantity must be at least 1") if quantity < 1
     * @throws IllegalArgumentException("Quantity cannot exceed 10")   if the resulting
     *         quantity for that item would be more than 10
     */
    public void addItem(String itemName, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (!CATALOGUE.containsKey(itemName)) {
            throw new IllegalArgumentException("Unknown item: " + itemName);
        }
        int currentQuantity = items.getOrDefault(itemName, 0);
        int newQuantity = currentQuantity + quantity;
        if (newQuantity > MAX_QUANTITY_PER_ITEM) {
            throw new IllegalArgumentException("Quantity cannot exceed 10");
        }
        items.put(itemName, newQuantity);
    }

    /** Removes an item entirely from the cart (it will no longer appear at all). */
    public void removeItem(String itemName) {
        items.remove(itemName);
    }

    public boolean containsItem(String itemName) {
        return items.containsKey(itemName) && items.get(itemName) > 0;
    }

    public int quantityOf(String itemName) {
        return items.getOrDefault(itemName, 0);
    }

    public int numberOfDistinctItems() {
        return items.size();
    }

    /** Sum of (unit price x quantity) for every item in the cart, before any discount. */
    public double getSubtotal() {
        double subtotal = 0.0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            subtotal += CATALOGUE.get(entry.getKey()) * entry.getValue();
        }
        return round2(subtotal);
    }

    /**
     * Applies a discount code to the cart.
     *
     * @throws IllegalArgumentException("Invalid code") for any code other than SAVE10 / SAVE20
     */
    public void applyDiscountCode(String code) {
        if (!"SAVE10".equals(code) && !"SAVE20".equals(code)) {
            throw new IllegalArgumentException("Invalid code");
        }
        this.appliedDiscountCode = code;
    }

    public String getAppliedDiscountCode() {
        return appliedDiscountCode;
    }

    /** The dollar amount deducted by the currently applied discount code, if any. */
    public double getDiscountAmount() {
        double subtotal = getSubtotal();
        if ("SAVE10".equals(appliedDiscountCode)) {
            return round2(subtotal * 0.10);
        }
        if ("SAVE20".equals(appliedDiscountCode) && subtotal >= 100.00) {
            return round2(subtotal * 0.20);
        }
        return 0.0;
    }

    /** Subtotal after the discount (but before shipping) has been applied. */
    public double getDiscountedSubtotal() {
        return round2(getSubtotal() - getDiscountAmount());
    }

    /**
     * $5, or $0 once the discounted subtotal is $50 or more. An empty cart has
     * nothing to ship, so it is never charged shipping either.
     */
    public double getShippingCost() {
        if (items.isEmpty()) {
            return 0.0;
        }
        return getDiscountedSubtotal() >= FREE_SHIPPING_THRESHOLD ? 0.0 : FLAT_SHIPPING_COST;
    }

    /** Discounted subtotal + shipping. */
    public double getTotal() {
        return round2(getDiscountedSubtotal() + getShippingCost());
    }

    private static double round2(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
