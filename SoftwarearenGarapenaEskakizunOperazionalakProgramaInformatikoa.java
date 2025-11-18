import java.util.Scanner;

public class SoftwarearenGarapenaEskakizunOperazionalakProgramaInformatikoa {
    public static void main(String[] args) {
        /*
         * Debugerra zure programan dituzun arazoak konpontzeko erabiltzen da.
         * Debugerraren tresna nagusia breakpointak dira, hauek zure programaren
         * linea batean jartzen dire programa gelditzeko puntuauk dira
         * .Programa puntu horreta iristen denean gelditu egiten da (hauek arazoa
         * ematen diguen funtzioaren linean jartzen dira) eta tresna barra bat
         * irekitzen da, horren bidez lineazka aurreratzako
         * opzioa ematen du debugerrak baita funtzio barruan sartzeko aukera
         * ere(step into). Horrela bariable ezberdinen balioa prorgraman zehar
         * nola eraldatzen den ikusi dezakegu, modu honetan gure programan arazoak
         * aurkitzeko askoze ere errazagoa da run normal batekin egitea
         * baino.
         */

        /*
         * Debugerrarem erabilera: Breakpointa zer azalpen nahi duzun galderan jarri dut
         * ikusteko erantzun bariablearen balioa 0 dela eta
         * beste breakpointa ifaren aurretik horrela erantzun bariablearen balioa nola
         * aldatzen den ikus dezakezu, scanerrak ondo funtzionatzen
         * duela konprobatzeko
         */
        /*Birfaktorizazioa: imprimatuAzalpena funtzioa sortu dut testua inprimatu behar denean errepikapenak saihesteko:linea 67 71 77 eta 80 */
        /*
         * Softwarearen garapena eta eskakizun operazionalen eta programa informatikoen
         * azalpena
         */
        Scanner scanner = new Scanner(System.in);
        /*
         * "Softwarearen garapena prozesu bat da, non software aplikazioak edo sistema informatikoak diseinatu,\n"
         * +
         * "garatu, probatu eta mantentzen diren. Prozesu honek hainbat fase ditu, hala nola analisia,\n"
         * +
         * "diseinua, garapena, probak, dokumentazioa, inplementazioa eta mantentzea. Softwarearen garapena modu eraginkorrean kudeatzeko\n"
         * +
         * "metodologia desberdinak erabiltzen dira, hala nola Agile, Scrum edo Waterfall.\n\n"
         * +
         * "Eskakizun operazionalak softwarearen garapenean funtsezkoak dira. Eskakizun hauek\n"
         * +
         * "bezeroaren beharrak eta nahiak zehazten dituzte, eta garapen taldeari gida ematen diote\n"
         * +
         * "softwarea nola diseinatu eta garatu behar den. Eskakizun operazionaletan bi mota daude:\n"
         * +
         */
        int erantzuna = 0;
        String programainformatikoazalpena = (/* Programa informatikoaren azalpena */
        "Programa informatikoa, bestalde, software aplikazio edo sistemaren kodea da, garapen prozesuaren\n" +
                "amaieran sortzen dena. Programa informatikoa eskakizun operazionaletan zehaztutako beharrak\n" +
                "betetzeko diseinatzen eta idazten da. Garapen taldeak programazio lengoaia desberdinak erabil ditzake\n"
                +
                "programa informatikoa sortzeko, hala nola Java, Python edo C++, proiektuaren eskakizunen arabera.");
        String eskakizunenazalpena = (
        /* Eskakizun funtzionalak eta ez funtzionalen azalpena */
        "Eskakizun funtzionalak eta ez funtzionalak:\n" +
                " - Eskakizun funtzionalak bezeroak ikusi eta erabili ditzakenak dira, adibidez orrialdea dinamikoa izatea,\n"
                +
                "   botoiek funtzionamendu ezberdinak edukitzea...\n" +
                " - Eskakizun ez funtzionalak aldiz hainbat ezaugarri dituzte: segurtasuna, fidagarritasuna, hedagarritasuna,\n"
                +
                "   erabilgarritasuna, eskuragarritasun, eskalagarritasuna eta irisgarritasuna.\n\n");
        String aukeraokerra = "Aukera ez da zuzena";
        String galdera = "Zer nahiago duzu azaltzea eskakizun funtzionalak eta ez funtzionalak (1) edo programa informatikoa (2)?";
        /* Programaren hasierako galdera */
        imprimatuAzalpena(galdera);
        erantzuna = scanner.nextInt();
        /* Erantzuna baliozkoa ez bada mezua inprimatu */
        if (erantzuna < 1 || erantzuna > 2) {
            imprimatuAzalpena(aukeraokerra);
            /* Switch case erabiliz aukeratu nahi den azalpenerako */

        }
        switch (erantzuna) {
            case 1:
                imprimatuAzalpena(eskakizunenazalpena);
                break;
            case 2:
                imprimatuAzalpena(programainformatikoazalpena);
                break;

        }
        scanner.close();
    }

    public static void imprimatuAzalpena(String text) {
        System.out.println(text);

    }

}