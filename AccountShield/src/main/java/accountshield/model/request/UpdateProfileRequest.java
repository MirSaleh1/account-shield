package accountshield.model.request;

public record UpdateProfileRequest(
    String name,
    String password
) {}
