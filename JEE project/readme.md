Naviguez vers le projet:
cd "JEE project"
---------------------------------
Lancez mysql:

docker run --name mysql-app \
  -e MYSQL_ROOT_PASSWORD=rootpass \
  -e MYSQL_DATABASE=appdb \
  -e MYSQL_USER=appuser \
  -e MYSQL_PASSWORD=apppass \
  -p 3306:3306 \
  -d mysql:8.0
-----------------------------------------
Vérifier si MySQL est bien lancé:
docker ps

Vérifier si la Connexion avec MySQL et JSP est bien établi:
javac -cp "lib/mysql-connector-j.jar:src/main/java" src/main/java/com/monprojet/app/TestConnexion.java
java -cp "lib/mysql-connector-j.jar:src/main/java" com.monprojet.app.TestConnexion

--------------------------------------
Pour lancer le projet , tapez:
cd "JEE project"
mvn clean package
docker build -t mon-projet-tomcat .
docker run -p 8080:8080 mon-projet-tomcat
---------------------------------------
Pour stoper MySql tapez:

 docker stop mysql-app
docker rm mysql-app

---------------------------------------
Pour vérifier l’insertion SQL:
docker exec -it mysql-app mysql -u appuser -p appdb
# entre "apppass"
SELECT * FROM utilisateurs;

