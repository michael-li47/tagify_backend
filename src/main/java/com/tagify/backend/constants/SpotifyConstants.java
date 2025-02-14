package com.tagify.backend.constants;

public final class SpotifyConstants {

    private SpotifyConstants() {
        // restrict instantiation
    }

    public static final String CLIENT_SECRET = "96a8fcb73dbb4a7383086ae795cad119";
    public static final String CLIENT_ID = "4bca55b15c3c444ea73c2a42059328fd";
    public static final String FRONTEND_URI = "http://localhost:3000";
    public static final String SPOTIFY_RESPONSE_TYPE = "code";
    public static final String SPOTIFY_SCOPE = "user-read-private user-read-email user-library-read user-library-modify playlist-read-private";
}