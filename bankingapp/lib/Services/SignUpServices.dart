// services/auth_service.dart
import 'dart:convert';
import 'package:http/http.dart' as http;
import '/Models/SignUpRequest.dart';
import '/Models/SignUpResponse.dart';

class SignUpServices {
  static const String baseUrl = 'http://192.168.137.1:8080';

  // Change this to '/auth/register' if your backend has a separate endpoint
  static const String signUpEndpoint = '/auth/signup';

  Future<SignUpResponse> signUp(SignUpRequest request) async {
    final url = Uri.parse('$baseUrl$signUpEndpoint');

    try {
      final response = await http.post(
        url,
        headers: {
          'Content-Type': 'application/json',
        },
        body: jsonEncode(request.toJson()),
      );

      if (response.statusCode == 200 || response.statusCode == 201) {
        final jsonResponse = jsonDecode(response.body);
        return SignUpResponse.fromJson(jsonResponse);
      } else {
        // Handle error response from server
        return SignUpResponse(
          success: false,
          message: jsonDecode(response.body)['message'] ?? 'Sign up failed',
        );
      }
    } catch (e) {
      return SignUpResponse(
        success: false,
        message: 'Network error Api cannot call: $e',
      );
    }
  }
}