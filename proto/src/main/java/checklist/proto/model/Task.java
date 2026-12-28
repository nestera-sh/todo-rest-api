package checklist.proto.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Audited;

@Data
@Entity
@Table(name="tasks")
public class Task {



    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;


    private String title;
    private String comment;


    private Boolean done = false;


    //геттеров сеттеров нет т.к. используем lombok
}
