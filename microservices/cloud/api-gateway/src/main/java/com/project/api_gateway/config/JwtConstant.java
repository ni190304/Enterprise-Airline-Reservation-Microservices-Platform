package com.project.api_gateway.config;

public class JwtConstant {

    public static final String TOKEN_PREFIX = "Bearer ";

    public static final String JWT_HEADER = "Authorization";

    private JwtConstant() {

    }

    public static final String SECRET_KEY = fromEnv("JWT_SECRET");

    private static String fromEnv(String name) {
        String v = System.getenv(name);
        if (v == null || v.length() < 32) {
            throw new IllegalStateException(name + " must be set (at least 32 characters)");
        }
        return v;
    }

}
