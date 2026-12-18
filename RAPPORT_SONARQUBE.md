# TP 28 : SonarQube (local) — Analyse d'un projet Java Maven (`Student_class`)

## 1. Démarrer SonarQube
```bash
docker compose up -d
# Ou directement :
# docker run -d --name sonarqube -p 9000:9000 -v sonarqube_data:/opt/sonarqube/data -v sonarqube_logs:/opt/sonarqube/logs -v sonarqube_extensions:/opt/sonarqube/extensions sonarqube:lts-community
```
Accès UI : `http://localhost:9000` (`admin` / `admin` puis nouveau mot de passe).

## 2. Créer le projet & lancer l'analyse
1. Créer un projet manuel `Student_class` (clé `Student_class`) et générer un token.
2. Exécuter :
```bash
./mvnw clean verify sonar:sonar -Dsonar.projectKey=Student_class -Dsonar.host.url=http://localhost:9000 -Dsonar.login=VOTRE_TOKEN
```

## 3. Ordre de lecture & priorisation des résultats
1. **Quality Gate** (`Passed` / `Failed`) sur `Overview`
2. **Bugs** (Reliability)
3. **Vulnerabilities & Security Hotspots** (Security)
4. **Code Smells** (Maintainability) & **Coverage / Duplications**
