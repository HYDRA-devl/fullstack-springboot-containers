# 🚀 Application Voiture - Docker Setup

Architecture complète avec Docker Compose incluant:
- **Backend**: Spring Boot (Port 8082)
- **Frontend**: React + Nginx (Port 3000)
- **Base de données**: MariaDB (Port 3308)
- **Monitoring**: Prometheus (Port 9090)
- **Visualisation**: Grafana (Port 3001)

---

## 📋 Prérequis

- Docker Desktop installé
- Docker Compose installé
- Au moins 4GB de RAM disponible

---

## 🏗️ Construction et démarrage

### Option 1: Démarrer tous les services

```bash
docker-compose up -d
```

### Option 2: Build et démarrer

```bash
docker-compose up --build -d
```

### Vérifier les logs

```bash
# Tous les services
docker-compose logs -f

# Un service spécifique
docker-compose logs -f backend
docker-compose logs -f frontend
docker-compose logs -f mariadb
```

---

## 🌐 Accès aux services

| Service | URL | Credentials |
|---------|-----|-------------|
| **Frontend** | http://localhost:3000 | - |
| **Backend API** | http://localhost:8082/api/voitures | - |
| **Swagger UI** | http://localhost:8082/swagger-ui.html | - |
| **MariaDB** | localhost:3308 | user: `ahmed`, password: `ahmed` |
| **Prometheus** | http://localhost:9090 | - |
| **Grafana** | http://localhost:3001 | user: `admin`, password: `admin` |
| **Metrics** | http://localhost:8082/actuator/prometheus | - |

---

## 🛠️ Commandes utiles

### Arrêter les services
```bash
docker-compose down
```

### Arrêter et supprimer les volumes (⚠️ perte de données)
```bash
docker-compose down -v
```

### Redémarrer un service
```bash
docker-compose restart backend
docker-compose restart frontend
```

### Voir les conteneurs actifs
```bash
docker-compose ps
```

### Accéder au shell d'un conteneur
```bash
docker exec -it voiture-backend sh
docker exec -it voiture-mariadb bash
```

### Voir l'utilisation des ressources
```bash
docker stats
```

---

## 📊 Configuration Grafana

### Première connexion:

1. Accédez à http://localhost:3001
2. Login: `admin` / Password: `admin`
3. Changez le mot de passe (ou skip)

### Ajouter Prometheus comme Data Source:

1. Menu **Configuration** → **Data Sources**
2. Cliquez sur **Add data source**
3. Sélectionnez **Prometheus**
4. URL: `http://prometheus:9090`
5. Cliquez sur **Save & Test**

### Importer un Dashboard Spring Boot:

1. Menu **Dashboards** → **Import**
2. Dashboard ID: **11378** (JVM Micrometer)
3. Ou ID: **4701** (Spring Boot Statistics)
4. Sélectionnez la data source **Prometheus**
5. Cliquez sur **Import**

---

## 🔧 Troubleshooting

### Le backend ne démarre pas

```bash
# Vérifier les logs
docker-compose logs backend

# Vérifier que MariaDB est prêt
docker-compose ps mariadb
```

### Le frontend ne se connecte pas au backend

```bash
# Vérifier que le backend est accessible
curl http://localhost:8082/api/voitures

# Vérifier les logs nginx
docker-compose logs frontend
```

### Erreur de connexion à la base de données

```bash
# Se connecter à MariaDB
docker exec -it voiture-mariadb mysql -u ahmed -p
# Password: ahmed

# Vérifier la base
USE compagnie;
SHOW TABLES;
```

### Reconstruire une image

```bash
# Backend
docker-compose build --no-cache backend

# Frontend
docker-compose build --no-cache frontend
```

---

## 🧹 Nettoyage complet

```bash
# Arrêter et supprimer tout
docker-compose down -v

# Supprimer les images
docker-compose down --rmi all

# Nettoyer Docker (⚠️ attention)
docker system prune -a --volumes
```

---

## 📈 Métriques Prometheus disponibles

- `jvm_memory_used_bytes` - Mémoire JVM utilisée
- `jvm_threads_live_threads` - Nombre de threads actifs
- `http_server_requests_seconds_count` - Nombre de requêtes HTTP
- `http_server_requests_seconds_sum` - Temps total des requêtes
- `system_cpu_usage` - Utilisation CPU

Explorez plus de métriques sur: http://localhost:8082/actuator/prometheus

---

## 🚦 Health Checks

- Backend: http://localhost:8082/actuator/health
- Prometheus: http://localhost:9090/-/healthy
- Grafana: http://localhost:3001/api/health

---

## 📝 Notes

- Les données de la base sont persistées dans un volume Docker
- Les métriques Prometheus sont conservées dans un volume
- Les dashboards Grafana sont sauvegardés dans un volume
- Pour un environnement de production, changez tous les mots de passe!

---

## 🆘 Support

En cas de problème:
1. Vérifiez les logs: `docker-compose logs -f`
2. Vérifiez l'état des conteneurs: `docker-compose ps`
3. Redémarrez les services: `docker-compose restart`
