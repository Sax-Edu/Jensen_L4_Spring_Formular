# L4 – Formulär, databindning och validering

Detta är Martins exempel-projekt för lektion 4 i Programmering med Java, fortsättning.
Projektet bygger vidare på spelbutiken från L3 och visar hur ett Thymeleaf-formulär skickar data till Spring MVC, 
hur Spring binder värden till ett formobjekt, hur Bean Validation kontrollerar indata 
och hur Service + Spring Data JPA sparar eller uppdaterar en post.

## Förutsättningar

- JDK 21
- Maven 3.6.3 eller senare
- Docker Desktop eller Docker Engine med Compose
- IDE, exempelvis IntelliJ IDEA
- Port 5433 och 8080 ska vara lediga
- Internetanslutning för Bootstrap CSS via CDN

## Starta PostgreSQL

Byt namn på .env.example till .env för att compose ska kunna hitta miljövariablerna

Från projektets rot:

```bash
docker compose up -d
```

Det startar endast databasen på `localhost:5433`. Java-applikationen körs lokalt från IDE:n eller Maven.

Lokal demo-konfiguration:

- Databas: `gamestore_l4`
- Användare: `gamestore`
- Lösenord: `local_demo_password`

Dessa värden är enbart avsedda för lokal undervisningsdemo. 
Använd aldrig samma typ av hårdkodade standardlösenord i en riktig driftsmiljö.

## Starta Spring Boot

```bash
mvn spring-boot:run
```

Öppna:

- `http://localhost:8080/games` – spelöversikt
- `http://localhost:8080/games/new` – formulär för att skapa ett spel
- `http://localhost:8080/games/1` – detaljvy för spel med ID 1
- `http://localhost:8080/games/1/edit` – formulär för att redigera spelet
- `http://localhost:8080/api/games` – exempel på samma data som JSON

Vid första starten läggs tre exempelspel in om tabellen är tom. JPA skapar/uppdaterar tabellstrukturen 
med `spring.jpa.hibernate.ddl-auto=update` för att göra undervisningsexemplet enkelt att starta. 
Detta är inte en rekommendation för produktionsmiljö; där bör databasschemat hanteras med kontrollerade migreringar.

## Flöde för att skapa ett spel

1. `GET /games/new` visar formuläret.
2. Thymeleaf binder formuläret till `GameForm` med `th:object` och `th:field`.
3. Webbläsaren skickar `POST /games`.
4. Spring binder formulärvärdena till `GameForm` via `@ModelAttribute`.
5. `@Valid` kör Bean Validation. Om fel finns läggs de i `BindingResult` och formuläret visas igen.
6. Om formuläret är giltigt anropar controllern `GameService.create`.
7. Servicen mappar värdena till en `Game`-entitet och anropar `GameRepository.save`.
8. Controllern redirectar till detaljvyn (Post/Redirect/Get).

## Flöde för att uppdatera ett spel

1. `GET /games/{id}/edit` hämtar befintlig post och fyller `GameForm`.
2. Formuläret visas med befintliga värden.
3. `POST /games/{id}/edit` binder och validerar ändringarna.
4. `GameService.update` hämtar entiteten, kopierar över de godkända värdena och sparar via repositoryt.
5. Controllern redirectar till detaljvyn.

## Viktiga klasser och filer

- `GameForm` – formobjekt (en typ av DTO - Data Transport Object) med valideringsregler. Det är separat från JPA-entiteten.
- `Game` – JPA-entitet som representerar en lagrad post.
- `GamePageController` – hanterar GET- och POST-routes för HTML-formulären.
- `GameService` – innehåller applikationslogik och samordnar datalagringen.
- `GameRepository` – Spring Data JPA-repository.
- `templates/games/form.html` – Thymeleaf-formuläret.

## Viktiga avgränsningar

Det här exemplet fokuserar på att skapa och uppdatera poster. Det innehåller inte borttagning, autentisering, 
filuppladdning eller en separat frontend. Databasen är PostgreSQL för demon; kursens examinationsuppgift tillåter även MongoDB.

## Referenser

- Spring Framework – `@ModelAttribute`: https://docs.spring.io/spring/reference/7.0/web/webmvc/mvc-controller/ann-methods/modelattrib-method-args.html
- Spring Framework – Validation: https://docs.spring.io/spring/reference/7.0/web/webmvc/mvc-controller/ann-validation.html
- Thymeleaf – Tutorial: Thymeleaf + Spring, Creating a Form: https://www.thymeleaf.org/doc/tutorials/3.1/thymeleafspring.html#creating-a-form
- Spring Boot – Build Systems and Starters: https://docs.spring.io/spring-boot/4.1/reference/using/build-systems.html
