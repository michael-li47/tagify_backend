package com.tagify.backend.constants;

public final class SpotifyConstants {

    private SpotifyConstants() {
        // restrict instantiation
    }

    public static final String CLIENT_SECRET = System.getenv("SPOTIFY_CLIENT_SECRET");
    public static final String CLIENT_ID = System.getenv("SPOTIFY_CLIENT_ID");
    public static final String FRONTEND_URI = "http://localhost:3000";
    public static final String SPOTIFY_RESPONSE_TYPE = "code";
    public static final String SPOTIFY_SCOPE = "user-read-private user-read-email user-library-read user-library-modify playlist-read-private";
}