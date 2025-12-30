import 'package:bankingapp/Screens/Dashboard.dart';
import 'package:bankingapp/Screens/SignUpPage.dart';
import 'package:flutter/material.dart';
import 'package:provider/provider.dart';
import '/Provider/LoginProvider.dart';

class LoginPage extends StatefulWidget {
  const LoginPage({super.key});

  @override
  State<LoginPage> createState() => _LoginPageState();
}

class _LoginPageState extends State<LoginPage> {
  final GlobalKey<FormState> _formKey = GlobalKey<FormState>();

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Container(
        decoration: BoxDecoration(
          gradient: LinearGradient(
            begin: Alignment.topCenter,
            end: Alignment.bottomCenter,
            colors: [
              const Color(0xFF0F1B2B),
              const Color(0xFF1A2B3C),
              const Color(0xFF2D3B4E),
            ],
            stops: const [0.0, 0.5, 1.0],
          ),
        ),
        child: SafeArea(
          child: Stack(
            children: [
              // Background circles (same as before)
              Positioned(
                top: -100,
                right: -100,
                child: Container(
                  width: 300,
                  height: 300,
                  decoration: BoxDecoration(
                    shape: BoxShape.circle,
                    gradient: RadialGradient(
                      colors: [
                        const Color(0xFF00C9A7).withOpacity(0.1),
                        Colors.transparent,
                      ],
                    ),
                  ),
                ),
              ),
              Positioned(
                bottom: -150,
                left: -100,
                child: Container(
                  width: 400,
                  height: 400,
                  decoration: BoxDecoration(
                    shape: BoxShape.circle,
                    gradient: RadialGradient(
                      colors: [
                        const Color(0xFF4361EE).withOpacity(0.05),
                        Colors.transparent,
                      ],
                    ),
                  ),
                ),
              ),

              // Main Form - Now with Consumer inside build
              Center(
                child: SingleChildScrollView(
                  padding: const EdgeInsets.all(24.0),
                  child: Consumer<LoginProvider>(
                    builder: (context, provider, child) {
                      return Container(
                        constraints: const BoxConstraints(maxWidth: 420),
                        child: Card(
                          elevation: 0,
                          color: Colors.white.withOpacity(0.08),
                          shape: RoundedRectangleBorder(
                            borderRadius: BorderRadius.circular(28),
                            side: BorderSide(
                              color: Colors.white.withOpacity(0.1),
                              width: 1,
                            ),
                          ),
                          child: Container(
                            decoration: BoxDecoration(
                              gradient: LinearGradient(
                                begin: Alignment.topCenter,
                                end: Alignment.bottomCenter,
                                colors: [
                                  Colors.white.withOpacity(0.1),
                                  Colors.white.withOpacity(0.05),
                                ],
                              ),
                              borderRadius: BorderRadius.circular(28),
                            ),
                            child: Padding(
                              padding: const EdgeInsets.all(32.0),
                              child: Form(
                                key: _formKey, // Local key
                                child: Column(
                                  mainAxisSize: MainAxisSize.min,
                                  crossAxisAlignment: CrossAxisAlignment.center,
                                  children: [
                                    // Logo
                                    Container(
                                      width: 60,
                                      height: 60,
                                      decoration: BoxDecoration(
                                        gradient: const LinearGradient(
                                          begin: Alignment.topLeft,
                                          end: Alignment.bottomRight,
                                          colors: [
                                            Color(0xFF4361EE),
                                            Color(0xFF00C9A7),
                                          ],
                                        ),
                                        borderRadius: BorderRadius.circular(16),
                                      ),
                                      child: const Center(
                                        child: Icon(
                                          Icons.account_balance,
                                          color: Colors.white,
                                          size: 32,
                                        ),
                                      ),
                                    ),

                                    const SizedBox(height: 24),
                                    const Text(
                                      'Welcome Back',
                                      style: TextStyle(
                                        fontSize: 28,
                                        fontWeight: FontWeight.w700,
                                        color: Colors.white,
                                      ),
                                    ),
                                    const SizedBox(height: 8),
                                    const Text(
                                      'Sign in to your account',
                                      style: TextStyle(
                                        fontSize: 16,
                                        color: Color(0xFF94A3B8),
                                      ),
                                    ),
                                    const SizedBox(height: 40),

                                    // Username Field
                                    Column(
                                      crossAxisAlignment: CrossAxisAlignment.start,
                                      children: [
                                        const Padding(
                                          padding: EdgeInsets.only(left: 4, bottom: 8),
                                          child: Text(
                                            'Username',
                                            style: TextStyle(color: Color(0xFFE2E8F0), fontSize: 14),
                                          ),
                                        ),
                                        Container(
                                          decoration: BoxDecoration(
                                            borderRadius: BorderRadius.circular(16),
                                            color: const Color(0xFF1E293B).withOpacity(0.5),
                                            border: Border.all(color: Colors.white.withOpacity(0.1)),
                                          ),
                                          child: TextFormField(
                                            controller: provider.usernameController,
                                            style: const TextStyle(color: Colors.white),
                                            decoration: InputDecoration(
                                              hintText: 'Enter your username',
                                              hintStyle: TextStyle(color: Colors.white.withOpacity(0.5)),
                                              prefixIcon: Icon(Icons.person_outline, color: Colors.white.withOpacity(0.7)),
                                              border: InputBorder.none,
                                              contentPadding: const EdgeInsets.symmetric(horizontal: 20, vertical: 18),
                                            ),
                                            validator: (value) {
                                              if (value == null || value.isEmpty) return 'Please enter your username';
                                              return null;
                                            },
                                          ),
                                        ),
                                      ],
                                    ),

                                    const SizedBox(height: 20),

                                    // Password Field
                                    Column(
                                      crossAxisAlignment: CrossAxisAlignment.start,
                                      children: [
                                        const Padding(
                                          padding: EdgeInsets.only(left: 4, bottom: 8),
                                          child: Text(
                                            'Password',
                                            style: TextStyle(color: Color(0xFFE2E8F0), fontSize: 14),
                                          ),
                                        ),
                                        Container(
                                          decoration: BoxDecoration(
                                            borderRadius: BorderRadius.circular(16),
                                            color: const Color(0xFF1E293B).withOpacity(0.5),
                                            border: Border.all(color: Colors.white.withOpacity(0.1)),
                                          ),
                                          child: TextFormField(
                                            controller: provider.passwordController,
                                            obscureText: !provider.isPasswordVisible,
                                            style: const TextStyle(color: Colors.white),
                                            decoration: InputDecoration(
                                              hintText: 'Enter your password',
                                              hintStyle: TextStyle(color: Colors.white.withOpacity(0.5)),
                                              prefixIcon: Icon(Icons.lock_outline, color: Colors.white.withOpacity(0.7)),
                                              suffixIcon: IconButton(
                                                icon: Icon(
                                                  provider.isPasswordVisible ? Icons.visibility : Icons.visibility_off,
                                                  color: Colors.white.withOpacity(0.7),
                                                ),
                                                onPressed: provider.togglePasswordVisibility,
                                              ),
                                              border: InputBorder.none,
                                              contentPadding: const EdgeInsets.symmetric(horizontal: 20, vertical: 18),
                                            ),
                                            validator: (value) {
                                              if (value == null || value.isEmpty) return 'Please enter your password';
                                              return null;
                                            },
                                          ),
                                        ),
                                      ],
                                    ),

                                    const SizedBox(height: 32),

                                    // Login Button with Validation
                                    provider.isLoading
                                        ? Container(
                                      height: 56,
                                      decoration: BoxDecoration(
                                        borderRadius: BorderRadius.circular(16),
                                        gradient: const LinearGradient(colors: [Color(0xFF4361EE), Color(0xFF00C9A7)]),
                                      ),
                                      child: const Center(child: CircularProgressIndicator(color: Colors.white)),
                                    )
                                        : Container(
                                      decoration: BoxDecoration(
                                        borderRadius: BorderRadius.circular(16),
                                        gradient: const LinearGradient(colors: [Color(0xFF4361EE), Color(0xFF00C9A7)]),
                                        boxShadow: [BoxShadow(color: Color(0xFF00C9A7).withOpacity(0.3), blurRadius: 20, offset: Offset(0, 10))],
                                      ),
                                      child: Material(
                                        color: Colors.transparent,
                                        child: InkWell(
                                          onTap: () {
                                            if (_formKey.currentState!.validate()) {
                                              provider.login(context);
                                            }
                                          },
                                          borderRadius: BorderRadius.circular(16),
                                          child: Container(
                                            padding: const EdgeInsets.symmetric(vertical: 18),
                                            alignment: Alignment.center,
                                            child: const Text(
                                              'Sign In',
                                              style: TextStyle(color: Colors.white, fontSize: 16, fontWeight: FontWeight.w600),
                                            ),
                                          ),
                                        ),
                                      ),
                                    ),

                                    const SizedBox(height: 32),

                                    // Sign Up Link
                                    Row(
                                      mainAxisAlignment: MainAxisAlignment.center,
                                      children: [
                                        Text('Don\'t have an account? ', style: TextStyle(color: Colors.white.withOpacity(0.7))),
                                        InkWell(
                                          onTap: () => Navigator.push(context, MaterialPageRoute(builder: (_) => const SignUpPage())),
                                          child: const Text('Sign Up', style: TextStyle(color: Color(0xFF00C9A7), fontWeight: FontWeight.w600)),
                                        ),
                                      ],
                                    ),

                                    const SizedBox(height: 24),
                                  ],
                                ),
                              ),
                            ),
                          ),
                        ),
                      );
                    },
                  ),
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}