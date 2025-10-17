
package com.devsenior.acaycedo.users.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Data
@Document(collection = "usuarios")
public class Usuario {
    @Id
    // Por defecto mongoDB autoincrementa y asigna el ID a diferencia de las bases de datos relacionales con SQL.
    private string id;
    private String username;
    private String password;
    private String firstName;
    private String lastName;
}
