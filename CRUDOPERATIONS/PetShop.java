class PetShop
{
    String accessories[] = new String[16];
    int index;

    public boolean addAccessory(String accessory) {
        boolean isAdded = false;
        if (accessory != null && !accessory.isEmpty()) {
            accessories[index++] = accessory;
            isAdded = true;
        } else {
            System.out.println(accessory + " is invalid");
        }
        return isAdded;
    }

    public void getAccessories() {
        System.out.println("Pet Accessories are:");
        for (String a : accessories) {
            if (a != null)
                System.out.println(a);
        }
    }

    public String getAccessoryByName(String accessoryName) {
        String name = null;
        for (String a : accessories) {
            if (a != null && a.equals(accessoryName)) {
                name = a;
                break;
            }
        }
        if (name == null) {
            System.out.println(accessoryName + " is not found");
        }
        return name;
    }

    public boolean updateAccessory(String existingAccessory, String updatedAccessory) {
        boolean isUpdated = false;
        for (int i = 0; i < accessories.length; i++) {
            if (accessories[i] != null && accessories[i].equals(existingAccessory)) {
                accessories[i] = updatedAccessory;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingAccessory + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteAccessory(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < accessories.length; i++) {
            if (accessories[i] != null && accessories[i].equals(value)) {
                for (int j = i; j < accessories.length - 1; j++) {
                    accessories[j] = accessories[j + 1];
                }
                accessories[accessories.length - 1] = null;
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