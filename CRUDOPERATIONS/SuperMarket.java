class SuperMarket 
{
    String productNames[] = new String[8];
    int index;

    public boolean addProduct(String product) {
        boolean isAdded = false;
        if (product != null && !product.isEmpty()) {
            productNames[index++] = product;
            isAdded = true;
        } else {
            System.out.println(product + " is invalid");
        }
        return isAdded;
    }

    public void getProducts() {
        System.out.println("Available Products are:");
        for (String p : productNames) {
            if (p != null)
                System.out.println(p);
        }
    }

    public String getProductByName(String productName) {
        String name = null;
        for (String p : productNames) {
            if (p != null && p.equals(productName)) {
                name = p;
                break;
            }
        }
        if (name == null) {
            System.out.println(productName + " is not found");
        }
        return name;
    }
	
    public boolean updateProduct(String existingProduct, String updatedProduct) {
        boolean isUpdated = false;
        for (int i = 0; i < productNames.length; i++) {
            if (productNames[i] != null && productNames[i].equals(existingProduct)) {
                productNames[i] = updatedProduct;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingProduct + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteProduct(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < productNames.length; i++) {
            if (productNames[i] != null && productNames[i].equals(value)) {
                for (int j = i; j < productNames.length - 1; j++) {
                    productNames[j] = productNames[j + 1];
                }
                productNames[productNames.length - 1] = null;
                isDeleted = true;
                break;
            }
        }
        if (!isDeleted) {
            System.out.println(value + " is not found");
        }
        return isDeleted;
    }
}