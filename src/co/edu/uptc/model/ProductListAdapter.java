package co.edu.uptc.model;

import co.edu.uptc.pojo.Product;

public class ProductListAdapter {
    private static final String SEPARATOR = "|";
    private final ManagerList list;
    private MyList<Product> productsList;

    public ProductListAdapter() {
        this.list = new ManagerList();
        this.productsList = new MyList<>();
    }

    public void addProduct(Product product) {
        if (product == null) {
            return;
        }
        list.addEnd(serialize(product));
    }

    public Product[] toArray() {
        Product[] products = new Product[countNodes()];
        fillProductsArray(products);
        return products;
    }

    public Product[] sortedByDescription() {
        if (list.header == null) {
            return new Product[0];
        }

        loadProductsList();
        sortProductsList();
        return convertProductsListToArray();
    }

    public int removeByDescriptionContains(String text) {
        if (isInvalidText(text)) {
            return 0;
        }

        String criteria = normalizeText(text);
        return removeMatchingNodes(criteria);
    }

    private int countNodes() {
        int count = 0;
        Node current = list.header;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    private void fillProductsArray(Product[] products) {
        int index = 0;
        Node current = list.header;
        while (current != null) {
            Product product = deserialize(current.value);
            if (product != null) {
                products[index++] = product;
            }
            current = current.next;
        }
    }

    private void loadProductsList() {
        productsList = new MyList<>();
        Node current = list.header;
        while (current != null) {
            Product product = deserialize(current.value);
            if (product != null) {
                productsList.add(product);
            }
            current = current.next;
        }
    }

    private void sortProductsList() {
        productsList.sort((p1, p2) -> p1.getDescription().compareToIgnoreCase(p2.getDescription()));
    }

    private Product[] convertProductsListToArray() {
        Product[] result = new Product[productsList.size()];
        for (int i = 0; i < productsList.size(); i++) {
            result[i] = productsList.get(i);
        }
        return result;
    }

    private boolean isInvalidText(String text) {
        return text == null || text.trim().isEmpty();
    }

    private String normalizeText(String text) {
        return text.trim().toLowerCase();
    }

    private int removeMatchingNodes(String criteria) {
        int removed = 0;
        Node prev = null, current = list.header;
        while (current != null) {
            if (matchesCriteria(current, criteria)) {
                removed++;
                current = unlinkCurrent(prev, current);
                continue;
            }
            prev = current;
            current = current.next;
        }
        return removed;
    }

    private boolean matchesCriteria(Node current, String criteria) {
        Product product = deserialize(current.value);
        return product != null && product.getDescription().toLowerCase().contains(criteria);
    }

    private Node unlinkCurrent(Node prev, Node current) {
        if (prev == null) {
            list.header = current.next;
            return list.header;
        }
        prev.next = current.next;
        return prev.next;
    }

    private String serialize(Product product) {
        return product.getDescription() + SEPARATOR
                + product.getPrice() + SEPARATOR
                + product.getUnity();
    }

    private Product deserialize(String value) {
        if (value == null) {
            return null;
        }
        String[] parts = value.split("\\|", 3);
        if (parts.length < 3) {
            return null;
        }
        try {
            double price = Double.parseDouble(parts[1]);
            return new Product(parts[0], price, parts[2]);
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}