package com.telcel.gscrm.dicrm.sertec.util;

import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

public class SecurityUtils {

    public static void validateUrl(String urlTT) throws Exception {
        URL url = new URL(urlTT);

        String protocol = url.getProtocol().toLowerCase();
        if (!"http".equals(protocol) && !"https".equals(protocol)) {
            throw new IllegalArgumentException("Protocolo no permitido: " + protocol);
        }

        String host = url.getHost().toLowerCase();

        if (!(host.equals("telcel.com") || host.endsWith(".telcel.com")) &&
                !(host.equals("telcelinstitucional.com") || host.endsWith(".telcelinstitucional.com"))) {
            throw new IllegalArgumentException("Host no permitido: " + host);
        }
    }

    public static HttpURLConnection openValidatedHttpConnection(String urlTT) throws Exception {
        URL url = new URL(urlTT);

        String protocol = url.getProtocol().toLowerCase();
        if (!"http".equals(protocol) && !"https".equals(protocol)) {
            throw new IllegalArgumentException("Protocolo no permitido: " + protocol);
        }

        String host = url.getHost().toLowerCase();

        if (!(host.equals("telcel.com") || host.endsWith(".telcel.com")) &&
                !(host.equals("telcelinstitucional.com") || host.endsWith(".telcelinstitucional.com"))) {
            throw new IllegalArgumentException("Host no permitido: " + host);
        }

        URLConnection connection = url.openConnection();

        if (!(connection instanceof HttpURLConnection)) {
            throw new IllegalArgumentException("Conexion HTTP invalida");
        }

        return (HttpURLConnection) connection;
    }
}
