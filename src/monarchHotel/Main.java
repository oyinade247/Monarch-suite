package monarchHotel;


import java.util.Objects;
import java.util.Scanner;
import java.util.ArrayList;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static Guest currentUser = null;
    private static Admin admin = new Admin("Oyin", "08107891549", "oyin@gmail.com", "password");
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        home();

    }

    public static void home() {
        String prompt = """
                    MONARCH HOTEL
                  1 => SIGNUP AS A GUEST
                  2 => LOGIN AS ADMIN OR GUEST
                
                """;
        System.out.println(prompt);
        System.out.println("Enter an Option: ");
        String homepage = input.nextLine();
        switch (homepage) {
            case "1" -> signUpAs_aGuest();
            case "2" -> loginAsGuest();
            case "0" -> System.out.print("Exiting");
            default -> {
                System.out.println("invalid choice try again");
                home();
            }
        }
    }




    public static void loginAsGuest() {
        String email = "";
        String password = "";

        do {
            System.out.print("Enter your email: ");
            email = input.nextLine();
            if (isNotValidEmail(email)) System.out.println("Invalid email, try again");
        } while (isNotValidEmail(email));

        do {
            System.out.print("Enter your password: ");
            password = input.nextLine();
            if (password.trim().length() < 6) System.out.println("Invalid password, try again");
        } while (password.trim().length() < 6);

        if (admin.getEmail().equals(email) && admin.getPassword().equals(password)) {
            adminMenu();
            return;
        }

        Guest guest  = admin.loginGuest(email, password);
        if(guest != null){
            currentUser = guest;
            guestMenu();

        }
        else{
            System.out.println("invalid email or password");
            home();
        }
    }



    private static boolean isNotValidEmail(String email) {
        return Objects.equals(email, "") || !email.contains("@gmail.com");
    }

    public static void signUpAs_aGuest() {
            String prompt = """
                       WELCOME\s
                    \s""";

                String name = "";
                String phone = "";
                String email = "";
                String password = "";
            do {
                System.out.print("Enter your name: ");
                 name = input.nextLine();
                 if(name.isBlank()) System.out.print("invalid name, enter again");
            }while(name.isBlank());

            do {
                System.out.print("Enter your phoneNumber: ");
                 phone = input.nextLine();
                 if(phone.length() != 11 || phone.isBlank() )System.out.print("invalid number , enter again");
            }while((phone.length() != 11 || phone.isBlank()) || phone.contains("abcdefghijklmnopqrstuvwxyz"));


            do {
                System.out.print("Enter your email: ");
                 email = input.nextLine();
                 if(email.isBlank() || !email.contains("@gmail.com"))System.out.println("invalid email(e.g aaa@gmail.com)");
            }while(email.isBlank() || !email.contains("@gmail.com"));

            do {
                System.out.print("Enter your password: ");
                password = input.nextLine();
                if(password.trim().length() < 6)System.out.print("invalid password, re-enter!!(minimum of 6 characters)");
            }while(password.trim().length() < 6);
            Guest guest = new Guest(name,phone,email, password);
            admin.addGuest(guest);
            home();
        }



        public static void adminMenu(){
            String prompt = """
                       WELCOME MADAM OYINADEE
                      \s
                       OPTIONS
                      \s
                       1 => VIEW ALL ROOMS
                      \s
                       2 => MANAGE RESERVATION
                      \s
                       3 => GENERATE REPORT
                      \s
                       4 => MARK ROOM FOR MAINTENANCE
                      \s
                       5 => ADD ROOMS
                      \s
                       6 => VIEW GUEST DETAILS
                      \s
                   \s""";
            System.out.print(prompt);
            System.out.print("click any number: ");
            String guests = input.nextLine();
            switch(guests) {
                case "1" -> viewAllRooms();
                case "0" -> System.out.println("existing");
            }


        }


        public static void viewAllRooms(){
            Room room1 = new Room(RoomType.SINGLE, RoomStatus.ISAVAILIABLE);
            admin.addRoom(room1);
            for(Room room : admin.viewAllRoom()){
                System.out.print("Room Number" + room.getRoomNumber()  + "\nType" + determineType(room.getRoomType())  + "\nPrice" + room.getRoomType().getPrice() );
                System.out.println();
            }
        }
        public static String determineType(RoomType type) {
            if (type == RoomType.SINGLE) return "single";
            else if (type == RoomType.DOUBLE) return "double";
            else return "suite";
        }

//        public static void addRoom(){
//
//        }



    public static void guestMenu(){
       String prompt = """
                WELCOME, OUR ESTEEMED CUSTOMER!
                OPTIONS:
        1. BOOK ROOM
        2. VIEW BOOKING
        3. EDIT PROFILE
        4. CHECK ROOM AVALIABILITY
        5. PAYMENT STATUS
        6. CANCEL BOOKING
        7. VIEW ALL AVAILIABLE ROOM
        8. VIEW NOTIFICATION
        
        """;
       System.out.print(prompt);
    }






}