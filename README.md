# TP 11 — Spring Data REST

![Liste des comptes au format HAL](docs/screenshots/01-comptes-hal.png)

L'endpoint `/api/comptes` expose les comptes avec leurs identifiants et les liens HATEOAS générés automatiquement par Spring Data REST.

![Projection mobile des comptes](docs/screenshots/02-projection-mobile.png)

La projection `?projection=mobile` ne retourne que le solde et le type de chaque compte.

![Recherche par type de compte](docs/screenshots/03-search-by-type.png)

L'endpoint `/api/comptes/search/byType?t=EPARGNE` filtre les comptes d'épargne via la méthode exposée par `@RestResource`.
