import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<int[]> ids = new ArrayList<>();
        ArrayList<String> names = new ArrayList<>();

        int choice;
        while (sc.hasNextInt()) {
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                int id = sc.nextInt();
                sc.nextLine();
                String name = sc.nextLine();
                ids.add(new int[]{id});
                names.add(name);
                System.out.println("Book Added Successfully!");

            } else if (choice == 2) {
                if (ids.isEmpty()) {
                    System.out.println("No Books Found.");
                } else {
                    System.out.println("Book Records:");
                    for (int i = 0; i < ids.size(); i++) {
                        System.out.println("ID   : " + ids.get(i)[0]);
                        System.out.println("Name : " + names.get(i));
                    }
                }

            } else if (choice == 3) {
                int id = sc.nextInt();
                sc.nextLine();
                for (int i = 0; i < ids.size(); i++) {
                    if (ids.get(i)[0] == id) {
                        ids.remove(i);
                        names.remove(i);
                        break;
                    }
                }
                System.out.println("Book Deleted Successfully!");

            } else if (choice == 4) {
                System.out.println("Thank You!");
                break;
            }
        }
    }
}
