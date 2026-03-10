FROM maven:3.6.3-openjdk-11 as build

ARG PROFILE

WORKDIR /workspace/app

COPY pom.xml .
COPY src src

RUN mvn install -DskipTests -P $PROFILE

FROM openjdk:8-jre-alpine

RUN apk update && apk add --no-cache tzdata &&\
	cp /usr/share/zoneinfo/America/Bogota /etc/localtime
	
RUN addgroup -S loginelec-group &&\
 	adduser -S loginelec-user -G loginelec-group

VOLUME /tmp

ARG DEPENDENCY=/workspace/app/target/dependency

COPY --from=build ${DEPENDENCY}/BOOT-INF/lib /app/lib
COPY --from=build ${DEPENDENCY}/META-INF /app/META-INF
COPY --from=build ${DEPENDENCY}/BOOT-INF/classes /app

USER loginelec-user

ENTRYPOINT ["java","-Xms256m","-Xmx410m","-cp","app:app/lib/*","org.federaciondecafeteros.elecciones.springboot.microservices.login.app.LoginelecApplication"]