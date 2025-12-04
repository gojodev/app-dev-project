package anthony.ai_goyslop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AiGoyslopApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiGoyslopApplication.class, args);
    }

}


/*
    First generation
    Logging seems pretty standard on first generation
    Before repository, after rest and exceptions in service layer

    Data init class in config that uses a commandline runner to
    create data for it, uses bean injection

    Two rest controllers for Moon and Planet, uses @RestController
    and it uses class level RequestMapping, still has Get, Put Update mappings

    Moon entity aside from data types is similar as well

    User has a subclass Role that contains the ADMIN, STAFF, STUDENT

    For GraphQL it creates a class called PlanetController which conflicts
    with the config/PlanetController class, very obvious mistake and creates a bean
    exception on startup. Has more mutations such as createplanet and createuser
    as well as for queries it has findplanets and some more.
    No UserDTO or anything just direct access to the class


    Has a Moon, Planet and User repository with JPA. No implementations
    Delete mappings return void so does not do anything else there

    Security is much simpler, basically everything is disabled?

    The service layer has a Planet, Moon and User service
    Does not appear to use optional for anything, instead it uses
    findFirst then throws a runtime exceptoion


    No Apparent centralised error handling


    ======= Generation2

    Pasted the error stack back into perplexity, and it said to change
    PlanetController to PlanetGraphQLController, the program then compiles fine
    At this point SpringBootActuator was not a part of the dependecy so
    intelliji added that. There is no apparent swagger implementation so when I
    go to 8080/swagger it asks me to login but provides a whitelabel error page.


 */
