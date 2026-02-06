# FrontOfficeHotel

## Objectif Sprint 1
- Liste des réservations avec filtre par date
- **Consomme l'API REST du BackOffice** (pas d'accès direct à la DB)

## Tech
- Spring Boot + JSP
- RestTemplate pour appeler l'API BackOffice

## URL
- http://localhost:8080/reservations

## Config
Configurer dans `src/main/resources/application.properties`:
- `backoffice.api.url` (URL de l'API BackOffice, ex: http://localhost:8081)
