class Amazon 
{
    String categoryNames[] = new String[21];
    int index;

    public boolean addCategory(String category) {
        boolean isAdded = false;
        if (category != null && !category.isEmpty()) {
            categoryNames[index++] = category;
            isAdded = true;
        } else {
            System.out.println(category + " is invalid");
        }
        return isAdded;
    }

    public void getCategories() {
        System.out.println("Available Categories are:");
        for (String c : categoryNames) {
            if (c != null)
                System.out.println(c);
        }
    }

    public String getCategoryByName(String categoryName) {
        String name = null;
        for (String c : categoryNames) {
            if (c != null && c.equals(categoryName)) {
                name = c;
                break;
            }
        }
        if (name == null) {
            System.out.println(categoryName + " is not found");
        }
        return name;
    }

    public boolean updateCategory(String existingCategory, String updatedCategory) {
        boolean isUpdated = false;
        for (int i = 0; i < categoryNames.length; i++) {
            if (categoryNames[i] != null && categoryNames[i].equals(existingCategory)) {
                categoryNames[i] = updatedCategory;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingCategory + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteCategory(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < categoryNames.length; i++) {
            if (categoryNames[i] != null && categoryNames[i].equals(value)) {
                for (int j = i; j < categoryNames.length - 1; j++) {
                    categoryNames[j] = categoryNames[j + 1];
                }
                categoryNames[categoryNames.length - 1] = null;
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