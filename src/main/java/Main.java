import model.Question;

import java.util.*;

public class Main {

    List<Question> kerdesekList;
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
       new Main().Kerdesek();
    }

    private void Kerdesek() {
        kerdesekList = new ArrayList<>();
        kerdesek_tarhaza();
        Collections.shuffle(kerdesekList);
        kerdesekekFeltevese();
    }

    private void kerdesekekFeltevese() {
        int szamlalo = 0;
        for (Question question : kerdesekList) {
            System.out.println(question.getQuesiton());
            System.out.println(question.getA());
            System.out.println(question.getB());
            System.out.println(question.getC());
            System.out.println(question.getD());
            char valasz = sc.nextLine().charAt(0);
            if(valasz == question.getCorrect()){
                System.out.println("Helyes valasz! :)");
                szamlalo++;
            } else {
                System.out.println("Helytelen valasz! :(");
                System.out.printf("Helyes lett volna: %c\n",question.getCorrect());
            }
        }
        System.out.printf("Eredemenyed: %d/%d\n",szamlalo, kerdesekList.size());
    }

    private void kerdesek_tarhaza() {
        kerdesekList.add(new Question(
                "A dörzselektromossággal …",
                "A) elektromos töltések generálhatók",
                "B) mágneses töltések generálhatók",
                "C) csak negatív mágneses töltések generálhatók",
                "D) csak pozitív elektromos töltések generálhatók",
                'a'
        ));

        kerdesekList.add(new Question(
                "A kondenzátorban tárolt töltés (Q) hogyan függ a (C) és (U) értékektől?",
                "A) fordított arányban mindkettőtől",
                "B) egyenes arányban mindkettőtől",
                "C) fordított arányban (C) és egyenes arányban (U)",
                "D) fordított arányban (U) és egyenes arányban (C)",
                'b'
        ));
        kerdesekList.add(new Question(
                "1. Két töltés között akkor van taszítás, ha Q1 és Q2 töltések:",
                "A) Q1 > 0 | Q2 > 0",
                "B) Q1 > 0 | Q2 < 0",
                "C) Q1 = 0 | Q2 = 0",
                "D) Q1 = 1 | Q2 = 0",
                'a'
        ));

        kerdesekList.add(new Question(
                "2. A kondenzátor töltéstároló képessége egyenesen arányos ...",
                "A) a fegyverzetek felületével.",
                "B) a fegyverzetek távolságával.",
                "C) az abszolút dielektromos állandóval.",
                "D) a fegyverzetek távolságának négyzetével.",
                'a'
        ));

        kerdesekList.add(new Question(
                "3. A mágneses fluxus értéke ...",
                "A) az indukciótól és a keresztmetszettől lineárisan függ",
                "B) az indukciótól lineárisan, a keresztmetszettől reciprokosan függ",
                "C) az indukciótól reciprokosan, a keresztmetszettől lineárisan függ",
                "D) az indukciótól és a keresztmetszettől is reciprokosan függ",
                'a'
        ));

        kerdesekList.add(new Question(
                "4. A Lorenz-erő nagysága a vezetők...",
                "A) távolságtól független.",
                "B) közötti távolsággal arányos.",
                "C) távolságának növekedésével csökken",
                "D) hosszától független.",
                'a'
        ));

        kerdesekList.add(new Question(
                "5. Egy vezető ellenállása...",
                "A) a hosszától is függ.",
                "B) a keresztmetszetétől is függ.",
                "C) az anyagától is függ.",
                "D) mindhárom fenti állítás igaz.",
                'd'
        ));

        kerdesekList.add(new Question(
                "1. Két töltés között akkor van vonzás, ha Q1 és Q2 töltések:",
                "a) Q1 > 0 | Q2 > 0",
                "b) Q1 > 0 | Q2 < 0",
                "c) Q1 = 0 | Q2 = 0",
                "d) Q1 = 1 | Q2 = 0",
                'b'
        ));

        kerdesekList.add(new Question(
                "2. Minél kisebb a töltésszám, fix munka mennyiség esetében, a feszültség ...",
                "a) független a munkától.",
                "b) független a töltésmennyiségtől.",
                "c) annál kisebb.",
                "d) annál nagyobb.",
                'd'
        ));

        kerdesekList.add(new Question(
                "3. A relatív dielektromos állandó kifejezi ...",
                "a) az adott anyag vashoz képesti dielektromos állandóját.",
                "b) az adott anyag levegőhöz képesti dielektromos állandóját.",
                "c) az adott anyag vákuumhoz képesti dielektromos állandóját.",
                "d) az adott anyag rézhez képesti dielektromos állandóját.",
                'c'
        ));

        kerdesekList.add(new Question(
                "4. Melyik példa számít nagy villamos rendszernek?",
                "a) Villogó reklámáramkör.",
                "b) RFID-kulcs.",
                "c) Kvarcóra.",
                "d) Országos nagyfeszültségű hálózat.",
                'd'
        ));

        kerdesekList.add(new Question(
                "5. Egy tekercsben indukált feszültség az áram ...",
                "a) értékével arányos.",
                "b) változásának mértékével fordítottan arányos.",
                "c) változásának mértékével arányos.",
                "d) változásának mértékével fordítottan arányos.",
                'c'
        ));

        kerdesekList.add(new Question(
                "6. A relatív mágneses permeabilitás a mágneses anyag ...",
                "a) vízhez képesti mágneses sűrítő képességét mutatja.",
                "b) vákuumhoz képesti mágneses sűrítő képességét mutatja.",
                "c) levegőhöz képesti mágneses sűrítő képességét mutatja.",
                "d) vashoz képesti mágneses sűrítő képességét mutatja.",
                'b'
        ));

        kerdesekList.add(new Question(
                "7. A Lorenz-erő nagysága a ...",
                "a) mágneses indukciótól független.",
                "b) mágneses indukciótól függ.",
                "c) a vezetők hosszától független.",
                "d) mágneses anyag paramétertől független.",
                'b'
        ));

        kerdesekList.add(new Question(
                "8. Adott töltésmennyiség esetén, az áramot növelve az átáramlási idő ...",
                "a) csökken.",
                "b) növekszik.",
                "c) nem változik.",
                "d) négyzetesen csökken.",
                'a'
        ));

        kerdesekList.add(new Question(
                "9. Kirchoff I-es törvénye ...",
                "a) a csomóponti törvény.",
                "b) a hurok törvény.",
                "c) a QCU törvény.",
                "d) a csomópont feszültségét határozza meg.",
                'a'
        ));

        kerdesekList.add(new Question(
                "10. Egy ellenálláson hővé alakuló teljesítmény az ellenállásra kapcsolt feszültség növelésével ...",
                "a) négyzetesen nő.",
                "b) négyzetesen csökken.",
                "c) arányosan nő.",
                "d) arányosan csökken.",
                'a'
        ));

        kerdesekList.add(new Question(
                "11. Az akkumulátorba töltött energia ...",
                "a) teljes egészében visszanyerhető.",
                "b) csak részben nyerhető vissza.",
                "c) többszörösen visszanyerhető.",
                "d) egyáltalán nem nyerhető vissza.",
                'b'
        ));

        kerdesekList.add(new Question(
                "12. Egy vezető ellenállása ...",
                "a) a hosszától független.",
                "b) a keresztmetszetétől független",
                "c) anyagától független.",
                "d) mindhárom fenti állítás hamis",
                'd'
        ));

        kerdesekList.add(new Question(
                "13. ÁRAMOSZTÓ: Két párhuzamosan kapcsolt R; R1 = 20kΩ, R2 = 10kΩ, Ibe = 30mA, az egyes R-eken folyó áram...",
                "a) IR1 = 20mA | IR2 = 10mA",
                "b) IR1 = 10mA | IR2 = 20mA",
                "c) IR1 = 30mA | IR2 = 30mA",
                "d) IR1 = 20mA | IR2 = 20mA",
                'b'
        ));

        kerdesekList.add(new Question(
                "14. FESZOSZTÓ: Két sorba kapcsolt R; R1 = 5kΩ, R2 = 5kΩ, Ube = 10V , az egyes R-eken eső feszültség...",
                "a) UR1 = 2.5V | UR2 = 5V",
                "b) UR1 = 5V | UR2 = 2.5V",
                "c) UR1 = 5V | UR2 = 5V",
                "d) UR1 = 2.5V | UR2 = 2.5V",
                'c'
        ));

        kerdesekList.add(new Question(
                "15. Sorba kapcsolt ellenállások eredője ...",
                "a) az egyes ellenállások értékének összegének reciproka.",
                "b) az egyes ellenállások értékének összege.",
                "c) az egyes ellenállások vezetőképességének összegének reciproka.",
                "d) az egyes ellenállások vezetőképességének összege.",
                'b'
        ));

        kerdesekList.add(new Question(
                "16. A potenciométer alkalmazása például:",
                "a) fokozatos szabályzás (pl. fényerő) állítása.",
                "b) kétállású kapcsoló alkalmazás.",
                "c) háromállású kapcsoló alkalmazás.",
                "d) multiméter helyett méréstechnikában.",
                'a'
        ));

        kerdesekList.add(new Question(
                "17. Szinuszosan változó áram esetén mikor lesz az egy irányban elfolyó össztöltés összege zérus?",
                "a) Egy félperiódus alatt.",
                "b) Két periódus alatt.",
                "c) Egy periódus alatt.",
                "d) Négy periódus alatt.",
                'c'
        ));

        kerdesekList.add(new Question(
                "18. Mit jelöl az XC egy váltakozó áramú körben?",
                "a) Induktív reaktancia.",
                "b) Kapacitív reaktancia.",
                "c) Impedancia.",
                "d) Meddőteljesítmény.",
                'b'
        ));

        kerdesekList.add(new Question(
                "19. Egy szinuszos jel frekvenciája ...",
                "a) a jel amplitúdójának reciproka.",
                "b) a jel csúcstól csúcsig értékének reciproka.",
                "c) a jel körfrekvenciájának reciproka.",
                "d) a jel periódusidejének reciproka.",
                'd'
        ));

        kerdesekList.add(new Question(
                "20. Mit jelent a Root Mean Square kifejezés (RMS) váltakozó feszültség esetén?",
                "a) Amplitúdó.",
                "b) Négyzetes középérték (effektív érték).",
                "c) Csúcstól-csúcsig érték.",
                "d) Egyenáramú középérték.",
                'b'
        ));

        kerdesekList.add(new Question(
                "21. A rézvezeték, mint váltakozó jelek átviteli módszere...",
                "a) ... ideális átviteli közeg.",
                "b) ... ideális átviteli közeg anyagi függésekkel (pl. hőfüggés, dimenziók).",
                "c) ... nem ideális átviteli közeg.",
                "d) ... nem rendelkezik vágási frekvenciákkal.",
                'c'
        ));

        kerdesekList.add(new Question(
                "22. A lefutási idő definíció szerint a jel lefutó élénél a jel ...",
                "a) 66 és 33 százaléka közötti idő.",
                "b) 100 és 50 százaléka közötti idő.",
                "c) 90 és 10 százaléka közötti idő.",
                "d) 50 és 0 százaléka közötti idő.",
                'c'
        ));

        kerdesekList.add(new Question(
                "23. Hirtelen feszültség változás esetén (tranziens) az ellenállás ...",
                "a) szakadásként viselkedik.",
                "b) ellenállásként viselkedik.",
                "c) rövidzárként viselkedik.",
                "d) kondenzátorként viselkedik.",
                'b'
        ));

        kerdesekList.add(new Question(
                "24. Egy R-C tag időállandója ...",
                "a) az ellenállástól egyenes, a kondenzátortól fordított arányban függ.",
                "b) az ellenállástól fordított, a kondenzátortól egyenes arányban függ.",
                "c) az ellenállástól és a kondenzátortól is egyenes arányban függ.",
                "d) az ellenállástól és a kondenzátortól is fordított arányban függ.",
                'c'
        ));


        kerdesekList.add(new Question(
                "6. Az akkumulátorba töltött energia ... (egy töltés/kisütés ciklusban)",
                "A) teljes egészében visszanyerhető.",
                "B) csak részben nyerhető vissza.",
                "C) többszörösen visszanyerhető.",
                "D) egyáltalán nem nyerhető vissza.",
                'b'
        ));

        kerdesekList.add(new Question(
                "7. A Norton-helyettesítő kép...",
                "A) egy feszültség forrás és egy vele párhuzamos belső ellenállást tartalmaz",
                "B) egy feszültség forrás és egy vele sorosan kapcsolt belső ellenállást tartalmaz",
                "C) egy áram forrás és egy vele párhuzamos belső ellenállást tartalmaz",
                "D) egy áram forrás és egy vele sorosan kapcsolt belső ellenállást tartalmaz",
                'c'
        ));

        kerdesekList.add(new Question(
                "8. ÁRAMOSZTÓ: Két párhuzamosan kapcsolt R; R1=5kOhm, R2=5kOhm, Ibe = 10mA, az egyes R-eken folyó áram...",
                "A) IR1 = 10mA | IR2 = 10mA",
                "B) IR1 = 10mA | IR2 = 20mA",
                "C) IR1 = 20mA | IR2 = 10mA",
                "D) IR1 = 5mA | IR2 = 5mA",
                'd'
        ));

        kerdesekList.add(new Question(
                "9. Egy szinuszos jel csúcsértéke a jel effektív értékének ...",
                "A) gyök kettő szerese.",
                "B) gyök ketted.",
                "C) gyök három szorosa.",
                "D) gyök harmada.",
                'a'
        ));

        kerdesekList.add(new Question(
                "10. Szinuszos gerjesztés esetén az ellenálláson átfolyó áram az ellenálláson levő feszültséghez képest...",
                "A) 90 fokot késik.",
                "B) 90 fokot siet.",
                "C) fázisban van.",
                "D) ellenfázisban van.",
                'c'
        ));

        kerdesekList.add(new Question(
                "11. Hirtelen feszültség változás esetén (tranziens) a kondenzátor ...",
                "A) szakadásként viselkedik.",
                "B) ellenállásként viselkedik.",
                "C) rövidzárként viselkedik.",
                "D) tekercsként viselkedik.",
                'c'
        ));

        kerdesekList.add(new Question(
                "12. Időben állandó (pl DC.) gerjesztés esetén a kondenzátor...",
                "A) szakadásként viselkedik.",
                "B) ellenállásként viselkedik.",
                "C) rövidzárként viselkedik.",
                "D) tekercsként viselkedik.",
                'a'
        ));

        kerdesekList.add(new Question(
                "13. Melyik diódát használjuk első sorban feszültségstabilizálásra?",
                "A) Zener-dióda.",
                "B) Foto-dióda.",
                "C) LED.",
                "D) Alagút-dióda.",
                'a'
        ));

        kerdesekList.add(new Question(
                "14. Hogyan nevezzük, amikor a dióda katódja az anódhoz képest pozitívabb?",
                "A) Nyitóirányú előfeszítés.",
                "B) Kikapcsolt állapot!",
                "C) Záróirányú előfeszítés.",
                "D) Potenciálgát növekedése.",
                'c'
        ));

        kerdesekList.add(new Question(
                "15. Hány félvezető rétegből áll a bipoláris tranzisztor?",
                "A) 1",
                "B) 2",
                "C) 3",
                "D) 4",
                'c'
        ));

        kerdesekList.add(new Question(
                "16. A FET-ekre jellemző:",
                "A) inkább áramerősítésre alkalmazzuk.",
                "B) inkább feszültségerősítésre alkalmazzuk.",
                "C) inkább kapcsolóüzemben használjuk.",
                "D) Egyáltalán nem használjuk kapcsolóüzemben.",
                'c'
        ));

        kerdesekList.add(new Question(
                "17. Mekkora lehet jellemzően egy Darlington-kapcsolás áramerősítési tényezője nagyságrendileg?",
                "A) 10",
                "B) 100",
                "C) 1000",
                "D) 10000",
                'c'
        ));

        kerdesekList.add(new Question(
                "18. Melyik tranzisztor típust szeretik alkalmazni a digitális kapukhoz inkább?",
                "A) FET",
                "B) BJT",
                "C) Egyiket sem.",
                "D) Mindkettőt.",
                'a'
        ));

        kerdesekList.add(new Question(
                "19. Műveleti erősítővel készítünk komparátort, milyen kimeneti eset lehetséges?",
                "A) Ube+ > Ube- → Uki = -Ut",
                "B) Ube+ < Ube- → Uki = -Ut",
                "C) Ube+ < Ube- → Uki = +Ut",
                "D) Egyik eset sem lehetséges.",
                'b'
        ));

        kerdesekList.add(new Question(
                "20. A visszacsatolt műveleti erősítő esetében az erősítés értéke:",
                "A) A visszacsatoló hálózat paramétereitől nem függ.",
                "B) A visszacsatoló hálózat paramétereitől függ.",
                "C) A tápfeszültségtől nem függ.",
                "D) Csak a műveleti erősítő belső paramétereitől függ.",
                'b'
        ));

        kerdesekList.add(new Question(
                "21. Melyik állítás igaz a statikus RAM (SRAM) cellára?",
                "A) A bipoláris tranzisztoros változata statikus logikai állapot esetén is mindig fogyaszt.",
                "B) CMOS változata statikus logikai állapot esetén nem fogyaszt.",
                "C) Mindkét állítás igaz.",
                "D) Pont fordítva igaz: statikus logikai állapot esetén a CMOS SRAM mindig fogyaszt,a bipoláris SRAM nem.",
                'c'
        ));

        kerdesekList.add(new Question(
                "22. Két dióda és egy ellenállás segítségével felépíthető...",
                "A) bármelyik logikai kapu.",
                "B) a NAND kapu és a VAGY kapu.",
                "C) a NAND kapu és a VAGY kapu.",
                "D) az ÉS kapu és a VAGY kapu.",
                'd'
        ));

        kerdesekList.add(new Question(
                "23. Elektronikában digitális jeleken...",
                "A) két állapotú (van jel vagy nincs jel) rendszert értünk.",
                "B) egyállapotú rendszert értünk.",
                "C) négyszöghullámokat értünk.",
                "D) négy állapotú rendszert értünk.",
                'a'
        ));

        kerdesekList.add(new Question(
                "24. A Weibull eloszlású hibaráta függvény:",
                "A) exponenciális alakú.",
                "B) harang alakú.",
                "C) kád alakú.",
                "D) négyzetes alakú.",
                'c'
        ));

        kerdesekList.add(new Question(
                "25. A sorosan, redundanciamentesen rendszerezett rendszer megbízhatósági jellemzői:",
                "A) Ha egy elem leáll, az összes többi elem is leáll.",
                "B) Ha egy elem leáll, akkor a tartalékot be kell kapcsolni.",
                "C) Ha egy elem leáll, azonnal átveszi a helyét egy másik.",
                "D) Az elemek nem fogyasztanak folyamatosan .",
                'a'
        ));

        kerdesekList.add(new Question(
                "26. Mit jelent a chipeknél a \"second level interconnect\"?",
                "A) A chip tartó és a nyák hordozó közötti összeköttetést.",
                "B) A chip tartó és chip közötti összeköttetést.",
                "C) A chip tok és a hordozó közötti összeköttetést.",
                "D) A hordozó és a forraszkötések közötti összeköttetést.",
                'a'
        ));

        kerdesekList.add(new Question(
                "27. Általánosságban hány kivezetése lehet nagyságrendileg egy BGA tokozású alkatrészek? (Legfeljebb)",
                "A) 1.5",
                "B) 10.20",
                "C) 100.200",
                "D) 1000.2000",
                'd'
        ));

        kerdesekList.add(new Question(
                "28. A szenzorok optikai jele továbbításánál a fénytranszmisszió a legelemibb módon felfogható úgy, mint...",
                "A) 100%-os frekvenciamoduláció.",
                "B) 100%-os amplitúdómoduláció.",
                "C) 100%-os pulzusszélesség moduláció.",
                "D) 100%-os pulzus-amplitúdómoduláció.",
                'b'
        ));

        kerdesekList.add(new Question(
                "29. Mozgó rugókra illesztett fésűfogakat mikromechanikus szenzor rendszerekben milyen módszerrel lehet létrehozni?",
                "A) Tömbi mikromechanikával.",
                "B) Felületi mikromechanikával.",
                "C) Árok/membrán technológiával.",
                "D) Konzolra függesztett mozgó tömeg technológiával.",
                'b'
        ));

        kerdesekList.add(new Question(
                "30. A giroszkóp és a gyorsulásérzékelő szenzorfúziójánál melyik érzékelési tartományon melyik szenzor jelét alkalmazza a fúziós algoritmus?",
                "A) A gyorsulásérzékelőt a döntés/forgatás/innomozgatáshoz, a giroszkópot a hirtelen mozgások követéséhez alkalmazza.",
                "B) A gyorsulásérzékelőt a döntés/forgatáshoz, a giroszkópot a további finom mozgások követéséhez alkalmazza.",
                "C) A giroszkópot a döntés/forgatás/innomozgatáshoz, a gyorsulásérzékelőt a hirtelen mozgások követéséhez alkalmazza.",
                "D) A giroszkópot az ütések, hirtelen mozdulatok követésére, a gyorsulásérzékelőt csak a finommozgatáshoz alkalmazza.",
                'b'
        ));

        kerdesekList.add(new Question(
                "A mágneses tér nagysága …",
                "A) a mágnes gerjesztésétől független",
                "B) a távolsággal fordítottan arányos",
                "C) a tekercs menetszámától független",
                "D) a tekercs menetszámának növekedésével csökken",
                'b'
        ));

        kerdesekList.add(new Question(
                "Egy tekercsben indukált feszültség az áram …",
                "A) értékével arányos",
                "B) változásának mértékével fordítottan arányos",
                "C) változásának mértékével arányos",
                "D) változásának mértékével fordítottan arányos",
                'c'
        ));

        kerdesekList.add(new Question(
                "Az akkumulátor …",
                "A) csak tölthető",
                "B) csak kisüthető",
                "C) tölthető és kisüthető",
                "D) nem tölthető és nem kisüthető",
                'c'
        ));

        kerdesekList.add(new Question(
                "Egy vezető ellenállása …",
                "A) anyagi tulajdonságoktól független",
                "B) a vezetőn átfolyó áramtól függ",
                "C) a vezetőre kapcsolt feszültségtől függ",
                "D) anyagi tulajdonságoktól (pl. hossz, keresztmetszet) függ",
                'd'
        ));

        kerdesekList.add(new Question(
                "Valós áramgenerátor kimeneti maximális árama …",
                "A) 0",
                "B) végtelen",
                "C) a rövidzárási áram",
                "D) az üresjárási feszültségtől függ",
                'c'
        ));

        kerdesekList.add(new Question(
                "A Thevenin–Norton átalakítás során a belső ellenállás értéke …",
                "A) a feszültségtől függ",
                "B) az áramtól függ",
                "C) a teljesítménytől függ",
                "D) nem változik",
                'd'
        ));

        kerdesekList.add(new Question(
                "Egy RC aluláteresztő szűrő törésponti frekvenciája …",
                "A) a kapacitástól és veszteségétől függ",
                "B) az induktivitástól és veszteségétől függ",
                "C) az ellenállás és a kapacitás szorzatától függ",
                "D) az ellenállás és a kapacitás arányától függ",
                'c'
        ));

        kerdesekList.add(new Question(
                "Mekkora a szinuszjelek fáziseltolása háromfázisú rendszerben?",
                "A) 60°",
                "B) 30°",
                "C) 120°",
                "D) 180°",
                'c'
        ));

        kerdesekList.add(new Question(
                "Az ideális négyszögjelnek …",
                "A) ideálisan lapos a tranziense",
                "B) kellően lapos a tranziense",
                "C) végtelen meredek a jelváltása",
                "D) végtelen ideig tart a jelváltása",
                'c'
        ));

        kerdesekList.add(new Question(
                "A reteszelés, mint váltakozó jelek átviteli módszere …",
                "A) végtelen sávszélességet kínál",
                "B) van szórt hatása, de végtelen meredekségű jelekkel lehet átvinni",
                "C) nincs szórt hatása és végtelen meredekségű jeleket lehet átvinni",
                "D) van szórt hatása és nem lehet végtelen meredekségű jeleket átvinni",
                'd'
        ));

        kerdesekList.add(new Question(
                "Az alábbiak közül melyik dióda esetén használható hatékonyan a záróirány?",
                "A) LED",
                "B) fotodióda",
                "C) Zener-dióda",
                "D) Schottky-dióda",
                'b'
        ));

        kerdesekList.add(new Question(
                "Melyik diódát használjuk elsősorban feszültségstabilizálásra?",
                "A) Zener-dióda",
                "B) fotodióda",
                "C) LED",
                "D) alagút-dióda",
                'a'
        ));

        kerdesekList.add(new Question(
                "Hogyan nevezzük a bipoláris tranzisztor közrefogott, belső rétegét?",
                "A) kollektor",
                "B) bázis",
                "C) emitter",
                "D) gate",
                'b'
        ));
        kerdesekList.add(new Question(
                "A FET-ekre jellemző:",
                "A) inkább áramerősítésre alkalmazzuk",
                "B) inkább feszültségerősítésre alkalmazzuk",
                "C) inkább kapcsolóüzemben használjuk",
                "D) egyáltalán nem használjuk kapcsolóüzemben",
                'b'
        ));

        kerdesekList.add(new Question(
                "A térvezérlésű tranzisztorra jellemző:",
                "A) bemeneti ellenállása közel nulla",
                "B) aszimmetrikus eszköz",
                "C) unipoláris eszköz",
                "D) bemeneti vezérlésénél nem elhanyagolható a teljesítmény",
                'c'
        ));

        kerdesekList.add(new Question(
                "A bipoláris tranzisztor bemeneti logikai szintjei TTL (5V) tápfeszültség esetén:",
                "A) Ulow = 0V | Uhigh = Ut",
                "B) Ulow = 1V | Uhigh = 2,4V",
                "C) Ulow = 2V | Uhigh = 4V",
                "D) Ulow = 0V | Uhigh = 2,4V",
                'b'
        ));

        kerdesekList.add(new Question(
                "Műveleti erősítővel készítünk komparátort, milyen kimeneti eset lehetséges?",
                "A) Ube+ > Ube− → Uki = −Ut",
                "B) Ube+ < Ube− → Uki = −Ut",
                "C) Ube+ < Ube− → Uki = +Ut",
                "D) egyik eset sem lehetséges",
                'b'
        ));

        kerdesekList.add(new Question(
                "Neminvertáló alapkapcsolás esetében: Rv (visszacsatoló) = 200kΩ | R1 = 5kΩ",
                "A) Erősítés (A) = 6",
                "B) Erősítés (A) = 5",
                "C) Erősítés (A) = 41",
                "D) Erősítés (A) = 0,025",
                'c'
        ));

        kerdesekList.add(new Question(
                "Elektronikában digitális jeleken …",
                "A) két állapotú (van jel vagy nincs jel) rendszert értünk",
                "B) egyállapotú rendszert értünk",
                "C) négyszögjeleket értünk",
                "D) négy állapotú rendszert értünk",
                'a'
        ));

        kerdesekList.add(new Question(
                "Egy két bemenetű XOR kapu kimenete akkor igaz, ha a bemenetei közül …",
                "A) legalább az egyik hamis",
                "B) mindkettő igaz",
                "C) különbözőek",
                "D) legalább az egyik igaz",
                'c'
        ));

        kerdesekList.add(new Question(
                "Kizárólag CMOS tranzisztorok segítségével felépíthető …",
                "A) kizárólag az ÉS kapu és a VAGY kapu",
                "B) kizárólag a NAND és a XOR kapu",
                "C) bármelyik logikai kapu",
                "D) kizárólag az inverter",
                'c'
        ));

        kerdesekList.add(new Question(
                "A melegtartalékolt párhuzamos rendszer megbízhatósági jellemzői:",
                "A) ha egy elem leáll, az összes többi elem is leáll",
                "B) ha egy elem leáll, akkor a tartalékot be kell kapcsolni",
                "C) ha egy elem leáll, azonnal átveszi a helyét egy másik",
                "D) az elemek nem fogyasztanak folyamatosan",
                'c'
        ));

        kerdesekList.add(new Question(
                "Mi az általános munkafolyamata az áramkörtervezésnek?",
                "A) gyártófile generálás → szimuláció → layout → szimuláció → szemantikus terv",
                "B) szemantikus terv → layout → gyártófile generálás → szimuláció",
                "C) szemantikus terv → szimuláció → layout → szimuláció → gyártófile generálás",
                "D) szimuláció → szemantikus terv → layout → gyártófile generálás",
                'c'
        ));

        kerdesekList.add(new Question(
                "Általánosságban hány kivezetése lehet nagyságrendileg egy BGA tokos alkatrésznek?",
                "A) 1–5",
                "B) 10–20",
                "C) 100–200",
                "D) 1000–2000",
                'd'
        ));

        kerdesekList.add(new Question(
                "Körülbelül mekkora a csúcshőmérséklete egy jellemző ólommentes forrasztásnak?",
                "A) 180 °C",
                "B) 210 °C",
                "C) 220 °C",
                "D) 250 °C",
                'b'
        ));

        kerdesekList.add(new Question(
                "A szenzoros jelátviteli módszernél melyik kommunikációt jellemzi a „szimultán” kifejezés?",
                "A) simplex",
                "B) fél-duplex",
                "C) duplex",
                "D) egyik sem",
                'c'
        ));

        kerdesekList.add(new Question(
                "Mozgó rugókra illesztett fésűfogakat mikromechanikus szenzor rendszerekben milyen módszerrel lehet létrehozni?",
                "A) tömbi mikromechanikával",
                "B) felületi mikromechanikával",
                "C) árok/membrán technológiával",
                "D) konzolra függesztett mozgó tömeg technológiával",
                'b'
        ));

        kerdesekList.add(new Question(
                "Hány tengelye van egy általános, térbeli felhasználói interfészt alkalmazó eszköznek, ha a fúziós elven működik (giroszkóp + gyorsulás)?",
                "A) 2",
                "B) 3",
                "C) 4",
                "D) 6",
                'd'
        ));
    }
}
