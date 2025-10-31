# Coding : JAVA and SpringBoot

“The Drone” is a new technology company which is working in the area of drone-based delivery for
urgent package delivery in locations with difficult access. The company has a fleet of 10 drones. A
drone is capable of delivering small load (payload) additionally to its navigation and cameras.

## DroneService and DroneClientService

DroneService: This service is where the main business logic resides. It could be responsible for registering a drone, loading a drone with medication, checking loaded medications for a given drone, check drone availability for loading Confidential and Check drone information (Battery). run in port: 8080

DroneClientService:  This service acts as a client to consume services provided by DroneService or other external APIs. It can make HTTP requests using RestTemplate to interact with DroneService. Run in port: 8081

## Getting Started

### Dependencies

* IntelliJ, Java version 1.8, Spring Boot version 2.7.5,
* Windows 10

### Installing

* Unzip the File. You will see two services named:  DroneService and DroneClientService

### Executing program

*  I have already created an SQL script inside the DroneService under the /resources/data.sql file. When the application runs, this script automatically inserts dummy data into the H2 database. Please run also the DroneClientService service for the microservices.


### Api and Feature 

##DroneService API
* [/droneRegistration](http://localhost:8080/management/drone/droneRegistration),  Method Post = Registering a drone
* [/loadingDrones](http://localhost:8080/management/drone/loadingDrones),  Method Post = Loading a drone with medication
* [/freeForLoading](http://localhost:8080/management/drone/freeForLoading),  Method Get= Check drone availability for loading
* [/getBatteryInformation](http://localhost:8080/management/drone/getBatteryInformation),  Method Get= Check drone information (Battery)
* [/getMedicationInformation](http://localhost:8080/management/drone/getMedicationInformation), Method Get = Checking loaded medications for a given drone

##DroneService Feature
*  @Scheduled(cron = "30 * * * * ?") = It will change the status transition and decrease 2 percent every 30 seconds

## DroneClientService API
* [/allAvailableDrone](http://localhost:8081/management/drone/client/allAvailableDrone),  Method Get = Check drone availability for loading via Microservices Connection
##DroneClientService Feature
*RestemplateService = Microservices
*Junit Testing


## Help

Due to limited time cannot finished the assessment and also can't install postman due to laptop issue(memory/storage issue)


## Authors

Contributors name and contact info

Jerick Cataquiz [Github](https://github.com/jvcataquiz)
