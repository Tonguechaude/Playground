public class JeuDeLaVieDeluxe {

    public static void main(String[] args) {
        /*boolean[][] grilleTest = new boolean[][]{
                {false, false, false, false, false},
                {false, false, true, false, false},
                {false, false, true, false, false},
                {false, false, true, false, false},
                {false, false, false, false, false}
        };*/


        boolean[][] grille = new boolean[21][21];
        grille[9][9] = true;
        grille[9][10] = true;
        grille[9][11] = true;

        grille[10][8] = true;
        grille[10][10] = true;
        grille[10][12] = true;

        grille[11][9] = true;
        grille[11][10] = true;
        grille[11][11] = true;

        /*boolean[][] grille = new boolean[41][41];
        grille[19][19] = true;
        grille[19][20] = true;
        grille[19][21] = true;

        grille[20][19] = true;
        grille[20][21] = true;

        grille[21][19] = true;
        grille[21][21] = true;*/

        afficherGrilleJeu(grille);
        //compterNombreCellullesVoisinesVivantes(JeuVieConfigurations.configFloraison(), 10, 10);
        //compterNombreTotalCellullesVivantes(JeuVieConfigurations.configFloraison());
        //afficherGrilleJeu(prochaineGeneration(JeuVieConfigurations.configFloraison()));
        faireEvoluer(JeuVieConfigurations.configClown(), 110, 5);



    }


    /*
    ====================================================================================================================
    JEU DE LA VIE (environ 2 heures)
    ====================================================================================================================
    */

    /*
    //Affiche la grille booléenne passé en paramètre représentant une configuration du jeu de la vie.
    //Les cellules vivantes sont représentées par une étoile * et les cellules mortes par un espace.
    */
    public static void afficherGrilleJeu(boolean[][] grille) {
        for(int i= 0; i<grille.length; i++){
            for(int j= 0; j<grille[i].length; j++){
                if(grille[i][j]){
                    Ut.afficher(" * ");
                }
                else{
                    Ut.afficher("   ");
                }
            }
            Ut.afficherSL(" ");
        }
    }

    /*
    //Renvoie le nombre de cellules voisines "vivantes" autour de la cellule designee par les coordonnes "ligne" et "colonne"
    //dans la grille passée en paramètre.
    //Une cellule a huit cellules voisines (gauche, droite, haut, bas et quatre en diagonale)
    //La grille est "torique" (par exemple, la cellule "a droite" de la cellule du coin superieur droit est la
    //cellule du coin supérieur gauche...)
    */


    public static int compterNombreCellullesVoisinesVivantes(boolean[][] grille, int ligne, int colonne) {
        int CompteurDeCelluleVoisineVivante = 0;

        if (grille[Ut.modulo2(ligne - 1, grille.length)][Ut.modulo2(colonne, grille.length)]) {
            CompteurDeCelluleVoisineVivante++;
        }
        if (grille[Ut.modulo2(ligne + 1, grille.length)][Ut.modulo2(colonne, grille.length)]) {
            CompteurDeCelluleVoisineVivante++;
        }
        if (grille[Ut.modulo2(ligne - 1, grille.length)][Ut.modulo2(colonne - 1, grille.length)]) {
            CompteurDeCelluleVoisineVivante++;
        }
        if (grille[Ut.modulo2(ligne + 1, grille.length)][Ut.modulo2(colonne - 1, grille.length)]) {
            CompteurDeCelluleVoisineVivante++;
        }
        if (grille[Ut.modulo2(ligne, grille.length)][Ut.modulo2(colonne - 1, grille.length)]) {
            CompteurDeCelluleVoisineVivante++;
        }
        if (grille[Ut.modulo2(ligne - 1, grille.length)][Ut.modulo2(colonne + 1, grille.length)]) {
            CompteurDeCelluleVoisineVivante++;
        }
        if (grille[Ut.modulo2(ligne, grille.length)][Ut.modulo2(colonne + 1, grille.length)]) {
            CompteurDeCelluleVoisineVivante++;
        }
        if (grille[Ut.modulo2(ligne + 1, grille.length)][Ut.modulo2(colonne + 1, grille.length)]) {
            CompteurDeCelluleVoisineVivante++;
        }
        /*Ut.afficherSL(" ");
        Ut.afficher("Cette cellule posséde " + CompteurDeCelluleVoisineVivante + " cellules voisines vivantes");
        Ut.afficherSL(" ");*/
        return CompteurDeCelluleVoisineVivante;

    }
    /*
    //Renvoie le nombre total de cellules "vivantes" dans la grille passée en paramètre.
    */

    public static int compterNombreTotalCellullesVivantes (boolean[][] grille) {
        int CompteurDeCelluleVivante = 0;
        for(int i = 0; i<grille.length; i++){
            for( int j = 0; j<grille[i].length; j++){
                if(grille[i][j]){
                    CompteurDeCelluleVivante ++;
                }
            }
        }
        Ut.afficher("Il y a actuellement " + CompteurDeCelluleVivante + " cellules vivantes");
        return CompteurDeCelluleVivante;

    }


    /*
    //Calcule et renvoie une nouvelle grille correspondant à l'évolution de la grille passée en paramètre en appliquant
    //la règle d'évolution du jeu de la vie.*/

    public static boolean[][] prochaineGeneration(boolean[][] grille) {
        int ligne = grille.length;
        int colomne = grille[0].length;
        boolean[][] nouvellegrille = new boolean[ligne][colomne];

        for (int i = 0; i<nouvellegrille.length; i++){
            for(int j = 0; j<nouvellegrille[i].length; j++){
                int nombredevoisinvivant = compterNombreCellullesVoisinesVivantes(grille, i, j);

                if(grille[i][j]==true){
                    if(nombredevoisinvivant==2 || nombredevoisinvivant==3){
                        nouvellegrille[i][j] = true;
                    }
                    else{
                        nouvellegrille[i][j] = false;
                    }
                }
                else{
                    if (nombredevoisinvivant==3){
                        nouvellegrille[i][j]=true;
                    }
                }

            }
        }
        return nouvellegrille;
    }


    /*
    //Procédure qui permet de faire évoluer la grille passée en paramètre n fois.
    //Commence par afficher la grille et le nombre de cellules vivantes.
    //A chaque itération, la nouvelle grille est affichée ainsi que son nombre total de cellules vivantes.
    //Une pause est efefctuée entre chaque affichage.*/

    public static void faireEvoluer(boolean[][] grilleInitiale, int n,int v) {


        for(int i = 0; i<n;i++) {
            while(grilleInitiale != prochaineGeneration(grilleInitiale)){

                afficherGrilleJeu(prochaineGeneration(grilleInitiale));
                grilleInitiale = prochaineGeneration(grilleInitiale);
                compterNombreTotalCellullesVivantes(grilleInitiale);

                if (v == 1) {
                    Ut.pause(1000);
                }
                if (v == 2) {
                    Ut.pause(500);
                }
                if (v == 3) {
                    Ut.pause(250);
                }
                if (v == 4) {
                    Ut.pause(125);
                }
                if (v == 5) {
                    Ut.pause(65);
                }
                Ut.clearConsole();
            }
        }
    }


    /*
    //Permet à l'utilisateur de configurer une grille du jeu de la vie en fournissant ses dimensions,
    //le nombre de cellules à activer (rendre vivantes), le nombre d'itérations, la vitesse d'affichage...
    //La procédure permet ensuite d'afficher et de faire évoluer la grille configurée par l'utilisateur.
    public static void jouer() {

    }
    */
}
