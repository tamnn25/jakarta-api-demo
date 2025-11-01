step 1: 
mvn clean package

target/jakarta-api-demo.war

wget https://download.eclipse.org/ee4j/glassfish/glassfish-7.0.4.zip
unzip glassfish-7.0.4.zip
cd glassfish7/glassfish/bin

./asadmin start-domain

./asadmin deploy ~/Desktop/coding/java/day1/jakarta-api-demo/target/jakarta-api-demo.war

./asadmin start-domain

./asadmin stop-domain

./asadmin stop-domain domain1

run this
for build: ➜  jakarta-api-demo git:(main) ✗ mvn clean package
deploy: bin git:(main) ✗ ./asadmin deploy --force=true ~/Desktop/coding/java/day1/jakarta-api-demo/target/jakarta-api-demo.war