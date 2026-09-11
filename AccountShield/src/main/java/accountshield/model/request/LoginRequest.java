package accountshield.model.request;

public record LoginRequest(
    String email,
    String password
) {}
