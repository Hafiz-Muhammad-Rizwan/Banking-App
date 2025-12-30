class LoginResponse {
  final String token;
  final String username;
  final String role;
  final bool success;
  final String message;

  LoginResponse({
    required this.token,
    required this.username,
    required this.role,
    this.success = false,
    this.message = '',
  });

  factory LoginResponse.fromJson(Map<String, dynamic> json) {
    return LoginResponse(
      token: json['token'] ?? '',
      username: json['username'] ?? '',
      role: json['role'] ?? '',
      success: json['success'] ?? true,  // Assume success if parsed
      message: json['message'] ?? '',
    );
  }
}