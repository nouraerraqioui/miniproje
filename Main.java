//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    System.out.println("=== Menu Gestion des Cours === \n" );
    System.out.println("1. Ajouter un étudiant \n" ) ;
    System.out.println("2. Ajouter un instructeur \n" );
    System.out.println("3. Ajouter un cours \n");
    System.out.println("4. Inscrire un étudiant à un cours \n" ) ;
    System.out.println("5. Assigner un instructeur à un cours \n" );
    System.out.println("6. Afficher les détails d’un cours \n" );
    System.out.println(  "7. Quitter");
    do {
     Scanner sc = new Scanner(System.in);
     int choice = sc.nextInt();
     switch (choice) {
         case 1 :;break;
         case 2 : ; break;
         case 3 : ; break;
         case 4 :; break;
         case 5 : ; break;
         case 6 : ;break;
         case 7 : System.out.println("auvoir"); break;
         default:
     }}
while(choice!=7);

}


