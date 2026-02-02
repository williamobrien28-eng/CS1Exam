import java.security.spec.RSAOtherPrimeInfo;

public class Greenhouse {
    public String name;
    public boolean sprinklersOn;
    public int numberOfFlowers;
    double randomNum;


    public static void main(String[] args) {
        Greenhouse greenhouse = new Greenhouse();
    }

    public Greenhouse() {
        System.out.println("Hello World! Good luck on your exams!");
        name = "Planting Parameters at the CSG";
        sprinklersOn = true;
        numberOfFlowers = 31;
        System.out.println("Welcome to " + name + "! It is " + sprinklersOn + " that we are watering plants right now. We have " + numberOfFlowers + " flowers!");
        numberOfFlowers = 17;
        System.out.println("Welcome to " + name + "! It is " + sprinklersOn + " that we are watering plants right now. We have " + numberOfFlowers + " flowers!");
        randomReplant();
        veggieOfTheDay("Peppers");
        countFlowers();
        changeTemperature();
        Plant kimPlant = new Plant(3, "Orange", true);
        kimPlant.printInfo();
        Plant myPlant = new Plant(4, "Yellow", true);
        myPlant.printInfo();
        starTriangle(3);

    }

    public void randomReplant() {
        int randomInt;
        randomInt = (int) (Math.random() * 16);
        System.out.println(randomInt);
        System.out.println("We are replanting " + randomInt + " vegetables today!");


    }

    public void veggieOfTheDay(String veggie) {
        System.out.println("Todays chosen veggie is " + veggie + ".");

    }

    public void countFlowers() {
        for (int x = 2; x <= 6; x++)
            System.out.println(x);
        System.out.println();
        for (int y = 20; y <= 110; y = y + 30)
            System.out.println(y);
        for (int i = 8; i >= 0; i = i - 1)
            System.out.print(i + ", ");
        System.out.println();

    }

    public void changeTemperature() {
        randomNum = (Math.random());
        System.out.println(randomNum);
        if (randomNum < 0.25)
            System.out.println("The temperature has decreased by 2 degrees");
        if (randomNum >= 0.25 && randomNum < 0.5)
            System.out.println("The temperature has decreased by 1 degree");
        if (randomNum >= 0.5 && randomNum < 0.75)
            System.out.println("The temperature has increased by 1 degree");
        if (randomNum >= 0.75 && randomNum < 1)
            System.out.println("The temperature has increased by 2 degrees");


    }

    public void starTriangle(int size) {
            for (int x = 1; x <= 7; x++) {
               if (x==1)
                   System.out.println("*");
                if (x==2)
                    System.out.println("**");
                if (x==3)
                    System.out.println("***");
                if (x==4)
                    System.out.println("****");
                if (x==5)
                    System.out.println("*****");
                if (x==6)
                    System.out.println("*******");

                if (x==7)
                    System.out.println("*******");





            }


        }


    }

