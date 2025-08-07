FROM openjdk:8-jdk-alpine
COPY build/libs/ms-recursoasignado-0.0.1.jar ms_recurso_asignado.jar
ENTRYPOINT ["java","-jar","ms_recurso_asignado.jar"]
