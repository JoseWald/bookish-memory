FROM tomcat:9.0

# Supprime les applications par défaut
RUN rm -rf /usr/local/tomcat/webapps/*

COPY target/mon-projet-1.0-SNAPSHOT.war /usr/local/tomcat/webapps/mon-projet.war

EXPOSE 8080
