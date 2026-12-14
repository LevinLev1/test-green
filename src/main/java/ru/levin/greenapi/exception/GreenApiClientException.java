package ru.levin.greenapi.exception;

public class GreenApiClientException extends RuntimeException {

    private final int statusCode;
    private final String responseBody;

    public GreenApiClientException(int statusCode, String responseBody) {
        super("GREEN-API request failed with status " + statusCode);
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getResponseBody() {
        return responseBody;
    }
}
