class Showroom 
{
    String managerNames[] = new String[8];
    int index;

    public boolean addManager(String manager) {
        boolean isAdded = false;
        if (manager != null && !manager.isEmpty()) {
            if (index < managerNames.length) {
                managerNames[index++] = manager;
                isAdded = true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(manager + " is invalid");
        }
        return isAdded;
    }

    public void getManagers() {
        System.out.println("Showroom Managers are:");
        for (String m : managerNames) {
            if (m != null)
                System.out.println(m);
        }
    }

    public String getManagerByName(String managerName) {
        String name = null;
        for (String m : managerNames) {
            if (m != null && m.equals(managerName)) {
                name = m;
                break;
            }
        }
        if (name == null) {
            System.out.println(managerName + " is not found");
        }
        return name;
    }

    public boolean updateManager(String existingManager, String updatedManager) {
        boolean isUpdated = false;
        for (int i = 0; i < managerNames.length; i++) {
            if (managerNames[i] != null && managerNames[i].equals(existingManager)) {
                managerNames[i] = updatedManager;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingManager + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteManager(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < managerNames.length; i++) {
            if (managerNames[i] != null && managerNames[i].equals(value)) {
                for (int j = i; j < managerNames.length - 1; j++) {
                    managerNames[j] = managerNames[j + 1];
                }
                managerNames[managerNames.length - 1] = null;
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