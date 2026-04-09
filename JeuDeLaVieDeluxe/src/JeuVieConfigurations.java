public class JeuVieConfigurations {

    public static boolean[][] configOscilateur() {
        boolean[][] grille = new boolean[9][9];
        grille[3][4] = true;
        grille[4][4] = true;
        grille[5][4] = true;
        return grille;
    }

    public static boolean[][] configGroupeClignotants() {
        boolean[][] grille = new boolean[15][15];
        grille[6][7] = true;
        grille[7][6] = true;
        grille[7][7] = true;
        grille[7][8] = true;
        grille[8][7] = true;
        return grille;
    }

    public static boolean[][] configPlaneur() {
        boolean[][] grille = new boolean[15][15];
        grille[7][7] = true;
        grille[8][8] = true;
        grille[9][6] = true;
        grille[9][7] = true;
        grille[9][8] = true;
        return grille;
    }

    public static boolean[][] configLWSS() {
        boolean[][] grille = new boolean[20][20];

        grille[8][2] = true;
        grille[8][6] = true;

        grille[9][7] = true;

        grille[10][2] = true;
        grille[10][7] = true;

        grille[11][3] = true;
        grille[11][4] = true;
        grille[11][5] = true;
        grille[11][6] = true;
        grille[11][7] = true;

        return grille;
    }

    public static boolean[][] configFloraison() {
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

        return grille;
    }

    public static boolean[][] configClown() {
        boolean[][] grille = new boolean[41][41];
        grille[19][19] = true;
        grille[19][20] = true;
        grille[19][21] = true;

        grille[20][19] = true;
        grille[20][21] = true;

        grille[21][19] = true;
        grille[21][21] = true;
        return grille;
    }

    public static boolean[][] configCanon() {
        boolean[][] grille = new boolean[25][100];
        grille[5][1] = true;
        grille[5][2] = true;
        grille[6][1] = true;
        grille[6][2] = true;

        grille[1][25] = true;

        grille[2][23] = true;
        grille[2][25] = true;

        grille[3][13] = true;
        grille[3][14] = true;
        grille[3][21] = true;
        grille[3][22] = true;
        grille[3][35] = true;
        grille[3][36] = true;

        grille[4][12] = true;
        grille[4][16] = true;
        grille[4][21] = true;
        grille[4][22] = true;
        grille[4][35] = true;
        grille[4][36] = true;

        grille[5][11] = true;
        grille[5][17] = true;
        grille[5][21] = true;
        grille[5][22] = true;

        grille[6][11] = true;
        grille[6][15] = true;
        grille[6][17] = true;
        grille[6][18] = true;
        grille[6][23] = true;
        grille[6][25] = true;

        grille[7][11] = true;
        grille[7][17] = true;
        grille[7][25] = true;

        grille[8][12] = true;
        grille[8][16] = true;

        grille[9][13] = true;
        grille[9][14] = true;

        return grille;
    }

}
