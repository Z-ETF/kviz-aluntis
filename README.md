# Pokretanje Spring Boot projekta
Prilikom pokretanja Spring Boot projekta, **uskladiti password u application.properties**.
Postavljen je **port 9000**

Prije pokretanja projekta, preporuka je da uradite unutar pom.xml **Maven => Reload Project**

**API dokumentacija** je dostupna na: http://localhost:9000/swagger-ui/index.html#/ (Nakon pokretanja Spring Boot projekta).

**API dokumentacija** je dostupna i u okviru Postman-a za FRONT, QA tim (ako neko ne može pokrenuti Spring Boot projekat):  https://www.postman.com/zoranps/workspace/kviz-lunaapi/collection/20350383-4ed1f2e2-f685-4d9a-b6db-c9bc8d525df8?action=share&creator=20350383

**JAR** fajl je dostupan u back/KvizPraksaAluntisTimLuna/target
KvizLuna0_6-0.6.0-SNAPSHOT.jar. Komanda za pokretanje kroz cmd: java -jar KvizLuna0_6-0.6.0-SNAPSHOT.jar
(Potrebno je instalirati **JDK 17**)

# Korisne informacije

Osnovne CRUD operacije kroz admins-management, tj. dodavanje, izmjena, dobavljanje i brisanje pitanja. Kreiranje user-a kroz admins-management - POTREBNO je kreirati inicijalnog admina u DB direktno. Onda se kroz API mogu praviti user-i i dodavati im role ...
Potrebna je autentifikacija.

user-play je namijenjen grupi Player, dok je admins-management namijenjen grupi Administrator. Koristi se samo Basic Authentication. VAŽNO: Password se čuva kao hash vrijednost (pa se tako i unosi, kada se user pravi u DB), dobijena preko: https://bcrypt-generator.com/


Igranje kviza je kroz user-play. Kviz je zamislen tako da se korisnik prijavi sa svojim username i password-om, odabere igru i onda dobija random izabrana pitanja... Korisnik prilikom odabira odgovora šalje JSON backend servisu, koji implementira logiku provjere tačnosti, a zatim vraća JSON poruku da li je odgovor tačan ili ne. Pored ovog podatka, šalje se i trenutni broj bodova (score) igrača. Score je moguće postaviti na proizvoljan broj, tj. moguće ga je restartovati. Score se čuva u bazi u tabeli users ...
Igra spajalica je zamišljena tako da korisnik nakon što spoji dvije spojke, odmah dobija odgovor da li je tačno ili ne, kao i odgovarajući broj bodova ... Uvijek se dobijaju random raspoređene spojke na lijevoj i desnoj strani. Odgovor (tj. spajanje) igrača se provjerava na backend-u.


Predviđeno je da postoji stranica kroz koju se korisnik autentifikuje, tj. registruje (ako nema username i password u DB).



