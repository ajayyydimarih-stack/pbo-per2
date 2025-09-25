public class App {
    public static void main(String[] args) throws Exception {
        Iphone Iphone1 = new Iphone();
        Iphone Iphone2 = new Iphone();
    
    
    Iphone1.color = "Gold";
    Iphone2.color = "Red";
    
    Iphone1.nyala();
    Iphone1.mati();
    Iphone1.berdering();

    Iphone2.nyala();
    Iphone2.mati();
    Iphone2.berdering();

    Iphone iGold = new Iphone();
    Iphone iGreen = new Iphone();
    Iphone iGrey = new Iphone ();
    Iphone iDarkGrey = new Iphone();

    iGold.color = "Gold";
    iGreen.color = "Green";
    iGrey.color = "Grey";
    iDarkGrey.color = "Dark Grey";

    iGold.storage = "64GB";
    iGreen.storage = "128GB";
    iGrey.storage = "512";
    iDarkGrey.storage = "64GB";
}
}
