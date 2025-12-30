import 'dart:ui';
import 'package:bankingapp/Screens/LoginPage.dart';
import 'package:flutter/material.dart';
import 'package:provider/provider.dart';
import 'package:google_fonts/google_fonts.dart';
import '../Provider/SignUpProvider.dart';

class SignUpPage extends StatelessWidget {
  const SignUpPage({super.key});

  // Theme Colors
  static const Color kBgDark = Color(0xFF0A1931);
  static const Color kBgLight = Color(0xFF1C3E6B);
  static const Color kAccentCyan = Color(0xFF00D2FF);
  static const Color kAccentBlue = Color(0xFF3A7BD5);

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      // FIX: Set this to dark so no white background shows when keyboard opens
      backgroundColor: kBgDark,
      extendBodyBehindAppBar: true,  
      appBar: AppBar(
        backgroundColor: Colors.transparent,
        elevation: 0,
        iconTheme: const IconThemeData(color: Colors.white),
      ),
      body: Stack(
        children: [
          // 1. Background Layer
          // Using Positioned.fill ensures the gradient covers the whole screen
          // even if the keyboard messes with the layout size.
          Positioned.fill(
            child: _buildAnimatedBackground(context),
          ),

          // 2. Foreground Content
          SafeArea(
            child: Center(
              child: SingleChildScrollView(
                padding: const EdgeInsets.all(24.0),
                child: Consumer<SignUpProvider>(
                  builder: (context, provider, child) {
                    return _buildGlassCard(
                      child: Form(
                        key: provider.formKey,
                        child: Column(
                          mainAxisSize: MainAxisSize.min,
                          crossAxisAlignment: CrossAxisAlignment.stretch,
                          children: [
                            Text(
                              'Join the Future\nof Banking',
                              style: GoogleFonts.poppins(
                                fontSize: 28,
                                fontWeight: FontWeight.bold,
                                color: Colors.white,
                                height: 1.2,
                              ),
                              textAlign: TextAlign.center,
                            ),
                            const SizedBox(height: 8),
                            Text(
                              'Create your secure account',
                              style: GoogleFonts.poppins(
                                fontSize: 14,
                                color: Colors.white70,
                              ),
                              textAlign: TextAlign.center,
                            ),
                            const SizedBox(height: 32),

                            _GlassTextField(
                              controller: provider.nameController,
                              label: 'Full Name',
                              icon: Icons.person_outline,
                              validator: (value) => value == null || value.isEmpty ? 'Required' : null,
                            ),
                            const SizedBox(height: 16),
                            _GlassTextField(
                              controller: provider.emailController,
                              label: 'Email Address',
                              icon: Icons.email_outlined,
                              keyboardType: TextInputType.emailAddress,
                              validator: (value) {
                                if (value == null || value.isEmpty) return 'Required';
                                if (!RegExp(r'^[\w-\.]+@([\w-]+\.)+[\w-]{2,4}$').hasMatch(value)) return 'Invalid email';
                                return null;
                              },
                            ),
                            const SizedBox(height: 16),
                            _GlassTextField(
                              controller: provider.passwordController,
                              label: 'Password',
                              icon: Icons.lock_outline,
                              isPassword: true,
                              isVisible: provider.isPasswordVisible,
                              onVisibilityToggle: provider.togglePasswordVisibility,
                              validator: (value) => (value == null || value.length < 6) ? 'Min 6 characters' : null,
                            ),
                            const SizedBox(height: 16),
                            _GlassTextField(
                              controller: provider.confirmPasswordController,
                              label: 'Confirm Password',
                              icon: Icons.lock_outline,
                              isPassword: true,
                              isVisible: provider.isConfirmPasswordVisible,
                              onVisibilityToggle: provider.toggleConfirmPasswordVisibility,
                              validator: (value) {
                                if (value == null || value.isEmpty) return 'Required';
                                if (value != provider.passwordController.text) return 'Mismatch';
                                return null;
                              },
                            ),
                            const SizedBox(height: 32),

                            provider.isLoading
                                ? const Center(child: CircularProgressIndicator(color: kAccentCyan))
                                : _buildModernButton(
                              label: 'Create Account',
                              onPressed: () => provider.signUp(context),
                            ),

                            const SizedBox(height: 24),
                            TextButton(
                              onPressed: () {
                                Navigator.pushReplacement(
                                  context,
                                  MaterialPageRoute(builder: (context) => const LoginPage()),
                                );
                              },
                              child: RichText(

                                text: TextSpan(
                                  text: 'Already have an account? ',
                                  style: GoogleFonts.poppins(color: Colors.white70),
                                  children: [
                                    TextSpan(
                                      text: 'Log In',
                                      style: GoogleFonts.poppins(
                                        color: kAccentCyan,
                                        fontWeight: FontWeight.bold,
                                      ),
                                    ),
                                  ],
                                ),
                              ),
                            ),
                          ],
                        ),
                      ),
                    );
                  },
                ),
              ),
            ),
          ),
        ],
      ),
    );
  }

  // --- Helper Widgets ---

  Widget _buildAnimatedBackground(BuildContext context) {
    return Container(
      decoration: const BoxDecoration(
        gradient: LinearGradient(
          begin: Alignment.topLeft,
          end: Alignment.bottomRight,
          colors: [kBgDark, kBgLight],
        ),
      ),
      child: Stack(
        children: [
          Positioned(
            top: -100,
            left: -100,
            child: Container(
              height: 300,
              width: 300,
              decoration: BoxDecoration(
                shape: BoxShape.circle,
                color: kAccentBlue.withOpacity(0.3),
              ),
              child: BackdropFilter(
                filter: ImageFilter.blur(sigmaX: 60, sigmaY: 60),
                child: Container(color: Colors.transparent),
              ),
            ),
          ),
          Positioned(
            bottom: -50,
            right: -50,
            child: Container(
              height: 250,
              width: 250,
              decoration: BoxDecoration(
                shape: BoxShape.circle,
                color: kAccentCyan.withOpacity(0.2),
              ),
              child: BackdropFilter(
                filter: ImageFilter.blur(sigmaX: 60, sigmaY: 60),
                child: Container(color: Colors.transparent),
              ),
            ),
          ),
        ],
      ),
    );
  }

  Widget _buildGlassCard({required Widget child}) {
    return ClipRRect(
      borderRadius: BorderRadius.circular(24),
      child: BackdropFilter(
        filter: ImageFilter.blur(sigmaX: 15.0, sigmaY: 15.0),
        child: Container(
          padding: const EdgeInsets.all(32.0),
          decoration: BoxDecoration(
            color: Colors.white.withOpacity(0.08),
            borderRadius: BorderRadius.circular(24),
            border: Border.all(
              color: Colors.white.withOpacity(0.2),
              width: 1.5,
            ),
            boxShadow: [
              BoxShadow(
                color: Colors.black.withOpacity(0.1),
                blurRadius: 20,
                spreadRadius: 5,
              ),
            ],
          ),
          child: child,
        ),
      ),
    );
  }

  Widget _buildModernButton({required String label, required VoidCallback onPressed}) {
    return Container(
      decoration: BoxDecoration(
        borderRadius: BorderRadius.circular(16),
        gradient: const LinearGradient(
          colors: [kAccentBlue, kAccentCyan],
          begin: Alignment.centerLeft,
          end: Alignment.centerRight,
        ),
        boxShadow: [
          BoxShadow(
            color: kAccentCyan.withOpacity(0.4),
            blurRadius: 20,
            offset: const Offset(0, 8),
          ),
        ],
      ),
      child: ElevatedButton(
        onPressed: onPressed,
        style: ElevatedButton.styleFrom(
          backgroundColor: Colors.transparent,
          shadowColor: Colors.transparent,
          padding: const EdgeInsets.symmetric(vertical: 18),
          shape: RoundedRectangleBorder(
            borderRadius: BorderRadius.circular(16),
          ),
        ),
        child: Text(
          label,
          style: GoogleFonts.poppins(
            fontSize: 18,
            fontWeight: FontWeight.w600,
            color: Colors.white,
          ),
        ),
      ),
    );
  }
}

// Custom TextField (Same as before)
class _GlassTextField extends StatelessWidget {
  final TextEditingController controller;
  final String label;
  final IconData icon;
  final bool isPassword;
  final bool? isVisible;
  final VoidCallback? onVisibilityToggle;
  final String? Function(String?) validator;
  final TextInputType? keyboardType;

  const _GlassTextField({
    required this.controller,
    required this.label,
    required this.icon,
    required this.validator,
    this.isPassword = false,
    this.isVisible,
    this.onVisibilityToggle,
    this.keyboardType,
  });

  @override
  Widget build(BuildContext context) {
    return TextFormField(
      controller: controller,
      obscureText: isPassword && !(isVisible ?? false),
      keyboardType: keyboardType,
      style: GoogleFonts.poppins(color: Colors.white),
      cursorColor: SignUpPage.kAccentCyan,
      decoration: InputDecoration(
        labelText: label,
        labelStyle: TextStyle(color: Colors.white.withOpacity(0.6)),
        prefixIcon: Icon(icon, color: SignUpPage.kAccentCyan.withOpacity(0.8)),
        filled: true,
        fillColor: Colors.black.withOpacity(0.2),
        contentPadding: const EdgeInsets.symmetric(vertical: 18, horizontal: 20),
        border: OutlineInputBorder(
          borderRadius: BorderRadius.circular(16),
          borderSide: BorderSide.none,
        ),
        enabledBorder: OutlineInputBorder(
          borderRadius: BorderRadius.circular(16),
          borderSide: BorderSide(color: Colors.white.withOpacity(0.1)),
        ),
        focusedBorder: OutlineInputBorder(
          borderRadius: BorderRadius.circular(16),
          borderSide: const BorderSide(color: SignUpPage.kAccentCyan),
        ),
        suffixIcon: isPassword
            ? IconButton(
          icon: Icon(
            isVisible! ? Icons.visibility : Icons.visibility_off,
            color: Colors.white70,
          ),
          onPressed: onVisibilityToggle,
        )
            : null,
      ),
      validator: validator,
    );
  }
}