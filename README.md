# Application de messagerie Java

## Présentation

Ce projet consiste à développer une application de messagerie en Java basée sur une architecture **client-serveur** utilisant les sockets TCP.

Plusieurs clients peuvent se connecter simultanément à un serveur afin d'échanger des messages. Le serveur joue le rôle d'intermédiaire : il reçoit les messages des clients et les redistribue aux autres clients connectés.

## Fonctionnalités

- Connexion de plusieurs clients à un serveur.
- Envoi et réception de messages en temps réel.
- Identification des clients grâce à un identifiant unique.
- Diffusion des messages à tous les clients connectés, sauf à leur expéditeur.
- Notification lors de la connexion ou de la déconnexion d'un client.
- Gestion de la fermeture des connexions.

## Technologies utilisées

- **Java** : langage de programmation.
- **Sockets TCP** : communication entre les clients et le serveur.
- **Threads** : gestion des communications simultanées.
- **Serializable** : transmission d'objets Java sur le réseau.
- **ObjectInputStream / ObjectOutputStream** : réception et envoi des messages.

## Organisation du projet

Le projet est organisé en trois packages :

```text
src/
├── client/
│   ├── MainClient.java
│   ├── Client.java
│   ├── ClientSend.java
│   └── ClientReceive.java
│
├── server/
│   ├── MainServer.java
│   ├── Server.java
│   ├── Connection.java
│   └── ConnectedClient.java
│
└── common/
    └── Message.java
```

### Package client

- `MainClient` : point d'entrée de l'application cliente.
- `Client` : établit la connexion avec le serveur et lance les threads.
- `ClientSend` : gère la saisie et l'envoi des messages.
- `ClientReceive` : gère la réception et l'affichage des messages.

### Package server

- `MainServer` : point d'entrée de l'application serveur.
- `Server` : gère les clients connectés et la diffusion des messages.
- `Connection` : attend et accepte les nouvelles connexions.
- `ConnectedClient` : gère individuellement la communication avec un client.

### Package common

- `Message` : représente un message transmis entre le serveur et les clients. Cette classe implémente `Serializable` pour permettre la transmission d'objets Java.

## Installation et lancement

### 1. Cloner le dépôt

```bash
git clone https://github.com/nico-dev-code/Application-de-messagerie-r-seau-en-Java
cd Application-de-messagerie-r-seau-en-Java
```

### 2. Compiler le projet

Depuis la racine du projet :

```bash
javac -encoding UTF-8 -d bin src/common/Message.java src/server/*.java src/client/*.java
```

Cette commande compile les fichiers Java et place les fichiers `.class` dans le dossier `bin`.

### 3. Lancer le serveur

```bash
java -cp bin server.MainServer 5000
```

Le serveur démarre et écoute les connexions sur le port `5000`.

### 4. Lancer les clients

Dans un nouveau terminal :

```bash
java -cp bin client.MainClient 127.0.0.1 5000
```

Il est possible de lancer plusieurs clients dans différents terminaux pour tester la communication.

- `127.0.0.1` : adresse locale du serveur.
- `5000` : port utilisé par le serveur.

Pour connecter un client depuis un autre ordinateur, remplacer `127.0.0.1` par l'adresse IP de la machine hébergeant le serveur.

## Fonctionnement de la communication

1. Le serveur démarre et attend les connexions entrantes.
2. Un client se connecte au serveur.
3. Le serveur crée un objet `ConnectedClient` et lui attribue un identifiant.
4. Le client peut envoyer des messages au serveur.
5. Le serveur reçoit le message et identifie son expéditeur.
6. Le serveur redistribue le message aux autres clients connectés.
7. Les clients destinataires reçoivent et affichent le message.

## Gestion des threads

Le projet utilise plusieurs threads afin de permettre les communications simultanées.

**Côté serveur :**
- Un thread attend les nouvelles connexions.
- Un thread est créé pour chaque client connecté.

**Côté client :**
- Un thread gère l'envoi des messages.
- Un thread gère la réception des messages.

Cette organisation permet d'envoyer et de recevoir des messages simultanément.

## Déconnexion

La commande suivante permet de quitter un client :

```text
bye
```

Lorsqu'un client se déconnecte, le serveur ferme sa connexion, le retire de la liste des clients et informe les autres clients de sa déconnexion.

## Auteur

Projet réalisé dans le cadre d'un travail pratique en programmation Java et communication réseau.