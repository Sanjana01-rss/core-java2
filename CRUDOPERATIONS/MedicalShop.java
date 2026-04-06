class MedicalShop 
{
    String medicineNames[] = new String[10];
    int index;

    public boolean addMedicine(String medicine) {
        boolean isAdded = false;
        if (medicine != null && !medicine.isEmpty()) {
            medicineNames[index++] = medicine;
            isAdded = true;
        } else {
            System.out.println(medicine + " is invalid");
        }
        return isAdded;
    }

    public void getMedicines() {
        System.out.println("Available Medicines are:");
        for (String m : medicineNames) {
            if (m != null)
                System.out.println(m);
        }
    }

    public String getMedicineByName(String medicineName) {
        String name = null;
        for (String m : medicineNames) {
            if (m != null && m.equals(medicineName)) {
                name = m;
                break;
            }
        }
        if (name == null) {
            System.out.println(medicineName + " is not found");
        }
        return name;
    }

    public boolean updateMedicine(String existingMedicine, String updatedMedicine) {
        boolean isUpdated = false;
        for (int i = 0; i < medicineNames.length; i++) {
            if (medicineNames[i] != null && medicineNames[i].equals(existingMedicine)) {
                medicineNames[i] = updatedMedicine;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingMedicine + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteMedicine(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < medicineNames.length; i++) {
            if (medicineNames[i] != null && medicineNames[i].equals(value)) {
                for (int j = i; j < medicineNames.length - 1; j++) {
                    medicineNames[j] = medicineNames[j + 1];
                }
                medicineNames[medicineNames.length - 1] = null;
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