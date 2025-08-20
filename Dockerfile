FROM tomcat:9.0
COPY ./index.jsp /usr/local/tomcat/webapps/ROOT/index.jsp
COPY ./WEB-INF/web.xml /usr/local/tomcat/webapps/ROOT/WEB-INF/web.xml
