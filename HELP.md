```
docker exec -it mysql-dev mysql -u root -p
```
### GET
```
curl http://localhost:8080/all
```
### POST
```
curl -X POST http://localhost:8080/create -H "Content-Type: application/json" -d "{\"description\":\"help\",\"isCompleted\":false,\"title\":\"help\"}"
```
### DELETE
```
curl -X DELETE http://localhost:8080/did/202
```
```
```
### PUT
```
curl -X PUT http://localhost:8080/update -H "Content-Type: application/json" -d "{\"description\":\"help\",\"id\":159,\"isCompleted\":true,\"title\":\"helped\"}"
```



### Lombok
Helps to do setters and getters without writing manual code
@Data - does the getters and setters
@Setter - does the setter only
@Getter - does the getter only

@AllArgsConstructor - creates a constructor with all the inputs
above replaces the below code
public ToDo(args){
this.a = a;
this.b = b;
}

@NoArgsConstructor - creates a constructor without inputs
above replaces the below code
public Todo(){}


### Logger - SLF4J API Module
