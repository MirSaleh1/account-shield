package accountshield.model.response;

public record TokenResponse(
    String accessToken,
    String refreshToken
) {
}
