class WeatherStation 
{
    String temperatureReadings[] = new String[17];
    int index;

    public boolean addTemperature(String temp) {
        boolean isAdded = false;
        if (temp != null && !temp.isEmpty()) {
            temperatureReadings[index++] = temp;
            isAdded = true;
        } else {
            System.out.println(temp + " is invalid");
        }
        return isAdded;
    }

    public void getTemperatures() {
        System.out.println("Temperature Readings are:");
        for (String t : temperatureReadings) {
            if (t != null)
                System.out.println(t);
        }
    }

    public String getTemperatureByValue(String tempValue) {
        String value = null;
        for (String t : temperatureReadings) {
            if (t != null && t.equals(tempValue)) {
                value = t;
                break;
            }
        }
        if (value == null) {
            System.out.println(tempValue + " is not found");
        }
        return value;
    }

    public boolean updateTemperature(String existingTemp, String updatedTemp) {
        boolean isUpdated = false;
        for (int i = 0; i < temperatureReadings.length; i++) {
            if (temperatureReadings[i] != null && temperatureReadings[i].equals(existingTemp)) {
                temperatureReadings[i] = updatedTemp;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingTemp + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteTemperature(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < temperatureReadings.length; i++) {
            if (temperatureReadings[i] != null && temperatureReadings[i].equals(value)) {
                for (int j = i; j < temperatureReadings.length - 1; j++) {
                    temperatureReadings[j] = temperatureReadings[j + 1];
                }
                temperatureReadings[temperatureReadings.length - 1] = null;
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