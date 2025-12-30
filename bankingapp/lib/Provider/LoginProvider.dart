import 'package:bankingapp/Screens/Dashboard.dart';
import 'package:bankingapp/Screens/LoginPage.dart';
import 'package:flutter/material.dart';
import 'package:flutter_secure_storage/flutter_secure_storage.dart';
import '/Models/LoginRequest.dart';
import '/Models/LoginResponse.dart';
import '/Services/LoginService.dart';

class LoginProvider extends ChangeNotifier {
  final TextEditingController usernameController = TextEditingController();
  final TextEditingController passwordController = TextEditingController();
  LoginResponse? loginResponse;



  bool isPasswordVisible = false;
  bool isLoading = false;

  final LoginService _authService = LoginService();
  final FlutterSecureStorage _storage = const FlutterSecureStorage();

  void togglePasswordVisibility() {
    isPasswordVisible = !isPasswordVisible;
    notifyListeners();
  }
  String getUsername(){
    return loginResponse?.username ?? '';
  }

  Future<void> login(BuildContext context) async {
    isLoading = true;
    notifyListeners();

    final request = LoginRequest(
      username: usernameController.text.trim(),
      password: passwordController.text,
    );

    final response = await _authService.login(request);

    isLoading = false;
    notifyListeners();

    if (response.success) {
      loginResponse = response;
      await _storage.write(key: 'jwt_token', value: response.token);

      if (context.mounted) {
        ScaffoldMessenger.of(context).showSnackBar(
          SnackBar(content: Text('Login Successful! Welcome ${response.username}')),
        );
        Navigator.pushReplacement(
          context,
          MaterialPageRoute(builder: (context) => const DashboardPage()),
        );
      }
    } else {
      if (context.mounted) {
        ScaffoldMessenger.of(context).showSnackBar(
          SnackBar(content: Text(response.message), backgroundColor: Colors.red),
        );
      }
    }
  }

  // THis is the  Logout Function
  Future<void> logout(BuildContext context) async {
    // Remove JWT token
    await _storage.delete(key: 'jwt_token');

    // Clear local state
    loginResponse = null;
    usernameController.clear();
    passwordController.clear();

    // Navigate FIRST (before notifyListeners)
    Navigator.of(context).pushAndRemoveUntil(
      MaterialPageRoute(builder: (_) => const LoginPage()),
          (route) => false,
    );

    // Notify only after navigation is started
    notifyListeners();
  }


  @override
  void dispose() {
    usernameController.dispose();
    passwordController.dispose();
    super.dispose();
  }
}