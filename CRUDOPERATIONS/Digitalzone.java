class Digitalzone 
{
    String laptopBrandNames[] = new String[6];
    int index;

    public boolean addLaptopBrand(String brand) {
        boolean isAdded = false;
        if (brand != null && !brand.isEmpty()) {
            laptopBrandNames[index++] = brand;
            isAdded = true;
        } else {
            System.out.println(brand + " is invalid");
        }
        return isAdded;
    }

    public void getLaptopBrands() {
        System.out.println("Available Laptop Brands are:");
        for (String b : laptopBrandNames) {
            if (b != null)
                System.out.println(b);
        }
    }

    public String getLaptopBrandByName(String brandName) {
        String name = null;
        for (String b : laptopBrandNames) {
            if (b != null && b.equals(brandName)) {
                name = b;
                break;
            }
        }
        if (name == null) {
            System.out.println(brandName + " is not found");
        }
        return name;
    }

    public boolean updateLaptopBrand(String existingBrand, String updatedBrand) {
        boolean isUpdated = false;
        for (int i = 0; i < laptopBrandNames.length; i++) {
            if (laptopBrandNames[i] != null && laptopBrandNames[i].equals(existingBrand)) {
                laptopBrandNames[i] = updatedBrand;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingBrand + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteLaptopBrand(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < laptopBrandNames.length; i++) {
            if (laptopBrandNames[i] != null && laptopBrandNames[i].equals(value)) {
                for (int j = i; j < laptopBrandNames.length - 1; j++) {
                    laptopBrandNames[j] = laptopBrandNames[j + 1];
                }
                laptopBrandNames[laptopBrandNames.length - 1] = null;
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