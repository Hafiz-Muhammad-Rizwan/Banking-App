// Update your existing SignUpProvider
import 'package:bankingapp/Screens/LoginPage.dart';
import 'package:flutter/material.dart';
import '/Models/SignUpRequest.dart';
import '/Services/SignUpServices.dart';

class SignUpProvider extends ChangeNotifier {
  final TextEditingController nameController = TextEditingController(); // This will be username
  final TextEditingController emailController = TextEditingController();
  final TextEditingController passwordController = TextEditingController();
  final TextEditingController confirmPasswordController = TextEditingController();

  final GlobalKey<FormState> formKey = GlobalKey<FormState>();

  bool isPasswordVisible = false;
  bool isConfirmPasswordVisible = false;
  bool isLoading = false;

  final SignUpServices _authService = SignUpServices();

  void togglePasswordVisibility() {
    isPasswordVisible = !isPasswordVisible;
    notifyListeners();
  }

  void toggleConfirmPasswordVisibility() {
    isConfirmPasswordVisible = !isConfirmPasswordVisible;
    notifyListeners();
  }

  Future<void> signUp(BuildContext context) async {
    if (formKey.currentState!.validate()) {
      isLoading = true;
      notifyListeners();

      final request = SignUpRequest(
        username: nameController.text.trim(),
        email: emailController.text.trim(),
        password: passwordController.text,
      );

      final response = await _authService.signUp(request);

      isLoading = false;
      notifyListeners();

      if (response.success) {
        ScaffoldMessenger.of(context).showSnackBar(
          SnackBar(content: Text(response.message)),
        );

        // Navigate to login or home screen
        Navigator.pushReplacement(
            context,
            MaterialPageRoute(builder: (context)=>LoginPage())) ;// or push to home
      } else {
        ScaffoldMessenger.of(context).showSnackBar(
          SnackBar(
            content: Text(response.message),
            backgroundColor: Colors.red,
          ),
        );
      }
    }
  }

  @override
  void dispose() {
    nameController.dispose();
    emailController.dispose();
    passwordController.dispose();
    confirmPasswordController.dispose();
    super.dispose();
  }
}