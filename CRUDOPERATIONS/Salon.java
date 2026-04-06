class Salon 
{
    String services[] = new String[7];
    int index;

    public boolean addService(String service) {
        boolean isAdded = false;
        if (service != null && !service.isEmpty()) {
            if (index < services.length) {
                services[index++] = service;
                isAdded = true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(service + " is invalid");
        }
        return isAdded;
    }

    public void getServices() {
        System.out.println("Salon Services are:");
        for (String s : services) {
            if (s != null)
                System.out.println(s);
        }
    }

    public String getServiceByName(String serviceName) {
        String name = null;
        for (String s : services) {
            if (s != null && s.equals(serviceName)) {
                name = s;
                break;
            }
        }
        if (name == null) {
            System.out.println(serviceName + " is not found");
        }
        return name;
    }

    public boolean updateService(String existingService, String updatedService) {
        boolean isUpdated = false;
        for (int i = 0; i < services.length; i++) {
            if (services[i] != null && services[i].equals(existingService)) {
                services[i] = updatedService;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingService + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteService(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < services.length; i++) {
            if (services[i] != null && services[i].equals(value)) {
                for (int j = i; j < services.length - 1; j++) {
                    services[j] = services[j + 1];
                }
                services[services.length - 1] = null;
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