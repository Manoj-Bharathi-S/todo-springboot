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
### Validations - Spring Boot Starter Validation
helps to validate the input
@NotNull
@NotBlank
@Email
@Pattern
@Min(value = 3)
@Max(value = 100)
@Size(min = 3,max = 100)

### Lombok
Helps to do setters and getters without writing manual code
@Data - does the getters and setters
@Setter - does the setter only
@Getter - does the getter only
@Builder - allows to create objects of classes with auto generated value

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
@Slf4j
log.info("Item not found");
log.warn("Item not found");
log.error("Item not found");


### Swagger - SpringDoc OpenAPI Starter WebMVC UI
helps to make the documentation easier
## @ApiResponses - map the status codes to what operation they mean on the project
## @ApiResponse - map individual status code

```
@ApiResponses(value = {
@ApiResponse(responseCode = "200",description = "Operation Successful"),
@ApiResponse(responseCode = "404",description = "Operation Failed")
})
```

@Schema() - gives example of data in the documentation
```
@Schema(name = "title",example = "Your task")
```


## Spring Security - Spring Boot Starter Security
Provides security features for the API
In latest version of spring security works without explicitly defining the filter configuration
By default it provides basic auth where username & password are defined in properties

