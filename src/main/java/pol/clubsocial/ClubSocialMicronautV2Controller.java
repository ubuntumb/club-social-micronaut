package pol.clubsocial;

import io.micronaut.http.annotation.*;

@Controller("/club-social-micronaut-v2")
public class ClubSocialMicronautV2Controller {

    @Get(uri="/", produces="text/plain")
    public String index() {
        return "Example Response";
    }
}