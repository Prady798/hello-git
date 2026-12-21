package OOP;

class Avenger{
    // common responsibilities
    void saveEarth(){
        System.out.println("Saving Earth...");
    }

    void helpPeople(){
        System.out.println("helping people..");
    }
}

class Spiderman extends Avenger{
    String location="NewYork";
    String power="webbing";
    void usePower(){
        System.out.println("Spiderman uses "+power);
    }
    void showdetails(){
        System.out.println("Spiderman details..");
        System.out.println("Spiderman location: "+location);
        System.out.println("Spiderman power: "+power);
    }
}

public class AvengerApp {
    public static void main(String[] args){
        Spiderman sp=new Spiderman();
        sp.saveEarth();
        sp.helpPeople();
        sp.showdetails();
        sp.usePower();
    }
}

// comments
