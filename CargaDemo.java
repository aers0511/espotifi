package com.bda;

import com.bda.config.MongoConfig;
import com.bda.domain.*;
import com.bda.enums.TipoArtista;
import com.bda.service.InsercionMasivaService;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;
import java.util.*;
import java.io.*;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.*;
import java.text.Normalizer;
import javax.imageio.ImageIO;

public final class CargaDemo {
    private static final Path CARPETA = Path.of(System.getProperty("user.home"), ".spotifi", "catalogo-real");
    private static final String AGENTE = "SpotifiProyectoEscolar/1.0 (uso educativo local; "
            + System.getenv().getOrDefault("ESPOTIFI_CONTACTO", "https://musicbrainz.org/") + ")";
    private static final HttpClient HTTP = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(8)).followRedirects(HttpClient.Redirect.NORMAL).build();
    private static final List<String> FUENTES = new ArrayList<>();
    private static long ultimaPeticion;
    private static boolean sinRed;
    private static int fallosRed, albumesEnriquecidos, fotos, portadas;
    private CargaDemo() {}

    private static final String DATOS = """
S|Bruno Mars|Pop|Bruno Mars
A|Doo-Wops & Hooligans|2010-10-04|1~Grenade~3:42|2~Just the Way You Are~3:40|3~Our First Time~4:03
A|24K Magic|2016-11-18|1~24K Magic~3:46|2~Chunky~3:06|3~Perm~3:30
S|Adele|Pop|Adele
A|21|2011-01-24|1~Rolling in the Deep~3:48|2~Rumour Has It~3:43|3~Turning Tables~4:10
A|25|2015-11-20|1~Hello~4:55|2~Send My Love (To Your New Lover)~3:43|3~I Miss You~5:48
S|Michael Jackson|Pop|Michael Jackson
A|Thriller|1982-11-30|1~Wanna Be Startin' Somethin'~6:02|2~Baby Be Mine~4:20|3~The Girl Is Mine~3:42
A|Bad|1987-08-31|1~Bad~4:07|2~The Way You Make Me Feel~4:58|3~Speed Demon~4:01
S|Taylor Swift|Pop|Taylor Swift
A|1989|2014-10-27|1~Welcome to New York~3:32|2~Blank Space~3:51|3~Style~3:51
A|Red|2012-10-22|1~State of Grace~4:55|2~Red~3:43|3~Treacherous~4:02
S|Billie Eilish|Pop|Billie Eilish
A|When We All Fall Asleep, Where Do We Go?|2019-03-29|2~bad guy~3:14|3~xanny~4:04|4~you should see me in a crown~3:00
A|Happier Than Ever|2021-07-30|1~Getting Older~4:04|2~I Didn't Change My Number~2:38|3~Billie Bossa Nova~3:16
S|Rihanna|R&B|Rihanna
A|Good Girl Gone Bad|2007-05-31|1~Umbrella~4:36|2~Push Up on Me~3:15|3~Don't Stop the Music~4:27
A|Loud|2010-11-12|1~S&M~4:03|2~What's My Name?~4:23|3~Cheers (Drink to That)~4:22
S|The Weeknd|R&B|The Weeknd
A|Starboy|2016-11-25|1~Starboy~3:50|2~Party Monster~4:09|3~False Alarm~3:40
A|After Hours|2020-03-20|1~Alone Again~4:10|2~Too Late~3:59|3~Hardest to Love~3:31
S|Shakira|Pop latino|Shakira
A|Laundry Service|2001-11-13|1~Objection (Tango)~3:42|2~Underneath Your Clothes~3:45|3~Whenever, Wherever~3:16
A|Fijación oral, vol. 1|2005-06-03|1~En tus pupilas~4:24|2~La pared~3:20|3~La tortura~3:32
S|Beyoncé|R&B|Beyoncé
A|Dangerously in Love|2003-06-20|1~Crazy in Love~3:56|2~Naughty Girl~3:28|3~Baby Boy~4:04
A|Lemonade|2016-04-23|1~Pray You Catch Me~3:16|2~Hold Up~3:41|3~Don't Hurt Yourself~3:53
B|Queen|Rock|Queen (band)
M|Brian Harold May|Brian May|Guitarra|1970|
M|Roger Meddows Taylor|Roger Taylor|Batería|1970|
M|Farrokh Bulsara|Freddie Mercury|Voz|1970|1991-11-24
M|John Richard Deacon|John Deacon|Bajo|1971|1997
A|A Night at the Opera|1975-11-21|1~Death on Two Legs (Dedicated to...)~3:43|2~Lazing on a Sunday Afternoon~1:07|3~I'm in Love with My Car~3:05
A|News of the World|1977-10-28|1~We Will Rock You~2:02|2~We Are the Champions~2:59|3~Sheer Heart Attack~3:26
B|The Beatles|Rock|The Beatles
M|John Winston Lennon|John Lennon|Voz, guitarra|1960|1969
M|James Paul McCartney|Paul McCartney|Voz, bajo|1960|1970
M|George Harrison||Guitarra|1960|1970
M|Richard Starkey|Ringo Starr|Batería|1962|1970
A|Abbey Road|1969-09-26|1~Come Together~4:19|2~Something~3:02|3~Maxwell's Silver Hammer~3:27
A|Let It Be|1970-05-08|1~Two of Us~3:36|2~Dig a Pony~3:54|3~Across the Universe~3:48
B|Coldplay|Rock alternativo|Coldplay
M|Christopher Anthony John Martin|Chris Martin|Voz|1997|
M|Jonathan Mark Buckland|Jonny Buckland|Guitarra|1997|
M|Guy Rupert Berryman|Guy Berryman|Bajo|1997|
M|William Champion|Will Champion|Batería|1998|
A|Parachutes|2000-07-10|1~Don't Panic~2:17|2~Shiver~5:00|3~Spies~5:18
A|A Rush of Blood to the Head|2002-08-26|1~Politik~5:18|2~In My Place~3:48|3~God Put a Smile upon Your Face~4:57
B|Linkin Park|Rock alternativo|Linkin Park
M|Michael Kenji Shinoda|Mike Shinoda|Voz|1996|
M|Bradford Philip Delson|Brad Delson|Guitarra|1996|
M|Joseph Hahn|Joe Hahn|DJ|1996|
M|Chester Charles Bennington|Chester Bennington|Voz|1999|2017-07-20
M|Robert Gregory Bourdon|Rob Bourdon|Batería|1996|2018
A|Hybrid Theory|2000-10-24|1~Papercut~3:05|2~One Step Closer~2:35|3~With You~3:23
A|Meteora|2003-03-25|2~Don't Stay~3:07|3~Somewhere I Belong~3:34|4~Lying from You~2:55
B|Nirvana|Grunge|Nirvana (band)
M|Kurt Donald Cobain|Kurt Cobain|Voz, guitarra|1987|1994-04-05
M|Krist Anthony Novoselic|Krist Novoselic|Bajo|1987|1994
M|David Eric Grohl|Dave Grohl|Batería|1990|1994
A|Nevermind|1991-09-24|1~Smells Like Teen Spirit~5:01|2~In Bloom~4:15|3~Come as You Are~3:39
A|In Utero|1993-09-21|1~Serve the Servants~3:36|2~Scentless Apprentice~3:48|3~Heart-Shaped Box~4:41
B|Radiohead|Rock alternativo|Radiohead
M|Thomas Edward Yorke|Thom Yorke|Voz|1985|
M|Jonathan Richard Guy Greenwood|Jonny Greenwood|Guitarra|1985|
M|Colin Charles Greenwood|Colin Greenwood|Bajo|1985|
M|Edward John O'Brien|Ed O'Brien|Guitarra|1985|
M|Philip James Selway|Philip Selway|Batería|1985|
A|OK Computer|1997-05-21|1~Airbag~4:44|2~Paranoid Android~6:23|3~Subterranean Homesick Alien~4:27
A|Kid A|2000-10-02|1~Everything in Its Right Place~4:11|2~Kid A~4:44|3~The National Anthem~5:51
B|Metallica|Metal|Metallica
M|James Alan Hetfield|James Hetfield|Voz, guitarra|1981|
M|Lars Ulrich||Batería|1981|
M|Kirk Lee Hammett|Kirk Hammett|Guitarra|1983|
M|Robert Trujillo||Bajo|2003|
M|Clifford Lee Burton|Cliff Burton|Bajo|1982|1986-09-27
A|Ride the Lightning|1984-07-27|1~Fight Fire with Fire~4:45|2~Ride the Lightning~6:36|3~For Whom the Bell Tolls~5:10
A|Master of Puppets|1986-03-03|1~Battery~5:12|2~Master of Puppets~8:35|3~The Thing That Should Not Be~6:36
B|Green Day|Punk rock|Green Day
M|Billie Joe Armstrong||Voz, guitarra|1987|
M|Michael Ryan Pritchard|Mike Dirnt|Bajo|1987|
M|Frank Edwin Wright III|Tré Cool|Batería|1990|
M|John Kiffmeyer|Al Sobrante|Batería|1987|1990
A|Dookie|1994-02-01|1~Burnout~2:07|2~Having a Blast~2:44|3~Chump~2:54
A|American Idiot|2004-09-21|1~American Idiot~2:54|2~Jesus of Suburbia~9:08|3~Holiday~3:52
B|Red Hot Chili Peppers|Funk rock|Red Hot Chili Peppers
M|Anthony Kiedis||Voz|1983|
M|Michael Peter Balzary|Flea|Bajo|1983|
M|Chad Smith||Batería|1988|
M|John Anthony Frusciante|John Frusciante|Guitarra|2019|
M|Josh Adam Klinghoffer|Josh Klinghoffer|Guitarra|2009|2019
A|Californication|1999-06-08|1~Around the World~3:58|2~Parallel Universe~4:30|3~Scar Tissue~3:35
A|By the Way|2002-07-09|1~By the Way~3:37|2~Universally Speaking~4:19|3~This Is the Place~4:17
B|Oasis|Rock|Oasis (band)
M|William John Paul Gallagher|Liam Gallagher|Voz|1991|2009
M|Noel Thomas David Gallagher|Noel Gallagher|Guitarra, voz|1991|2009
M|Paul Benjamin Arthurs|Bonehead|Guitarra|1991|1999
M|William John Paul Gallagher|Liam Gallagher|Voz|2024|
M|Noel Thomas David Gallagher|Noel Gallagher|Guitarra, voz|2024|
A|Definitely Maybe|1994-08-29|1~Rock 'n' Roll Star~5:23|2~Shakermaker~5:08|3~Live Forever~4:36
A|(What's the Story) Morning Glory?|1995-10-02|1~Hello~3:21|2~Roll with It~4:00|3~Wonderwall~4:18
B|U2|Rock|U2
M|Paul David Hewson|Bono|Voz|1976|
M|David Howell Evans|The Edge|Guitarra|1976|
M|Adam Charles Clayton|Adam Clayton|Bajo|1976|
M|Lawrence Joseph Mullen Jr.|Larry Mullen Jr.|Batería|1976|
A|The Joshua Tree|1987-03-09|1~Where the Streets Have No Name~5:37|2~I Still Haven't Found What I'm Looking For~4:38|3~With or Without You~4:56
A|Achtung Baby|1991-11-18|1~Zoo Station~4:36|2~Even Better Than the Real Thing~3:41|3~One~4:36
B|Arctic Monkeys|Indie rock|Arctic Monkeys
M|Alexander David Turner|Alex Turner|Voz, guitarra|2002|
M|Jamie Robert Cook|Jamie Cook|Guitarra|2002|
M|Matthew Helders|Matt Helders|Batería|2002|
M|Nicholas Edward O'Malley|Nick O'Malley|Bajo|2006|
M|Andrew James Nicholson|Andy Nicholson|Bajo|2002|2006
A|Whatever People Say I Am, That's What I'm Not|2006-01-23|1~The View from the Afternoon~3:38|2~I Bet You Look Good on the Dancefloor~2:53|3~Fake Tales of San Francisco~2:57
A|AM|2013-09-09|1~Do I Wanna Know?~4:32|2~R U Mine?~3:21|3~One for the Road~3:26
S|Sabrina Carpenter|Pop|Sabrina Carpenter
A|Short n' Sweet|2024-08-23|1~Taste~2:37|2~Please Please Please~3:06|3~Good Graces~3:05
A|Man's Best Friend|2025-08-29|1~Manchild~3:33|2~Tears~3:08|3~My Man on Willpower~3:28
S|Bad Bunny|Reggaeton|Bad Bunny
A|Un Verano Sin Ti|2022-05-06|1~Moscow Mule~4:05|2~Después de la Playa~3:50|3~Me Porto Bonito~2:58
A|YHLQMDLG|2020-02-29|1~Si Veo a Tu Mamá~2:52|2~La Difícil~2:43|3~Pero Ya No~3:03
S|Kendrick Lamar|Hip hop|Kendrick Lamar
A|good kid, m.A.A.d city|2012-10-22|1~Sherane a.k.a Master Splinter's Daughter~4:33|2~Bitch, Don't Kill My Vibe~5:10|3~Backseat Freestyle~3:32
A|To Pimp a Butterfly|2015-03-15|1~Wesley's Theory~4:47|2~For Free? (Interlude)~2:10|3~King Kunta~3:54
S|Johnny Cash|Country|Johnny Cash
A|At Folsom Prison|1968-05-01|1~Folsom Prison Blues~2:42|2~Dark as the Dungeon~3:00|3~I Still Miss Someone~1:35
A|American IV: The Man Comes Around|2002-11-05|1~The Man Comes Around~4:30|2~Hurt~3:38|3~Give My Love to Rose~3:30
S|Bob Marley|Reggae|Bob Marley
A|Legend|1984-05-08|1~Is This Love~3:52|2~No Woman, No Cry~3:48|3~Could You Be Loved~3:57
A|Exodus|1977-06-03|1~Natural Mystic~3:28|2~So Much Things to Say~3:08|3~Guiltiness~3:19
S|Miles Davis|Jazz|Miles Davis
A|Kind of Blue|1959-08-17|1~So What~9:22|2~Freddie Freeloader~9:46|3~Blue in Green~5:37
A|Bitches Brew|1970-03-30|1~Pharaoh's Dance~20:07|2~Bitches Brew~26:58|3~Spanish Key~17:32
B|Daft Punk|Electrónica|Daft Punk
M|Thomas Bangalter||Producción, sintetizadores|1993|2021-02-22
M|Guy-Manuel de Homem-Christo||Producción, guitarra|1993|2021-02-22
A|Discovery|2001-03-12|1~One More Time~5:20|2~Aerodynamic~3:27|3~Digital Love~4:58
A|Random Access Memories|2013-05-17|1~Give Life Back to Music~4:34|2~The Game of Love~5:22|3~Giorgio by Moroder~9:04
B|AC/DC|Hard rock|AC/DC
M|Angus McKinnon Young|Angus Young|Guitarra líder|1973|
M|Malcolm Mitchell Young|Malcolm Young|Guitarra rítmica|1973|2014
M|Ronald Belford Scott|Bon Scott|Voz|1974|1980-02-19
M|Brian Johnson||Voz|1980|
A|Back in Black|1980-07-25|1~Hells Bells~5:12|2~Shoot to Thrill~5:17|3~What Do You Do for Money Honey~3:33
A|Highway to Hell|1979-07-27|1~Highway to Hell~3:28|2~Girls Got Rhythm~3:23|3~Walk All Over You~5:10
B|Bee Gees|Disco|Bee Gees
M|Barry Alan Crompton Gibb|Barry Gibb|Voz, guitarra|1958|
M|Robin Hugh Gibb|Robin Gibb|Voz|1958|2012-05-20
M|Maurice Ernest Gibb|Maurice Gibb|Voz, bajo, teclados|1958|2003-01-12
A|Saturday Night Fever|1977-11-15|1~Stayin' Alive~4:45|2~How Deep Is Your Love~4:05|3~Night Fever~3:33
A|Main Course|1975-06-14|1~Nights on Broadway~4:33|2~Jive Talkin'~3:43|3~Wind of Change~4:57
""";

    private record Lote(List<Artista> artistas, List<Album> albumes) {}

    public static void main(String[] args) throws Exception {
        boolean comprobar = Arrays.asList(args).contains("--verificar");
        sinRed = comprobar || Arrays.asList(args).contains("--sin-internet")
                || "1".equals(System.getenv("ESPOTIFI_SIN_INTERNET"));
        if (comprobar) {
            Lote lote = construir();
            validar(lote);
            System.out.println("Catalogo local validado: " + lote.artistas().size() + " artistas, " + lote.albumes().size() + " albumes.");
            return;
        }
        try {
            MongoDatabase db = MongoConfig.getDatabase();
            if (!"bibliotecaMusical1".equals(db.getName())) {
                throw new IllegalStateException("Base inesperada: " + db.getName() + ". No se modifico el catalogo.");
            }
            System.out.println("Base de datos: " + db.getName());
            Lote lote = construir();
            validar(lote);
            Files.createDirectories(CARPETA);
            Files.write(CARPETA.resolve("fuentes.tsv"), FUENTES, StandardCharsets.UTF_8);
            var artistasDB = db.getCollection("artistas");
            var albumesDB = db.getCollection("albumes");
            List<String> nombres = lote.artistas().stream().map(Artista::getNombre).toList();
            long artistasPrevios = artistasDB.countDocuments(Filters.in("nombre", nombres));
            long albumesPrevios = 0;
            for (Album a : lote.albumes()) {
                albumesPrevios += albumesDB.countDocuments(Filters.and(Filters.eq("nombre", a.getNombre()),
                        Filters.eq("artista.nombre", a.getArtista().getNombre())));
            }
            if (artistasPrevios != 0 || albumesPrevios != 0) {
                boolean completo = artistasPrevios == lote.artistas().size() && albumesPrevios == lote.albumes().size();
                for (Artista a : lote.artistas()) {
                    completo &= artistasDB.countDocuments(Filters.and(Filters.eq("nombre", a.getNombre()),
                            Filters.eq("tipo", a.getTipo().name()))) == 1;
                }
                for (Album a : lote.albumes()) {
                    Bson f = Filters.and(Filters.eq("nombre", a.getNombre()),
                            Filters.eq("artista.nombre", a.getArtista().getNombre()), Filters.exists("canciones.2"));
                    completo &= albumesDB.countDocuments(f) == 1;
                }
                if (!completo) throw new IllegalStateException("Ya existen algunos nombres del catalogo real. "
                        + "Se cancelo para no duplicarlos ni borrar tus datos. Revisa los registros existentes.");
                System.out.println("El catalogo real ya existe. No se volvera a insertar.");
            } else {

                for (Artista a : lote.artistas()) a.setId(new ObjectId().toHexString());
                for (Album a : lote.albumes()) a.setId(new ObjectId().toHexString());
                try {
                    new InsercionMasivaService().insertarLoteIntegrante(lote.artistas(), lote.albumes());
                    System.out.println("Insertados " + lote.artistas().size() + " artistas reales y " + lote.albumes().size() + " albumes.");
                } catch (RuntimeException ex) {
                    try {
                        albumesDB.deleteMany(Filters.in("_id", lote.albumes().stream().map(a -> new ObjectId(a.getId())).toList()));
                        artistasDB.deleteMany(Filters.in("_id", lote.artistas().stream().map(a -> new ObjectId(a.getId())).toList()));
                    } catch (RuntimeException rollback) { ex.addSuppressed(rollback); }
                    throw ex;
                }
            }

            limpiarDemo(db);
            System.out.println("Carga finalizada. Fechas y pistas consultadas en MusicBrainz: " + albumesEnriquecidos + "/" + lote.albumes().size() + ".");
            System.out.println("Imagenes disponibles: " + fotos + " artistas, " + portadas + " portadas.");
            System.out.println("Los datos no contrastados usan la seleccion local; duraciones y fechas orientativas.");
            System.out.println("Usuarios y generos restringidos conservados. Cierra y vuelve a abrir Spotifi.");
        } finally { MongoConfig.closeConnection(); }
    }

    private static Lote construir() throws Exception {
        List<Artista> artistas = new ArrayList<>();
        List<Album> albumes = new ArrayList<>();
        Artista a = null;
        for (String linea : DATOS.strip().split("\\R")) {
            if (linea.isBlank()) continue;
            String[] p = linea.split("\\|", -1);
            switch (p[0]) {
                case "S", "B" -> {
                    System.out.println("Preparando " + p[1]);
                    String foto = sinRed ? null : fotoArtista(p[3]);
                    a = new Artista(p[1], foto == null ? "imagenes/icono_artista.png" : foto,
                            p[2], p[0].equals("B") ? TipoArtista.BANDA : TipoArtista.SOLISTA);
                    if (foto != null) fotos++;
                    artistas.add(a);
                }
                case "M" -> {
                    Integrante i = new Integrante(p[1], p[2].isBlank() ? null : p[2], p[3], fecha(p[4]));
                    if (!p[5].isBlank()) i.setFechaSalida(fecha(p[5]));
                    a.getIntegrantes().add(i);
                }
                case "A" -> {
                    Album al = new Album(p[1], fecha(p[2]), a.getGenero(), "imagenes/albums.png", ArtistaResumen.de(a));
                    for (int j = 3; j < p.length; j++) {
                        String[] t = p[j].split("~", -1), d = t[2].split(":");
                        al.getCanciones().add(new Cancion(t[1], Integer.parseInt(d[0])*60+Integer.parseInt(d[1]), Integer.parseInt(t[0])));
                    }
                    if (!sinRed) enriquecer(al, a);
                    albumes.add(al);
                }
                default -> throw new IllegalStateException("Dato desconocido: " + linea);
            }
        }
        return new Lote(artistas, albumes);
    }

    private static Date fecha(String valor) {
        String completa = valor.length() == 4 ? valor + "-01-01" : valor.length() == 7 ? valor + "-01" : valor;
        return Date.from(LocalDate.parse(completa).atTime(12, 0).atZone(ZoneOffset.UTC).toInstant());
    }

    private static void validar(Lote lote) {
        if (lote.artistas().isEmpty() || lote.albumes().size()!=lote.artistas().size()*2)
            throw new IllegalStateException("Cantidad incorrecta del lote");
        for (Artista a : lote.artistas()) {
            if (lote.albumes().stream().filter(x -> x.getArtista().getNombre().equals(a.getNombre())).count()!=2
                    || (a.getTipo()==TipoArtista.BANDA && a.getIntegrantes().isEmpty()))
                throw new IllegalStateException("Datos incompletos de " + a.getNombre());
        }
        for (Album a : lote.albumes()) {
            Set<Integer> pistas = new HashSet<>();
            if (a.getCanciones().size()!=3 || a.getFechaLanzamiento()==null
                    || a.getFechaLanzamiento().after(new Date())) throw new IllegalStateException("Album incompleto: " + a.getNombre());
            for (Cancion c : a.getCanciones()) if (c.getDuracion()<=0 || c.getNumeroPista()<=0 || !pistas.add(c.getNumeroPista()))
                throw new IllegalStateException("Cancion invalida: " + c.getNombre());
        }
    }

    private static void limpiarDemo(MongoDatabase db) throws IOException {
        List<String> nombres = new ArrayList<>(), discos = new ArrayList<>(), canciones = new ArrayList<>();
        for (int n=1;n<=30;n++) {
            nombres.add(n<=15?"Solista Demo "+n:"Banda Demo "+(n-15));
            for (int j=1;j<=2;j++) {
                discos.add("Album Demo "+n+" - "+j);
                for (int k=1;k<=3;k++) canciones.add("Cancion Demo "+n+" - "+j+" - "+k);
            }
        }
        Bson filtroArtistas = Filters.in("nombre", nombres);
        Bson filtroAlbumes = Filters.and(Filters.in("nombre", discos), Filters.in("artista.nombre", nombres));
        var artistas = db.getCollection("artistas"); var albumes = db.getCollection("albumes");
        List<Document> resA = artistas.find(filtroArtistas).into(new ArrayList<>());
        List<Document> resB = albumes.find(filtroAlbumes).into(new ArrayList<>());
        Document fav = new Document("$or", List.of(
                new Document("tipoElemento", "ARTISTA").append("nombre", new Document("$in", nombres)),
                new Document("tipoElemento", "ALBUM").append("nombre", new Document("$in", discos))
                        .append("artistaNombre", new Document("$in", nombres)),
                new Document("tipoElemento", "CANCION").append("nombre", new Document("$in", canciones))
                        .append("artistaNombre", new Document("$in", nombres)).append("albumNombre", new Document("$in", discos))));
        if (!resA.isEmpty() || !resB.isEmpty()) {
            Path respaldo = CARPETA.resolve("respaldo-demo-" + System.currentTimeMillis() + ".json");
            Files.writeString(respaldo, new Document("artistas", resA).append("albumes", resB).toJson(), StandardCharsets.UTF_8);
            System.out.println("Respaldo del catalogo ficticio: " + respaldo);
        }
        long b = albumes.deleteMany(filtroAlbumes).getDeletedCount();
        long a = artistas.deleteMany(filtroArtistas).getDeletedCount();
        long u = db.getCollection("usuarios").updateMany(new Document("favoritos", new Document("$elemMatch", fav)),
                new Document("$pull", new Document("favoritos", fav))).getModifiedCount();
        System.out.println("Demo eliminado: " + a + " artistas y " + b + " albumes; favoritos ficticios limpiados en " + u + " cuentas.");
    }

    private static void enriquecer(Album al, Artista a) {
        try {
            String q = "releasegroup:\"" + al.getNombre() + "\" AND artist:\"" + a.getNombre() + "\" AND primarytype:album";
            Document respuesta = json("https://musicbrainz.org/ws/2/release-group/?fmt=json&limit=15&query=" + cod(q), true);
            Document grupo = null;
            for (Document g : lista(respuesta, "release-groups")) {
                if (!igual(g.getString("title"), al.getNombre())) continue;
                boolean coincide = lista(g, "artist-credit").stream().anyMatch(c -> {
                    Document art = c.get("artist", Document.class);
                    return art != null && igual(art.getString("name"), a.getNombre());
                });
                if (coincide) { grupo = g; break; }
            }
            if (grupo == null) return;
            String gid = grupo.getString("id");
            String fecha = grupo.getString("first-release-date");
            if (fecha != null && !fecha.isBlank()) al.setFechaLanzamiento(fecha(fecha));
            FUENTES.add(a.getNombre()+"\t"+al.getNombre()+"\t"+"https://musicbrainz.org/release-group/"+gid);
            String portada = imagen("https://coverartarchive.org/release-group/"+gid+"/front-250", "album-"+gid);
            if (portada != null) { al.setPortada(portada); portadas++; FUENTES.add("Portada\t"+al.getNombre()+"\t"+"https://coverartarchive.org/release-group/"+gid+"/front-250"); }
            Document detalle = json("https://musicbrainz.org/ws/2/release-group/"+gid+"?inc=releases&fmt=json", true);
            List<Document> ediciones = new ArrayList<>(lista(detalle,"releases"));
            ediciones.sort(Comparator.comparing(r -> Objects.toString(r.getString("date"), "9999")));
            int intentos=0;
            for (Document ed : ediciones) {
                if (!"Official".equalsIgnoreCase(ed.getString("status")) || intentos++>=5) continue;
                String rid=ed.getString("id");
                Document release=json("https://musicbrainz.org/ws/2/release/"+rid+"?inc=recordings&fmt=json",true);

                List<Cancion> verificadas=new ArrayList<>();
                List<Document> medios=lista(release,"media");
                if (medios.isEmpty()) continue;
                List<Document> tracks=lista(medios.get(0),"tracks");
                for (Cancion local:al.getCanciones()) {
                    for (Document track:tracks) {
                        if (!igual(track.getString("title"),local.getNombre())) continue;
                        Number ms=track.get("length",Number.class);
                        if (ms==null) { Document rec=track.get("recording",Document.class); if(rec!=null)ms=rec.get("length",Number.class); }
                        Number pos=track.get("position",Number.class);
                        if (ms!=null&&ms.longValue()>0&&pos!=null&&pos.intValue()>0) {
                            verificadas.add(new Cancion(track.getString("title"),Math.max(1,(int)Math.round(ms.longValue()/1000.0)),pos.intValue())); break;
                        }
                    }
                }
                if (verificadas.size()==3 && verificadas.stream().map(Cancion::getNumeroPista).distinct().count()==3) {
                    al.setCanciones(verificadas); albumesEnriquecidos++;
                    FUENTES.add("Pistas\t"+al.getNombre()+"\t"+"https://musicbrainz.org/release/"+rid);
                    if (portada==null) { portada=imagen("https://coverartarchive.org/release/"+rid+"/front-250","album-"+gid);
                        if(portada!=null){al.setPortada(portada);portadas++;FUENTES.add("Portada\t"+al.getNombre()+"\t"+"https://coverartarchive.org/release/"+rid+"/front-250");} }
                    break;
                }
            }
        } catch (Exception e) { System.out.println("  Se conservan datos locales de " + al.getNombre() + " ("+e.getMessage()+")"); }
    }

    private static String fotoArtista(String titulo) {
        try {
            String url="https://en.wikipedia.org/w/api.php?action=query&format=json&formatversion=2&redirects=1&prop=pageimages&piprop=thumbnail%7Cname&pithumbsize=300&pilicense=free&titles="+cod(titulo);
            Document consulta=json(url,false).get("query",Document.class);
            if(consulta==null)return null;
            for(Document p:lista(consulta,"pages")) {
                Document t=p.get("thumbnail",Document.class); String fichero=p.getString("pageimage");
                if(t==null||fichero==null)continue;
                String ruta=imagen(t.getString("source"),"artista-"+Integer.toHexString(titulo.hashCode()));
                if(ruta!=null) {
                    FUENTES.add("Foto\t"+titulo+"\t"+"https://commons.wikimedia.org/wiki/File:"+cod(fichero.replace(' ','_')));
                    return ruta;
                }
            }
        } catch(Exception e) {  }
        return null;
    }
    private static List<Document> lista(Document d,String campo) { return d.getList(campo,Document.class,List.of()); }
    private static String cod(String s) { return URLEncoder.encode(s,StandardCharsets.UTF_8); }
    private static boolean igual(String a,String b) { return normal(a).equals(normal(b)); }
    private static String normal(String s) {
        if(s==null)return "";
        return Normalizer.normalize(s,Normalizer.Form.NFD).replaceAll("\\p{M}+","")
                .replace('’','\'').replace('×','x').toLowerCase(Locale.ROOT).replaceAll("[^\\p{L}\\p{N}+]+"," ").trim();
    }
    private static Document json(String url,boolean mb) throws Exception {
        Files.createDirectories(CARPETA.resolve("cache"));
        Path fichero=CARPETA.resolve("cache").resolve(UUID.nameUUIDFromBytes(url.getBytes(StandardCharsets.UTF_8))+".json");
        if(Files.exists(fichero))return Document.parse(Files.readString(fichero,StandardCharsets.UTF_8));
        try {
            if(mb) { long espera=1100-(System.currentTimeMillis()-ultimaPeticion);if(espera>0)Thread.sleep(espera);ultimaPeticion=System.currentTimeMillis(); }
            var respuesta=HTTP.send(HttpRequest.newBuilder(URI.create(url)).timeout(Duration.ofSeconds(12))
                    .header("User-Agent",AGENTE).header("Accept","application/json").build(),HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            if(respuesta.statusCode()!=200)throw new IOException("HTTP "+respuesta.statusCode());
            Document d=Document.parse(respuesta.body()); Files.writeString(fichero,respuesta.body(),StandardCharsets.UTF_8);
            if(mb)fallosRed=0;return d;
        } catch(Exception ex) {
            if(mb && ++fallosRed>=3) {sinRed=true;System.out.println("Sin acceso estable a MusicBrainz; continuando con catalogo local.");}
            throw ex;
        }
    }
    private static String imagen(String url,String nombre) {
        if(url==null)return null;
        try {
            Path carpeta=CARPETA.resolve("imagenes");Files.createDirectories(carpeta);
            Path destino=carpeta.resolve(nombre+".png");if(Files.isRegularFile(destino))return destino.toString();
            URI uri=URI.create(url);if(!"https".equalsIgnoreCase(uri.getScheme()))return null;
            var r=HTTP.send(HttpRequest.newBuilder(uri).timeout(Duration.ofSeconds(10)).header("User-Agent",AGENTE).build(),HttpResponse.BodyHandlers.ofByteArray());
            if(r.statusCode()!=200||r.body().length>8_000_000)return null;
            var img=ImageIO.read(new ByteArrayInputStream(r.body()));if(img==null)return null;
            ImageIO.write(img,"png",destino.toFile());return destino.toString();
        } catch(Exception ex) {return null;}
    }
}
