class Library 
{
    String bookNames[] = new String[13];
    int index;

    public boolean addBook(String book) {
        boolean isAdded = false;
        if (book != null && !book.isEmpty()) {
            bookNames[index++] = book;
            isAdded = true;
        } else {
            System.out.println(book + " is invalid");
        }
        return isAdded;
    }


    public void getBooks() {
        System.out.println("Available Books are:");
        for (String b : bookNames) {
            if (b != null)
                System.out.println(b);
        }
    }

    public String getBookByName(String bookName) {
        String name = null;
        for (String b : bookNames) {
            if (b != null && b.equals(bookName)) {
                name = b;
                break;
            }
        }
        if (name == null) {
            System.out.println(bookName + " is not found");
        }
        return name;
    }

    public boolean updateBook(String existingBook, String updatedBook) {
        boolean isUpdated = false;
        for (int i = 0; i < bookNames.length; i++) {
            if (bookNames[i] != null && bookNames[i].equals(existingBook)) {
                bookNames[i] = updatedBook;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingBook + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteBook(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < bookNames.length; i++) {
            if (bookNames[i] != null && bookNames[i].equals(value)) {
                for (int j = i; j < bookNames.length - 1; j++) {
                    bookNames[j] = bookNames[j + 1];
                }
                bookNames[bookNames.length - 1] = null;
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