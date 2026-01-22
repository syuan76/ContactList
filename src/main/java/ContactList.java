import java.util.Scanner;
import java.util.ArrayList;

public class ContactList {
    private ArrayList<Person> contacts;

    public ContactList() {
        contacts = new ArrayList<Person>();
    }

    public ArrayList<Person> getContacts() {
        return contacts;
    }

    public void addContact() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Select a type of contact to add: ");
        System.out.println("1. Student");
        System.out.println("2. Chess Player");
        String type = sc.nextLine();

        System.out.println("Please fill in the following information.");
        System.out.println("First Name: ");
        String first = sc.nextLine();

        System.out.println("Last Name: ");
        String last = sc.nextLine();

        System.out.println("Phone Number: ");
        String phone = sc.nextLine();

        if (type.equals("1")) {
            System.out.println("Grade: ");
            int grade = sc.nextInt();
            sc.nextLine();
            contacts.add(new Student(first, last, phone, grade));
        } else if (type.equals("2")) {
            System.out.println("Rating: ");
            int rating = sc.nextInt();
            sc.nextLine();
            contacts.add(new ChessPlayer(first, last, phone, rating));
        }
    }

    public void printContacts() {
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println(contacts.get(i));
        }
    }

    public void sort(int sortBy) {
        for (int i = 0; i < contacts.size() - 1; i++) {
            for (int j = 0; j < contacts.size() - 1 - i; j++) {
                Person a = contacts.get(j);
                Person b = contacts.get(j + 1);

                if (sortBy == 0) {
                    if (a.getFirstName().compareTo(b.getFirstName()) > 0) {
                        contacts.set(j, b);
                        contacts.set(j + 1, a);
                    }
                } else if (sortBy == 1) {
                    if (a.getLastName().compareTo(b.getLastName()) > 0) {
                        contacts.set(j, b);
                        contacts.set(j + 1, a);
                    }
                } else if (sortBy == 2) {
                    if (a.getPhoneNumber().compareTo(b.getPhoneNumber()) > 0) {
                        contacts.set(j, b);
                        contacts.set(j + 1, a);
                    }
                }
            }
        }
    }

    public Person searchByFirstName(String firstName) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getFirstName().equals(firstName)) {
                return contacts.get(i);
            }
        }
        return null;
    }

    public Person searchByLastName(String lastName) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getLastName().equals(lastName)) {
                return contacts.get(i);
            }
        }
        return null;
    }

    public Person searchByPhoneNumber(String phoneNumber) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getPhoneNumber().equals(phoneNumber)) {
                return contacts.get(i);
            }
        }
        return null;
    }

    public void listStudents() {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i) instanceof Student) {
                System.out.println(contacts.get(i));
            }
        }
    }

    public void printMenu() {
        System.out.println("Menu: ");
        System.out.println("1. Add Contact");
        System.out.println("2. List All Contacts By First Name");
        System.out.println("3. List All Contacts By Last Name");
        System.out.println("4. List All Contacts By Phone Number");
        System.out.println("5. List All Students");
        System.out.println("6. Search By First Name");
        System.out.println("7. Search By Last Name");
        System.out.println("8. Search By Phone Number");
        System.out.println("0. Exit");
    }

    public void run() {
        Scanner sc = new Scanner(System.in);
        String input;
        while (true) {
            printMenu();
            input = sc.nextLine();

            if (input.equals("0")) {
                break;
            } else if (input.equals("1")) {
                addContact();

            } else if (input.equals("2")) {
                sort(0);
                printContacts();

            } else if (input.equals("3")) {
                sort(1);
                printContacts();

            } else if (input.equals("4")) {
                sort(2);
                printContacts();

            } else if (input.equals("5")) {
                listStudents();

            } else if (input.equals("6")) {
                System.out.println("Enter a name: ");
                String name = sc.nextLine();
                Person result = searchByFirstName(name);
                if (result == null) {
                    System.out.println(name + " is not in the list.");
                } else {
                    System.out.println(result);
                }

            } else if (input.equals("7")) {
                System.out.println("Enter a name: ");
                String name = sc.nextLine();
                Person result = searchByLastName(name);
                if (result == null) {
                    System.out.println(name + " is not in the list.");
                } else {
                    System.out.println(result);
                }

            } else if (input.equals("8")) {
                System.out.println("Enter a number: ");
                String num = sc.nextLine();
                Person result = searchByPhoneNumber(num);
                if (result == null) {
                    System.out.println(num + " is not in the list.");
                } else System.out.println(result);

            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        ContactList list = new ContactList();
        list.run();
    }
}
