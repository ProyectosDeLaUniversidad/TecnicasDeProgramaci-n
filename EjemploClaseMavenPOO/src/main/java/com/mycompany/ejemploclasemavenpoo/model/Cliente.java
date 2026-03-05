
package com.mycompany.ejemploclasemavenpoo.model;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class Cliente 
{
    private String name;
    private String email;
    private LocalDate birthDate;

}
