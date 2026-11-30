//class CinemaTicket {
//    String title;
//    int row;
//    int price;
//
//    public CinemaTicket(String title, int row, int price) {
//        this.title = title;
//        this.row = row;
//        this.price = price;
//    }
//
//    public CinemaTicket(String title, int row) {
//        this.title = title;
//        this.row = row;
//        this.price = 10;
//    }
//
//    public void printInfo() {
//        System.out.println("Title: " + title + ", Row" + row + ", Price: " + price + "GEL");
//    }
//
//
//    public class Main {
//        public static void main(String[] args) {
//            CinemaTicket ticket1 = new CinemaTicket("Interstellar", 5, 15);
//            CinemaTicket ticket2 = new CinemaTicket("The Matrix", 8);
//
//
//            ticket1.printInfo();
//            ticket2.printInfo();
//
//        }
//    }
//}
//

//2

//class DeskLamp{
//    private int brightness;
//
//    public DeskLamp(){
//        this.brightness = 50;
//    }
//
//    public int getBrightness(){
//        return brightness;
//    }
//    public void setBrightness(int brightness){
//        if(brightness >= 0 & brightness <= 100){
//            this.brightness = brightness;
//        }
//    }
//}
//
//public class Main{
//    public static void main(String[] args) {
//        DeskLamp lamp1 = new DeskLamp();
//        DeskLamp lamp2 = new DeskLamp();
//
//        lamp1.setBrightness(100);
//        lamp2.setBrightness(120);
//
//        System.out.println("Lamp1 brightness: " + lamp1.getBrightness());
//        System.out.println("Lamp2 brightness: " + lamp2.getBrightness());
//    }
//}

//3


//class Parcel {
//    int weightKg;
//
//    public Parcel(int weightKg){
//        this.weightKg = weightKg;
//    }
//
//    public int deliveryCost(){
//        return 4 + (2 * weightKg);
//    }
//
//    public int deliveryCost(boolean express){
//        if(express){
//            return deliveryCost() + 5;
//        }
//        return deliveryCost();
//    }
//}
//
//public class Main {
//        public static void main(String[] args) {
//            Parcel parcel = new Parcel(3);
//
//            System.out.println(parcel.deliveryCost());
//            System.out.println(parcel.deliveryCost(false));
//            System.out.println(parcel.deliveryCost(true));
//
//        }
//}


//4

//class Enrollment{
//    private static int counter = 0;
//    private final int number;
//    private String participantName;
//
//    public Enrollment(String participantName){
//        this.participantName = participantName;
//        counter++;
//        this.number = counter;
//    }
//
//    public int getNumber(){
//        return number;
//    }
//    public String getParticipantName(){
//        return participantName;
//    }
//    public static int getTotalEnrollments(){
//        return counter;
//    }
//}
//
//public class Main {
//       public static void main(String[] args) {
//           Enrollment e1 = new Enrollment("Ani");
//           Enrollment e2 = new Enrollment("Vato");
//           Enrollment e3 = new Enrollment("Mea");
//
//           System.out.println(e1.getNumber() + " - " + e1.getParticipantName());
//           System.out.println(e2.getNumber() + " - " + e2.getParticipantName());
//           System.out.println(e3.getNumber() + " - " + e3.getParticipantName());
//
//           System.out.println("Total enrollments: " + Enrollment.getTotalEnrollments());
//
//
//       }
//}

//5

//class Runner {
//    private String name;
//    private int timeSeconds;
//
//    public Runner(String name, int timeSeconds){
//        this.name = name;
//        this.timeSeconds = timeSeconds;
//    }
//
//    public String getName(){
//        return name;
//    }
//    public int getTimeSeconds(){
//        return timeSeconds;
//    }
//}
//
//public class Main {
//       public static Runner findFastest(Runner[] runners){
//            if (runners.length == 0){
//                return null;
//            }
//
//            Runner fastest = runners[0];
//            for(int i = 1; i < runners.length; i++){
//                if (runners[i].getTimeSeconds() < fastest.getTimeSeconds()){
//                    fastest = runners[i];
//                }
//            }
//            return fastest;
//       }
//       public static void main(String[] args){
//           Runner[] runners = {
//                   new Runner("Ani", 62),
//                   new Runner("Salome", 55),
//                   new Runner("Giorgi", 55),
//                   new Runner("Luka", 58),
//           };
//
//           Runner fastest = findFastest(runners);
//           if (fastest != null){
//               System.out.println(fastest.getName()+ " - " + fastest.getTimeSeconds());
//           }
//
//            Runner[] emptyRunners = {};
//            System.out.println(findFastest(emptyRunners));
//    }
//}

//6

class GiftCard {
    private int balance;
    private boolean locked;

    public GiftCard(int balance){
        if(balance < 0){
            this.balance = 0;
        }else{
            this.balance = balance;
        }
        this.locked = false;
    }

    public int getBalance(){
        return balance;
    }
    public void lock(){
        this.locked = true;
    }
    public void unlock(){
        this.locked = false;
    }

    public  boolean transferTo(GiftCard recipient, int amount){
        if(this.locked || recipient== null || recipient.locked || recipient ==this){
            return false;
        }
        if(amount<1 || amount >100){
            return false;
        }
        if(this.balance < amount){
            return false;
        }

        this.balance -= amount;
        recipient.balance += amount;
        return true;
    }
}

public class Main {
    public static void main(String[] args) {
        GiftCard card1 = new GiftCard(150);
        GiftCard card2 = new GiftCard(20);

        card2.lock();
        boolean result1 = card1.transferTo(card2, 30);
        System.out.println("Result 1: " + result1 + " | Card 1: " +card1.getBalance() + " Card 2: " + card2.getBalance());

        card2.unlock();
        boolean result2 = card1.transferTo(card2, 30);
        System.out.println("Result 2: " + result2 + " | Card 1: " +card1.getBalance() + " Card 2: " + card2.getBalance());

        boolean result3 = card1.transferTo(card2, 101);
        System.out.println("Result 3: " + result3 + " | Card 1: " +card1.getBalance() + " Card 2: " + card2.getBalance());
    }
}
