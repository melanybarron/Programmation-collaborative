public class Personne {
    String prenom;
    int age;

    public void afficherMessage(){
        System.out.println("Bonjour " + prenom + " tu as " + age + " ans");

        if (age>= 18){
            System.out.println("Tu es majeur");
        }else{
            System.out.println("tu est mineur");
        }
    }

}
