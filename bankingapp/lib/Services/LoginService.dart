import 'dart:convert';
import 'package:http/http.dart' as http;
import '/Models/LoginRequest.dart';
import '/Models/LoginResponse.dart';
import '/Models/AccountInfo.dart';
// ... import other models if needed

class LoginService {
  static const String baseUrl = 'http://192.168.137.1:8080';
  static const String loginEndpoint = '/auth/login';

  // Existing signUp method...

  Future<LoginResponse> login(LoginRequest request) async {
    final url = Uri.parse('$baseUrl$loginEndpoint');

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
        return LoginResponse.fromJson(jsonResponse);
      } else {
        return LoginResponse(
          token: '',
          username: '',
          role: '',
          success: false,
          message: jsonDecode(response.body)['message'] ?? 'Login failed',
        );
      }
    } catch (e) {
      return LoginResponse(
        token: '',
        username: '',
        role: '',
        success: false,
        message: 'Network error: $e',
      );
    }
  }

  Future<AccountInfo?> getAccountInfo(String token) async {
    final url = Uri.parse('$baseUrl/account/getaccountinfo');

    try {
      final response = await http.get(
        url,
        headers: {
          'Content-Type': 'application/json',
          'Authorization': 'Bearer $token',
        },
      );

      if (response.statusCode == 200) {
        final jsonResponse = jsonDecode(response.body);
        return AccountInfo.fromJson(jsonResponse); // or jsonResponse['data']
      } else {
        print('Error: ${response.statusCode} - ${response.body}');
        return null;
      }
    } catch (e) {
      print('Network error: $e');
      return null;
    }
  }
}