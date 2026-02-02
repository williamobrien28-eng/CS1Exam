public class Plant {
    public int numWeeksOld;
    public String color;
    public boolean isEdible;

    public Plant(int pnumWeeksOld, String pcolor, boolean pisEdible){
        numWeeksOld = pnumWeeksOld;
        color = pcolor;
        isEdible = pisEdible;


    }
    public void printInfo(){
        System.out.println("The plant is " + numWeeksOld + " weeks old. It is " + color + " and it is " + isEdible + " that this plant is edible.");

    }


}
