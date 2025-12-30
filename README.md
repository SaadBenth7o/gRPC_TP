# Application gRPC

Auteur: bendahou saad

## Description

Cette application implémente un service gRPC avec un service d'authentification utilisateur.

## Structure du projet

- `src/main/resources/user.proto` : Définition du service gRPC en Protocol Buffers
- `src/main/java/app/grpc/ServerGrpc.java` : Implémentation du serveur gRPC
- `src/main/java/app/grpc/ClientGrpc.java` : Implémentation du client gRPC

## Compilation

Pour compiler le projet et générer les classes Java à partir du fichier `.proto` :

```bash
mvn clean compile
```

## Exécution

### Serveur

```bash
mvn exec:java -Dexec.mainClass="app.grpc.ServerGrpc"
```

### Client

```bash
mvn exec:java -Dexec.mainClass="app.grpc.ClientGrpc"
```

## Configuration

Le serveur écoute sur le port **9082** par défaut.

