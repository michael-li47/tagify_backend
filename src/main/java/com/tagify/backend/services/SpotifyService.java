package com.tagify.backend.services;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import org.springframework.web.client.RestTemplate;

import static com.tagify.backend.Utils.Utils.getRandomString;
import static com.tagify.backend.constants.SpotifyConstants.*;


public class SpotifyService {

    public static void requestSpotifyAuthorization() {
        String default_uri = "https://accounts.spotify.com/authorize?";

        String client_id = CLIENT_ID;
        String response_type = SPOTIFY_RESPONSE_TYPE;
        String redirect_uri = FRONTEND_URI + "/callback";
        String state = getRandomString(16);
        String scope = SPOTIFY_SCOPE;
        // String show_dialog = "false" (default)

        String uri = default_uri + "{" +
                        "response_type: " + response_type +
                        ", client_id: " + client_id +
                        ", scope: " + scope +
                        ", redirect_uri: " + redirect_uri +
                        ", state: " + state +
                     "}";

        RestTemplate restTemplate = new RestTemplate();
        String res = restTemplate.getForObject(uri, String.class);

        System.out.println(res);
    }

}
